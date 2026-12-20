#!/usr/bin/env python3
"""Gera todos os JSONs de dados/recursos e as texturas das dimensoes do mod.

Uso (na raiz do repositorio):  python3 tools/generate_assets.py
Requer Pillow (pip install pillow). Edite tools/rings.py para mudar/adicionar dimensoes.
"""
import json
import math
import os
import random
import sys

from PIL import Image, ImageDraw, ImageFilter

sys.path.insert(0, os.path.dirname(__file__))
from rings import RINGS  # noqa: E402

MOD = "hellaverse"
ROOT = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources")
ASSETS = os.path.join(ROOT, "assets", MOD)
DATA = os.path.join(ROOT, "data", MOD)
VANILLA_DATA = os.path.join(ROOT, "data", "minecraft")

# GenerationStep: 4 = SURFACE_STRUCTURES, 6 = UNDERGROUND_ORES, 9 = VEGETAL_DECORATION
FEATURE_STEPS = {"hellaverse:volcano": 4, "hellaverse:farm": 9}
ORES = [
    "minecraft:ore_coal_upper", "minecraft:ore_coal_lower", "minecraft:ore_iron_upper",
    "minecraft:ore_iron_middle", "minecraft:ore_gold", "minecraft:ore_redstone",
    "minecraft:ore_diamond", "minecraft:ore_lapis", "minecraft:ore_copper",
]


def write_json(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, indent=2, ensure_ascii=False)
        f.write("\n")


def rgb(value):
    return (value >> 16) & 255, (value >> 8) & 255, value & 255


def save_png(img, path):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    img.save(path)


# ----------------------------------------------------------------------------- texturas
def soil_texture(ring):
    rnd = random.Random(ring["id"])
    base, fleck = rgb(ring["soil"]), rgb(ring["fleck"])
    img = Image.new("RGBA", (16, 16))
    for x in range(16):
        for y in range(16):
            k = 1.0 + rnd.uniform(-0.12, 0.12)
            color = [min(255, int(c * k)) for c in base]
            if rnd.random() < 0.09:
                color = [int(c * 0.35 + f * 0.65) for c, f in zip(color, fleck)]
            img.putpixel((x, y), (*color, 255))
    return img


def key_texture(ring):
    color = rgb(ring["key"])
    dark = tuple(int(c * 0.35) for c in color)
    light = tuple(min(255, int(c * 0.5 + 128)) for c in color)
    body = set()
    for dx in range(-3, 4):  # argola (bow)
        for dy in range(-3, 4):
            if 5 <= dx * dx + dy * dy <= 10:
                body.add((5 + dx, 5 + dy))
    for i in range(7, 14):   # haste
        body.add((i, i))
    body.update({(10, 12), (11, 13), (12, 10), (13, 11)})  # dentes
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    for (x, y) in body:
        for ox in (-1, 0, 1):
            for oy in (-1, 0, 1):
                nx, ny = x + ox, y + oy
                if 0 <= nx < 16 and 0 <= ny < 16 and (nx, ny) not in body:
                    img.putpixel((nx, ny), (*dark, 255))
    for (x, y) in body:
        if 0 <= x < 16 and 0 <= y < 16:
            img.putpixel((x, y), (*color, 255))
    img.putpixel((3, 3), (*light, 255))
    img.putpixel((8, 8), (*light, 255))
    return img


def pentagram_texture(size=512):
    scale = 4
    big = size * scale
    core, glow = (255, 45, 35, 255), (200, 0, 0, 255)
    cx = cy = big / 2
    radius = big * 0.40
    width = max(10, big // 75)

    def shapes(draw, w, color):
        for r, rw in ((radius * 1.12, w), (radius, w * 2 // 3)):
            draw.ellipse([cx - r, cy - r, cx + r, cy + r], outline=color, width=int(rw))
        pts = [(cx + radius * math.cos(math.radians(-90 + 72 * k)),
                cy + radius * math.sin(math.radians(-90 + 72 * k))) for k in range(5)]
        for k in range(5):
            draw.line([pts[k], pts[(k + 2) % 5]], fill=color, width=int(w))

    glow_layer = Image.new("RGBA", (big, big), (0, 0, 0, 0))
    shapes(ImageDraw.Draw(glow_layer), width * 3, glow)
    glow_layer = glow_layer.filter(ImageFilter.GaussianBlur(big * 0.012))
    line_layer = Image.new("RGBA", (big, big), (0, 0, 0, 0))
    shapes(ImageDraw.Draw(line_layer), width, core)
    out = Image.alpha_composite(glow_layer, line_layer)
    return out.resize((size, size), Image.LANCZOS)


# ----------------------------------------------------------------------------- recursos
def gen_block_and_item_assets(ring):
    rid = ring["id"]
    soil, key = f"{rid}_soil", f"{rid}_key"
    save_png(soil_texture(ring), f"{ASSETS}/textures/block/{soil}.png")
    save_png(key_texture(ring), f"{ASSETS}/textures/item/{key}.png")
    write_json(f"{ASSETS}/blockstates/{soil}.json", {"variants": {"": {"model": f"{MOD}:block/{soil}"}}})
    write_json(f"{ASSETS}/models/block/{soil}.json",
               {"parent": "minecraft:block/cube_all", "textures": {"all": f"{MOD}:block/{soil}"}})
    write_json(f"{ASSETS}/models/item/{soil}.json", {"parent": f"{MOD}:block/{soil}"})
    write_json(f"{ASSETS}/models/item/{key}.json",
               {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/{key}"}})
    write_json(f"{DATA}/loot_tables/blocks/{soil}.json", {
        "type": "minecraft:block",
        "pools": [{"rolls": 1.0, "bonus_rolls": 0.0,
                   "entries": [{"type": "minecraft:item", "name": f"{MOD}:{soil}"}],
                   "conditions": [{"condition": "minecraft:survives_explosion"}]}],
    })


# ----------------------------------------------------------------------------- armas e municao
STEEL, DARK, BLACK = (150, 155, 165), (70, 72, 82), (35, 35, 40)
WOOD, OLIVE, RED = (125, 80, 42), (92, 104, 62), (190, 60, 42)
BRASS, COPPER = (214, 170, 70), (184, 100, 60)

# (x0, y0, x1, y1, cor) inclusivo; desenhados em ordem.
GUN_SHAPES = {
    "revolver": [(7, 4, 14, 5, STEEL), (4, 4, 8, 8, DARK), (5, 5, 7, 7, STEEL), (2, 8, 4, 12, WOOD),
                 (4, 7, 6, 8, DARK), (5, 8, 6, 9, DARK)],
    "uzi": [(3, 4, 12, 8, DARK), (12, 5, 15, 6, STEEL), (4, 3, 10, 3, STEEL), (6, 9, 8, 14, BLACK),
            (3, 9, 5, 12, BLACK)],
    "ak47": [(9, 5, 15, 5, STEEL), (4, 5, 10, 7, DARK), (0, 5, 4, 8, WOOD), (9, 6, 13, 7, WOOD),
             (7, 8, 9, 11, BLACK), (8, 11, 10, 13, BLACK), (4, 8, 6, 11, WOOD)],
    "sniper": [(6, 6, 15, 6, STEEL), (3, 5, 8, 8, DARK), (0, 6, 3, 9, WOOD), (5, 3, 10, 4, BLACK),
               (6, 4, 7, 5, BLACK), (11, 7, 12, 9, DARK), (4, 9, 5, 11, WOOD)],
    "rpg": [(2, 6, 12, 8, OLIVE), (12, 5, 14, 9, RED), (14, 6, 15, 8, RED), (5, 9, 6, 11, DARK),
            (0, 5, 2, 9, DARK)],
}
AMMO_SHAPES = {
    "pistol_ammo": [(3, 6, 4, 11, BRASS), (3, 5, 4, 5, COPPER), (7, 6, 8, 11, BRASS), (7, 5, 8, 5, COPPER),
                    (11, 6, 12, 11, BRASS), (11, 5, 12, 5, COPPER)],
    "smg_ammo": [(2, 8, 3, 12, BRASS), (2, 7, 3, 7, COPPER), (5, 8, 6, 12, BRASS), (5, 7, 6, 7, COPPER),
                 (8, 8, 9, 12, BRASS), (8, 7, 9, 7, COPPER), (11, 8, 12, 12, BRASS), (11, 7, 12, 7, COPPER)],
    "rifle_ammo": [(4, 4, 6, 12, BRASS), (4, 2, 6, 3, COPPER), (9, 4, 11, 12, BRASS), (9, 2, 11, 3, COPPER)],
    "sniper_ammo": [(6, 5, 9, 13, BRASS), (6, 2, 9, 4, COPPER), (7, 1, 8, 1, COPPER)],
    "rpg_rocket": [(6, 5, 9, 12, OLIVE), (7, 2, 8, 4, RED), (5, 11, 10, 13, DARK), (6, 13, 9, 14, BRASS)],
}


def pixel_art(shapes):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    for x0, y0, x1, y1, color in shapes:
        for x in range(x0, x1 + 1):
            for y in range(y0, y1 + 1):
                img.putpixel((x, y), (*color, 255))
    out = img.copy()
    for x in range(16):
        for y in range(16):
            if img.getpixel((x, y))[3] == 0:
                near = any(0 <= x + dx < 16 and 0 <= y + dy < 16 and img.getpixel((x + dx, y + dy))[3] > 0
                           for dx in (-1, 0, 1) for dy in (-1, 0, 1))
                if near:
                    out.putpixel((x, y), (20, 20, 24, 255))
    return out


WEAPON_NAMES = {  # id: (en, pt)
    "tek_knight_helmet": ("Tek-Knight Helmet", "Capacete Tek-Knight"),
    "tek_knight_chestplate": ("Tek-Knight Chestplate", "Peitoral Tek-Knight"),
    "tek_knight_leggings": ("Tek-Knight Leggings", "Calças Tek-Knight"),
    "tek_knight_boots": ("Tek-Knight Boots", "Botas Tek-Knight"),
    "revolver": ("Revolver", "Revólver"), "uzi": ("Uzi", "Uzi"), "ak47": ("AK-47", "AK-47"),
    "sniper": ("Sniper Rifle", "Rifle Sniper"), "rpg": ("RPG", "RPG"),
    "pistol_ammo": ("Pistol Ammo", "Munição de Pistola"), "smg_ammo": ("SMG Ammo", "Munição de Submetralhadora"),
    "rifle_ammo": ("Rifle Ammo", "Munição de Fuzil"), "sniper_ammo": ("Sniper Ammo", "Munição de Sniper"),
    "rpg_rocket": ("RPG Rocket", "Foguete de RPG"),
    "alastor_staff": ("Alastor's Staff", "Cajado do Alastor"),
    "crowbar": ("Crowbar", "Pé de Cabra"),
    "spear": ("Spear", "Lança"),
    "angelic_sword": ("Angelic Sword", "Espada Angelical"),
    "playing_card": ("Playing Card", "Carta de Baralho"),
    "lighter": ("Lamplighter's Lighter", "Isqueiro do Lamplighter"),
    "soldier_boy_shield": ("Soldier Boy's Shield", "Escudo do Soldier Boy"),
}


def _ing(item):
    return {"item": item}


def gen_weapons():
    for name, shapes in {**GUN_SHAPES, **AMMO_SHAPES}.items():
        save_png(pixel_art(shapes), f"{ASSETS}/textures/item/{name}.png")
        write_json(f"{ASSETS}/models/item/{name}.json",
                   {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/{name}"}})

    def shaped(name, pattern, key, count=1):
        write_json(f"{DATA}/recipes/{name}.json", {
            "type": "minecraft:crafting_shaped", "category": "equipment", "pattern": pattern,
            "key": {k: _ing(v) for k, v in key.items()}, "result": {"item": f"{MOD}:{name}", "count": count}})

    def shapeless(name, items, count):
        write_json(f"{DATA}/recipes/{name}.json", {
            "type": "minecraft:crafting_shapeless", "category": "equipment",
            "ingredients": [_ing(i) for i in items], "result": {"item": f"{MOD}:{name}", "count": count}})

    iron, stick, red = "minecraft:iron_ingot", "minecraft:stick", "minecraft:redstone"
    block, tnt, powder = "minecraft:iron_block", "minecraft:tnt", "minecraft:gunpowder"
    shaped("revolver", ["II ", " RS", " S "], {"I": iron, "R": red, "S": stick})
    shaped("uzi", ["III", "IRS", " S "], {"I": iron, "R": red, "S": stick})
    shaped("ak47", ["IIB", "SRI", "S  "], {"I": iron, "B": block, "R": red, "S": stick})
    shaped("sniper", ["  I", "IBI", "SR "], {"I": iron, "B": block, "R": red, "S": stick})
    shaped("rpg", ["IBI", " TS", "  S"], {"I": iron, "B": block, "T": tnt, "S": stick})
    shapeless("pistol_ammo", ["minecraft:copper_ingot", powder], 8)
    shapeless("smg_ammo", ["minecraft:iron_nugget"] * 3 + [powder], 12)
    shapeless("rifle_ammo", [iron, powder], 10)
    shapeless("sniper_ammo", [iron, powder, powder], 5)
    shapeless("rpg_rocket", [tnt, iron, powder], 2)


def gen_lang():
    en = {"itemGroup.hellaverse": "The Boys Hellaverse",
          "message.hellaverse.no_dimension": "This dimension is not available.",
          "message.hellaverse.pact_hint": "Alastor smiles: \"Make a deal, darling: /alastor deal <item> <1-15>. Everything has a price.\"",
          "message.hellaverse.pact_signed": "The deal is struck. You receive %s x %s... and Alastor will collect his price.",
          "message.hellaverse.pact_deal": "Another deal: %s x %s.",
          "message.hellaverse.pact_too_far": "Alastor must be within 16 blocks to make a deal.",
          "message.hellaverse.pact_players_only": "Only players can make a deal with Alastor.",
          "message.hellaverse.pact_released": "The deal with Alastor is broken.",
          "message.hellaverse.pact_item_taken": "Alastor took %s x %s from you...",
          "message.hellaverse.pact_teleport": "Alastor sends you somewhere else...",
          "message.hellaverse.pact_near_death": "Alastor's price: you feel life draining away..."}
    pt = {"itemGroup.hellaverse": "The Boys Hellaverse",
          "message.hellaverse.no_dimension": "Esta dimensão não está disponível.",
          "message.hellaverse.pact_hint": "Alastor sorri: \"Faça um acordo, querido: /alastor deal <item> <1-15>. Tudo tem um preço.\"",
          "message.hellaverse.pact_signed": "O acordo está selado. Você recebe %s x %s... e o Alastor cobrará o preço.",
          "message.hellaverse.pact_deal": "Mais um acordo: %s x %s.",
          "message.hellaverse.pact_too_far": "O Alastor precisa estar a até 16 blocos para fazer um acordo.",
          "message.hellaverse.pact_players_only": "Só jogadores podem fazer acordo com o Alastor.",
          "message.hellaverse.pact_released": "O acordo com o Alastor foi desfeito.",
          "message.hellaverse.pact_item_taken": "O Alastor levou %s x %s de você...",
          "message.hellaverse.pact_teleport": "O Alastor mandou você para outro lugar...",
          "message.hellaverse.pact_near_death": "O preço do Alastor: você sente a vida se esvaindo..."}
    for ent, label in (("homelander", "Homelander V1"), ("homelander_new", "Homelander"), ("kimiko", "Kimiko"), ("web_weaver", "Web Weaver"),
                        ("adam", "Adam"), ("soldier_boy", "Soldier Boy"),
                        ("lamplighter", "Lamplighter"), ("cherri_bomb", "Cherri Bomb"),
                        ("alastor", "Alastor"), ("frenchie", "Frenchie"), ("moxxie", "Moxxie"), ("asmodeus", "Asmodeus"), ("vox", "Vox"), ("stormfront", "Stormfront"), ("beelzebub", "Beelzebub"), ("billy_butcher", "Billy Butcher"), ("blitzo", "Blitzo"), ("satan", "Satan"), ("bombsight", "Bombsight"),
                        ("ryan", "Ryan"), ("octavia", "Octavia"),
                        ("a_train", "A-Train"), ("emberlynn_pinkle", "Emberlynn Pinkle"), ("the_deep", "The Deep"), ("carmilla", "Carmilla"), ("valentino", "Valentino"), ("mammon", "Mammon"), ("queen_maeve", "Queen Maeve"), ("velvette", "Velvette"), ("fizz", "Fizz"), ("firecracker", "Firecracker"), ("jack_from_jupiter", "Jack from Jupiter"), ("vaggie", "Vaggie"), ("translucent", "Translucent"), ("starlight", "Starlight"), ("millie", "Millie"), ("loona", "Loona"), ("stolas", "Stolas"), ("husk", "Husk"), ("black_noir_2", "Black Noir 2"), ("mothers_milk", "Mother's Milk"), ("billy_butcher_temp_v", "Billy Butcher Temp-V"), ("black_noir_comics", "Black Noir Comics"), ("lucifer", "Lucifer"), ("hughie", "Hughie"), ("lute", "Lute"), ("swatto", "Swatto"), ("robert_vernon", "Robert Vernon"), ("andrealphus", "Andrealphus"), ("vassago", "Vassago"), ("gunpowder", "Gunpowder"), ("crimson_countess", "Crimson Countess"), ("great_wide_wonder", "Great Wide Wonder"), ("zestial", "Zestial"), ("shockwave", "Shockwave"), ("eagle_the_archer", "Eagle the Archer"), ("striker", "Striker"), ("crimson", "Crimson"), ("oh_father", "Oh Father"), ("superhuman", "Superhuman"), ("hellhound", "Hellhound"), ("human", "Human"), ("imp", "Imp"), ("sinner", "Sinner")):
        en[f"entity.{MOD}.{ent}"] = label
        pt[f"entity.{MOD}.{ent}"] = label
        en[f"item.{MOD}.{ent}_spawn_egg"] = f"{label} Spawn Egg"
        pt[f"item.{MOD}.{ent}_spawn_egg"] = f"Ovo de Geração: {label}"
    for wid, (w_en, w_pt) in WEAPON_NAMES.items():
        en[f"item.{MOD}.{wid}"] = w_en
        pt[f"item.{MOD}.{wid}"] = w_pt
    en[f"block.{MOD}.elevator_pad"] = "Elevator Pad"
    pt[f"block.{MOD}.elevator_pad"] = "Placa de Elevador"
    en[f"block.{MOD}.president_chair"] = "Presidential Chair"
    pt[f"block.{MOD}.president_chair"] = "Cadeira Presidencial"
    en["key.hellaverse.tek_missile"] = "Tek-Knight missile"
    pt["key.hellaverse.tek_missile"] = "Míssil Tek-Knight"
    en["key.categories.hellaverse"] = "The Boys Hellaverse"
    pt["key.categories.hellaverse"] = "The Boys Hellaverse"
    en[f"entity.{MOD}.shadow_demon"] = "Shadow Demon"
    pt[f"entity.{MOD}.shadow_demon"] = "Demônio de Sombra"
    en[f"tooltip.{MOD}.alastor_staff"] = "Right-click: summons shadow demons that protect you"
    pt[f"tooltip.{MOD}.alastor_staff"] = "Botão direito: invoca demônios de sombra que protegem você"
    en[f"tooltip.{MOD}.gun_ammo"] = "Ammo: %s"
    pt[f"tooltip.{MOD}.gun_ammo"] = "Munição: %s"
    en[f"entity.{MOD}.black_noir"] = "Black Noir"
    pt[f"entity.{MOD}.black_noir"] = "Black Noir"
    en[f"item.{MOD}.black_noir_spawn_egg"] = "Black Noir Spawn Egg"
    pt[f"item.{MOD}.black_noir_spawn_egg"] = "Ovo de Geração: Black Noir"
    for r in RINGS:
        en[f"block.{MOD}.{r['id']}_soil"] = r["soil_en"]
        pt[f"block.{MOD}.{r['id']}_soil"] = r["soil_pt"]
        en[f"item.{MOD}.{r['id']}_key"] = f"Key: {r['en']}"
        pt[f"item.{MOD}.{r['id']}_key"] = f"Chave: {r['pt']}"
    write_json(f"{ASSETS}/lang/en_us.json", en)
    write_json(f"{ASSETS}/lang/pt_br.json", pt)


# ----------------------------------------------------------------------------- dados de mundo
def gen_dimension_type(ring):
    obj = {
        "ultrawarm": False, "natural": True, "coordinate_scale": 1.0,
        "has_skylight": True, "has_ceiling": False, "ambient_light": 0.0,
        "monster_spawn_light_level": 15 if ring["dark"] else
        {"type": "minecraft:uniform", "value": {"min_inclusive": 0, "max_inclusive": 7}},
        "monster_spawn_block_light_limit": 0, "piglin_safe": False, "bed_works": True,
        "respawn_anchor_works": False, "has_raids": False,
        "logical_height": 384, "min_y": -64, "height": 384,
        "infiniburn": "#minecraft:infiniburn_overworld", "effects": ring["effects"],
    }
    if ring["fixed_time"] is not None:
        obj["fixed_time"] = ring["fixed_time"]
    write_json(f"{DATA}/dimension_type/{ring['id']}.json", obj)


def gen_dimension(ring):
    write_json(f"{DATA}/dimension/{ring['id']}.json", {
        "type": f"{MOD}:{ring['id']}",
        "generator": {
            "type": f"{MOD}:ring",
            "settings": "minecraft:overworld",
            "soil": f"{MOD}:{ring['id']}_soil",
            "biome_source": {"type": "minecraft:fixed", "biome": f"{MOD}:{ring['id']}"},
        },
    })


def gen_biome(ring):
    spawners = {k: [] for k in ("monster", "creature", "ambient", "axolotls",
                                "underground_water_creature", "water_creature",
                                "water_ambient", "misc")}
    spawners["monster"] = ring["monsters"]
    if not ring["dark"]:  # paraiso: so animais pacificos
        spawners["creature"] = [
            {"type": "minecraft:sheep", "weight": 12, "minCount": 4, "maxCount": 4},
            {"type": "minecraft:pig", "weight": 10, "minCount": 4, "maxCount": 4},
            {"type": "minecraft:chicken", "weight": 10, "minCount": 4, "maxCount": 4},
            {"type": "minecraft:cow", "weight": 8, "minCount": 4, "maxCount": 4},
            {"type": "minecraft:horse", "weight": 5, "minCount": 2, "maxCount": 6},
        ]
    steps = [[] for _ in range(11)]
    steps[6] = list(ORES)
    for feature in ring["features"]:
        steps[FEATURE_STEPS[feature]].append(feature)
    write_json(f"{DATA}/worldgen/biome/{ring['id']}.json", {
        "has_precipitation": not ring["dark"],
        "temperature": 0.8, "downfall": 0.4,
        "effects": {"sky_color": ring["sky"], "fog_color": ring["fog"],
                    "water_color": ring["water"], "water_fog_color": ring["water_fog"]},
        "spawners": spawners, "spawn_costs": {},
        "carvers": {"air": ["minecraft:cave", "minecraft:cave_extra_underground", "minecraft:canyon"]},
        "features": steps,
    })


def gen_features():
    for name, chance in (("volcano", 6), ("farm", 5)):
        write_json(f"{DATA}/worldgen/configured_feature/{name}.json",
                   {"type": f"{MOD}:{name}", "config": {}})
        write_json(f"{DATA}/worldgen/placed_feature/{name}.json", {
            "feature": f"{MOD}:{name}",
            "placement": [{"type": "minecraft:rarity_filter", "chance": chance},
                          {"type": "minecraft:in_square"},
                          {"type": "minecraft:heightmap", "heightmap": "WORLD_SURFACE_WG"},
                          {"type": "minecraft:biome"}],
        })


def gen_tags():
    soils = [f"{MOD}:{r['id']}_soil" for r in RINGS]
    for tag in ("mineable/shovel", "stone_ore_replaceables",
                "deepslate_ore_replaceables", "overworld_carver_replaceables"):
        write_json(f"{VANILLA_DATA}/tags/blocks/{tag}.json", {"replace": False, "values": soils})


# Personagens com skin propria (textures/entity/<nome>.png e mantida a mao, nao e gerada aqui).
CHARACTERS = ("black_noir", "homelander", "homelander_new", "kimiko", "web_weaver", "adam", "soldier_boy", "lamplighter", "cherri_bomb", "alastor", "frenchie", "moxxie", "asmodeus", "vox", "stormfront", "beelzebub", "billy_butcher", "blitzo", "satan", "bombsight", "ryan", "octavia", "a_train", "emberlynn_pinkle", "the_deep", "carmilla", "valentino", "mammon", "queen_maeve", "velvette", "fizz", "firecracker", "jack_from_jupiter", "vaggie", "translucent", "starlight", "millie", "loona", "stolas", "husk", "black_noir_2", "mothers_milk", "billy_butcher_temp_v", "black_noir_comics", "lucifer", "hughie", "lute", "swatto", "robert_vernon", "andrealphus", "vassago", "gunpowder", "crimson_countess", "great_wide_wonder", "zestial", "shockwave", "eagle_the_archer", "striker", "crimson", "oh_father", "superhuman", "hellhound", "human", "imp", "sinner")


def gen_characters():
    for name in CHARACTERS:
        write_json(f"{ASSETS}/models/item/{name}_spawn_egg.json",
                   {"parent": "minecraft:item/template_spawn_egg"})


def gen_lighter():
    """Isqueiro do Lamplighter (16x16): corpo de metal com chama."""
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    for x in range(5, 11):
        for y in range(7, 14):
            shade = (70, 70, 78, 255) if x in (5, 10) else (110, 110, 120, 255)
            px[x, y] = shade
    for x in range(5, 11):
        px[x, 7] = (170, 170, 180, 255)
        px[x, 13] = (45, 45, 52, 255)
    for x in range(7, 9):
        for y in range(5, 7):
            px[x, y] = (150, 150, 160, 255)
    for (x, y, c) in ((7, 4, (255, 210, 60, 255)), (8, 4, (255, 210, 60, 255)),
                      (7, 3, (255, 140, 20, 255)), (8, 3, (255, 140, 20, 255)),
                      (8, 2, (255, 70, 10, 255)), (7, 5, (255, 230, 120, 255))):
        px[x, y] = c
    img.save(f"{ASSETS}/textures/item/lighter.png")
    write_json(f"{ASSETS}/models/item/lighter.json",
               {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/lighter"}})


def gen_shadow_demon():
    """Skin do demonio de sombra: corpo preto com olhos e detalhes verdes brilhantes."""
    img = Image.new("RGBA", (64, 64), (10, 10, 14, 255))
    px = img.load()
    rng = random.Random(7)
    for y in range(64):
        for x in range(64):
            v = rng.randint(0, 8)
            px[x, y] = (10 + v, 10 + v, 14 + v, 255)
    # remove as camadas de sobreposicao (chapeu, jaqueta, mangas e calcas externas)
    for box in ((32, 0, 64, 16), (0, 32, 16, 48), (16, 32, 40, 48), (40, 32, 56, 48),
                (0, 48, 16, 64), (48, 48, 64, 64)):
        for y in range(box[1], box[3]):
            for x in range(box[0], box[2]):
                px[x, y] = (0, 0, 0, 0)
    green, glow = (40, 255, 110, 255), (170, 255, 200, 255)
    for (x, y) in ((9, 12), (10, 12), (13, 12), (14, 12)):
        px[x, y] = green
    px[10, 12] = glow
    px[13, 12] = glow
    for x in range(10, 14):          # sorriso
        px[x, 14] = (30, 200, 90, 255)
    for y in range(20, 32):          # linha verde no peito e costas
        px[21 + 0, y] = (30, 200, 90, 255) if y % 3 else (10, 10, 14, 255)
        px[34, y] = (30, 200, 90, 255) if y % 3 else (10, 10, 14, 255)
    for x in range(40, 56):          # punhos
        px[x, 31] = (30, 200, 90, 255)
    save_png(img, f"{ASSETS}/textures/entity/shadow_demon.png")


def gen_solid_skins():
    """Skins de cor solida (provisorias) ate haver texturas reais. Substitua os PNGs por skins 64x64."""
    for name, color in (("frenchie", (30, 90, 220, 255)), ("moxxie", (200, 50, 45, 255)),
                        ("asmodeus", (35, 100, 255, 255)),
                        ("satan", (200, 15, 15, 255)), ("bombsight", (115, 72, 36, 255)),
                        ("ryan", (205, 25, 25, 255)), ("octavia", (14, 14, 18, 255))):
        path = f"{ASSETS}/textures/entity/{name}.png"
        if not os.path.exists(path):  # nao sobrescreve se ja houver uma skin real
            save_png(Image.new("RGBA", (64, 64), color), path)


def gen_crowbar():
    """Pe de cabra (16x16): haste de ferro vermelha com ponta curva."""
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    red, dark, steel = (190, 35, 35, 255), (110, 20, 20, 255), (170, 170, 178, 255)
    for i in range(2, 13):           # haste diagonal
        px[i, 15 - i] = red
        px[i + 1, 15 - i] = dark if i % 2 else red
    for (x, y) in ((1, 13), (1, 14), (2, 14), (0, 14), (0, 15), (1, 15)):  # ponta curva
        px[x, y] = steel
    for (x, y) in ((13, 2), (14, 1), (14, 2), (13, 1), (12, 1)):           # cabo
        px[x, y] = steel
    img.save(f"{ASSETS}/textures/item/crowbar.png")
    write_json(f"{ASSETS}/models/item/crowbar.json",
               {"parent": "minecraft:item/handheld", "textures": {"layer0": f"{MOD}:item/crowbar"}})


def gen_spear_model():
    """Modelo da lanca (a textura spear.png e a enviada pelo usuario)."""
    write_json(f"{ASSETS}/models/item/spear.json",
               {"parent": "minecraft:item/handheld", "textures": {"layer0": f"{MOD}:item/spear"}})
    for piece in ("helmet", "chestplate", "leggings", "boots"):
        write_json(f"{ASSETS}/models/item/tek_knight_{piece}.json",
                   {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/tek_knight_{piece}"}})
    write_json(f"{ASSETS}/models/item/angelic_sword.json",
               {"parent": "minecraft:item/handheld", "textures": {"layer0": f"{MOD}:item/angelic_sword"}})


def gen_playing_card():
    """Carta de baralho (16x16): carta branca com borda e um naipe vermelho."""
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    white, edge, red = (245, 245, 245, 255), (60, 60, 70, 255), (200, 30, 40, 255)
    for x in range(4, 12):
        for y in range(1, 15):
            px[x, y] = edge if x in (4, 11) or y in (1, 14) else white
    for (x, y) in ((6, 6), (7, 6), (9, 6), (10, 6), (6, 7), (7, 7), (8, 7), (9, 7), (10, 7),
                   (6, 8), (7, 8), (8, 8), (9, 8), (10, 8), (7, 9), (8, 9), (9, 9), (8, 10)):
        px[x, y] = red
    img.save(f"{ASSETS}/textures/item/playing_card.png")
    write_json(f"{ASSETS}/models/item/playing_card.json",
               {"parent": "minecraft:item/generated", "textures": {"layer0": f"{MOD}:item/playing_card"}})


def main():
    gen_playing_card()
    gen_spear_model()
    gen_crowbar()
    gen_solid_skins()
    gen_shadow_demon()
    gen_lighter()
    gen_characters()
    gen_weapons()
    for ring in RINGS:
        gen_block_and_item_assets(ring)
        gen_dimension_type(ring)
        gen_dimension(ring)
        gen_biome(ring)
    gen_features()
    gen_tags()
    gen_lang()
    save_png(pentagram_texture(), f"{ASSETS}/textures/environment/pentagram.png")
    print(f"OK: {len(RINGS)} dimensoes geradas.")


if __name__ == "__main__":
    main()
