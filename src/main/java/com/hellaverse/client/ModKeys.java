package com.hellaverse.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public final class ModKeys {
    public static final KeyMapping TEK_MISSILE = new KeyMapping("key.hellaverse.tek_missile",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.hellaverse");

    private ModKeys() {}
}
