// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import com.google.common.cache.CacheLoader;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.utils.helpers.CIELabHelper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.utils.datastructures.SidedCacheLoader;
import com.google.common.cache.CacheBuilder;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import java.util.concurrent.ExecutionException;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import com.google.common.cache.LoadingCache;

public class FluidColors
{
    public static final LoadingCache<Fluid, Integer> FLUID_COLOR;
    
    public static int getColor(final FluidStack stack) {
        final Fluid fluid;
        if (stack == null || (fluid = stack.getFluid()) == null) {
            return -1;
        }
        final int color = fluid.getColor(stack);
        int base_color;
        try {
            base_color = (int)FluidColors.FLUID_COLOR.get((Object)fluid);
        }
        catch (final ExecutionException ignore) {
            FluidColors.FLUID_COLOR.put((Object)fluid, (Object)(-1));
            base_color = -1;
        }
        if (color == -1) {
            return base_color;
        }
        final float r = ColorHelper.getRF(color) * ColorHelper.getRF(base_color);
        final float g = ColorHelper.getGF(color) * ColorHelper.getGF(base_color);
        final float b = ColorHelper.getBF(color) * ColorHelper.getBF(base_color);
        return ColorHelper.colorClamp(r, g, b, 1.0f);
    }
    
    static {
        FLUID_COLOR = CacheBuilder.newBuilder().build((CacheLoader)new SidedCacheLoader<Fluid, Integer>() {
            @SideOnly(Side.SERVER)
            public Integer applyServer(final Fluid input) {
                return -1;
            }
            
            @SideOnly(Side.CLIENT)
            public Integer applyClient(final Fluid fluid) {
                final TextureMap textureMapBlocks = Minecraft.func_71410_x().func_147117_R();
                final ResourceLocation fluidStill = fluid.getStill();
                TextureAtlasSprite fluidStillSprite = null;
                if (fluidStill != null) {
                    fluidStillSprite = textureMapBlocks.getTextureExtry(fluidStill.toString());
                }
                if (fluidStillSprite == null) {
                    return -1;
                }
                if (fluidStillSprite.func_110970_k() == 0) {
                    return -1;
                }
                final int[][] pixels = fluidStillSprite.func_147965_a(0);
                int pr = 0;
                int pg = 0;
                int pb = 0;
                int pn = 0;
                for (final int[] array2 : pixels) {
                    final int[] pixel = array2;
                    for (final int i : array2) {
                        if (ColorHelper.getA(i) >= 16) {
                            final float[] lab = CIELabHelper.rgb2lab(i, new float[3]);
                            ++pn;
                            pr += (int)lab[0];
                            pg += (int)lab[1];
                            pb += (int)lab[2];
                        }
                    }
                }
                if (pn == 0) {
                    return -1;
                }
                final float[] rgb = CIELabHelper.lab2rgb(pr / (float)pn, pg / (float)pn, pb / (float)pn, new float[3]);
                return ColorHelper.colorClamp(rgb[0], rgb[1], rgb[2], 1.0f);
            }
        });
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new IResourceManagerReloadListener() {
                    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
                        FluidColors.FLUID_COLOR.invalidateAll();
                    }
                });
            }
        });
    }
}
