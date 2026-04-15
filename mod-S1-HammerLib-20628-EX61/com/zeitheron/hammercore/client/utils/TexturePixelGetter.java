// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.util.HashMap;
import java.util.Iterator;
import java.awt.image.BufferedImage;
import java.util.Set;
import java.io.IOException;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.util.HashSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import java.util.Map;

public class TexturePixelGetter
{
    private static final Map<String, int[]> colors;
    
    @SubscribeEvent
    public void reloadTexture(final TextureStitchEvent e) {
        TexturePixelGetter.colors.clear();
    }
    
    public static int[] getAllColors(final ItemStack stack) {
        final IBakedModel model = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(stack);
        TextureAtlasSprite spr = model.func_177554_e();
        if (spr == null) {
            spr = Minecraft.func_71410_x().func_147117_R().func_174944_f();
        }
        final ResourceLocation resourcelocation = new ResourceLocation(spr.func_94215_i());
        return getAllColors(resourcelocation.func_110624_b() + ":" + String.format("%s/%s%s", "textures", resourcelocation.func_110623_a(), ".png"));
    }
    
    public static int[] getAllColors(final String texture) {
        if (TexturePixelGetter.colors.containsKey(texture)) {
            return TexturePixelGetter.colors.get(texture);
        }
        if (texture.equals("minecraft:textures/missingno.png") || texture.equals("textures/missingno.png")) {
            TexturePixelGetter.colors.put(texture, new int[] { 16711935, 0 });
        }
        else {
            try {
                final Set<Integer> ints = new HashSet<Integer>();
                final BufferedImage img = TextureUtil.func_177053_a(Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation(texture)).func_110527_b());
                for (int x = 0; x < img.getWidth(); ++x) {
                    for (int y = 0; y < img.getHeight(); ++y) {
                        final int rgb = img.getRGB(x, y);
                        if (ColorHelper.getAlpha(rgb) > 0.0f) {
                            ints.add(rgb);
                        }
                    }
                }
                final int[] buf = new int[ints.size()];
                int pointer = 0;
                for (final Integer i : ints) {
                    buf[pointer] = i;
                    ++pointer;
                }
                TexturePixelGetter.colors.put(texture, buf);
            }
            catch (final IOException e) {
                e.printStackTrace();
                TexturePixelGetter.colors.put(texture, new int[0]);
            }
        }
        return TexturePixelGetter.colors.get(texture);
    }
    
    static {
        colors = new HashMap<String, int[]>();
    }
}
