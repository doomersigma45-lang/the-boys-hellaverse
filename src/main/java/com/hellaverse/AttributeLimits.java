package com.hellaverse;

import java.lang.reflect.Field;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * O Minecraft limita a vida maxima (generic.max_health) a 1024, entao bosses com mais vida que isso ficavam com
 * 1024. Aqui o limite e aumentado (nos dois lados, cliente e servidor) para que os valores do mod valham de verdade.
 */
public final class AttributeLimits {
    private static final Logger LOGGER = LoggerFactory.getLogger("hellaverse");
    /** Teto novo para a vida maxima. */
    public static final double NEW_MAX_HEALTH_CAP = 1_000_000.0D;

    private AttributeLimits() {
    }

    public static void raiseMaxHealthCap() {
        if (!(Attributes.MAX_HEALTH instanceof RangedAttribute ranged)) {
            return;
        }
        try {
            for (Field field : RangedAttribute.class.getDeclaredFields()) {
                if (field.getType() != double.class || java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                    continue;
                }
                field.setAccessible(true);
                // O unico campo double com valor 1024 e o "maxValue" (os outros sao minimo = 1 e padrao = 20).
                if (field.getDouble(ranged) == 1024.0D) {
                    field.setDouble(ranged, NEW_MAX_HEALTH_CAP);
                    LOGGER.info("Limite de vida maxima aumentado de 1024 para {}", (long) NEW_MAX_HEALTH_CAP);
                    return;
                }
            }
            LOGGER.warn("Nao foi possivel encontrar o limite de vida maxima para aumentar.");
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOGGER.error("Falha ao aumentar o limite de vida maxima", e);
        }
    }
}
