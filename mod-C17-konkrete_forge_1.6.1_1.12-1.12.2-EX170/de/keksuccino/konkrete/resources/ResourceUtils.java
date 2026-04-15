// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.resources;

import java.io.IOException;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.Minecraft;
import java.awt.image.BufferedImage;
import net.minecraft.util.ResourceLocation;

public class ResourceUtils
{
    public static String[] splitToNamespaceAndPath(final String fullPath, final char splitter) {
        final String[] s = { "minecraft", fullPath };
        final int i = fullPath.indexOf(splitter);
        if (i >= 0) {
            s[1] = fullPath.substring(i + 1, fullPath.length());
            if (i >= 1) {
                s[0] = fullPath.substring(0, i);
            }
        }
        return s;
    }
    
    public static BufferedImage getImageResourceAsStream(final ResourceLocation r) {
        try {
            return TextureUtil.func_177053_a(Minecraft.func_71410_x().func_110442_L().func_110536_a(r).func_110527_b());
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
