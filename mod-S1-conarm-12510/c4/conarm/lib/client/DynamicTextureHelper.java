// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.client;

import net.minecraft.nbt.NBTTagCompound;
import com.google.common.cache.CacheBuilder;
import javax.annotation.Nonnull;
import java.awt.Graphics2D;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.List;
import net.minecraft.client.renderer.texture.DynamicTexture;
import java.awt.image.ImageObserver;
import java.awt.Image;
import c4.conarm.lib.modifiers.IArmorModelModifier;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.client.CustomTextureCreator;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import c4.conarm.lib.materials.ArmorMaterialType;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.TagUtil;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.util.concurrent.ExecutionException;
import c4.conarm.ConstructsArmory;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import com.google.common.cache.Cache;

public class DynamicTextureHelper
{
    private static Cache<CacheKey, ResourceLocation> dynamicTextureCache;
    
    public static ResourceLocation getCachedTexture(final ItemStack stack) {
        final CacheKey key = getCacheKey(stack);
        ResourceLocation rl = null;
        if (stack.func_77973_b() instanceof TinkersArmor) {
            try {
                rl = (ResourceLocation)DynamicTextureHelper.dynamicTextureCache.get((Object)key, () -> getCombinedTexture(stack, (TinkersArmor)stack.func_77973_b()));
            }
            catch (final ExecutionException e) {
                ConstructsArmory.logger.error("Error fetching texture from cache!");
            }
            catch (final UncheckedExecutionException e2) {
                ConstructsArmory.logger.error("Unknown error while fetching texture from cache!");
            }
        }
        return rl;
    }
    
    public static void refreshCache() {
        DynamicTextureHelper.dynamicTextureCache.invalidateAll();
    }
    
    @Nonnull
    private static ResourceLocation getCombinedTexture(final ItemStack stack, final TinkersArmor armor) {
        final List<BufferedImage> bufferedImages = Lists.newArrayList();
        final List<Material> materials = TinkerUtil.getMaterialsFromTagList(TagUtil.getBaseMaterialsTagList(stack));
        final List<IModifier> modifiers = (List<IModifier>)TinkerUtil.getModifiers(stack);
        int textureHeight = 0;
        int textureWidth = 0;
        for (int i = 0; i < materials.size(); ++i) {
            final Material material = materials.get(i);
            final String identifier = material.getIdentifier();
            String partIn = null;
            switch (i) {
                case 0: {
                    partIn = ArmorMaterialType.CORE;
                    break;
                }
                case 1: {
                    partIn = ArmorMaterialType.PLATES;
                    break;
                }
                case 2: {
                    if (materials.size() > 3) {
                        partIn = ArmorMaterialType.PLATES;
                        break;
                    }
                    partIn = ArmorMaterialType.TRIM;
                    break;
                }
                default: {
                    partIn = ArmorMaterialType.TRIM;
                    break;
                }
            }
            final TextureMap map = Minecraft.func_71410_x().func_147117_R();
            final String loc = armor.getArmorModelTexture(stack, partIn);
            TextureAtlasSprite sprite = map.getTextureExtry(String.format("%s_%s", loc, identifier));
            if (sprite == null) {
                if (material.renderInfo.getTextureSuffix() != null) {
                    sprite = map.getTextureExtry(String.format("%s_%s", loc, material.renderInfo.getTextureSuffix()));
                    if (sprite == null) {
                        sprite = map.getTextureExtry(loc);
                    }
                }
                else {
                    sprite = map.getTextureExtry(loc);
                }
            }
            if (sprite != null) {
                int iconWidth = sprite.func_94211_a();
                int iconHeight = sprite.func_94216_b();
                sprite.func_110970_k();
                int frameCount = sprite.func_110970_k();
                if (textureHeight < iconHeight) {
                    textureHeight = iconHeight;
                }
                if (textureWidth < iconWidth) {
                    textureWidth = iconWidth;
                }
                if (iconWidth <= 0 || iconHeight <= 0 || frameCount <= 0) {
                    sprite = map.getTextureExtry(loc);
                    if (sprite == null) {
                        continue;
                    }
                    iconWidth = sprite.func_94211_a();
                    iconHeight = sprite.func_94216_b();
                    sprite.func_110970_k();
                    frameCount = sprite.func_110970_k();
                    if (iconWidth <= 0 || iconHeight <= 0) {
                        continue;
                    }
                    if (frameCount <= 0) {
                        continue;
                    }
                }
                final BufferedImage bufferedImage = new BufferedImage(iconWidth, iconHeight * frameCount, 6);
                for (int j = 0; j < frameCount; ++j) {
                    final int[][] frameTextureData = sprite.func_147965_a(j);
                    final int[] largestMipMapTextureData = frameTextureData[0];
                    bufferedImage.setRGB(0, j * iconHeight, iconWidth, iconHeight, largestMipMapTextureData, 0, iconWidth);
                }
                if (material.renderInfo.useVertexColoring() && !CustomTextureCreator.exists(loc + "_" + material.identifier)) {
                    final int color = material.renderInfo.getVertexColor();
                    int a = color >> 24;
                    if (a == 0) {
                        a = 255;
                    }
                    final int r = color >> 16 & 0xFF;
                    final int g = color >> 8 & 0xFF;
                    final int b = color & 0xFF;
                    final float R = r / 255.0f;
                    final float G = g / 255.0f;
                    final float B = b / 255.0f;
                    final float A = a / 255.0f;
                    for (int k = 0; k < bufferedImage.getWidth(); ++k) {
                        for (int l = 0; l < bufferedImage.getHeight(); ++l) {
                            int ax = bufferedImage.getColorModel().getAlpha(bufferedImage.getRaster().getDataElements(k, l, null));
                            int rx = bufferedImage.getColorModel().getRed(bufferedImage.getRaster().getDataElements(k, l, null));
                            int gx = bufferedImage.getColorModel().getGreen(bufferedImage.getRaster().getDataElements(k, l, null));
                            int bx = bufferedImage.getColorModel().getBlue(bufferedImage.getRaster().getDataElements(k, l, null));
                            rx *= (int)R;
                            gx *= (int)G;
                            bx *= (int)B;
                            ax *= (int)A;
                            bufferedImage.setRGB(k, l, ax << 24 | rx << 16 | gx << 8 | bx);
                        }
                    }
                }
                bufferedImages.add(bufferedImage);
            }
        }
        for (final IModifier modifier : modifiers) {
            final TextureMap map2 = Minecraft.func_71410_x().func_147117_R();
            String loc2;
            if (modifier instanceof IArmorMaterialTexture) {
                loc2 = ((IArmorMaterialTexture)modifier).getBaseTexture();
            }
            else {
                if (!(modifier instanceof IArmorModelModifier)) {
                    continue;
                }
                loc2 = String.format("%s_%s", ((IArmorModelModifier)modifier).getModelTextureLocation(), modifier.getIdentifier());
            }
            final TextureAtlasSprite sprite2 = map2.func_110572_b(loc2);
            if (sprite2 == map2.func_174944_f()) {
                continue;
            }
            final int iconWidth2 = sprite2.func_94211_a();
            final int iconHeight2 = sprite2.func_94216_b();
            final int frameCount2 = sprite2.func_110970_k();
            if (iconWidth2 <= 0 || iconHeight2 <= 0) {
                continue;
            }
            if (frameCount2 <= 0) {
                continue;
            }
            final BufferedImage bufferedImage2 = new BufferedImage(iconWidth2, iconHeight2 * frameCount2, 6);
            for (int m = 0; m < frameCount2; ++m) {
                final int[][] frameTextureData2 = sprite2.func_147965_a(m);
                final int[] largestMipMapTextureData2 = frameTextureData2[0];
                bufferedImage2.setRGB(0, m * iconHeight2, iconWidth2, iconHeight2, largestMipMapTextureData2, 0, iconWidth2);
            }
            bufferedImages.add(bufferedImage2);
        }
        final BufferedImage combined = new BufferedImage(textureWidth, textureHeight, 6);
        final Graphics2D g2 = combined.createGraphics();
        for (final BufferedImage img : bufferedImages) {
            g2.drawImage(img, 0, 0, null);
        }
        g2.dispose();
        return Minecraft.func_71410_x().func_110434_K().func_110578_a("constructsarmor", new DynamicTexture(combined));
    }
    
    public static CacheKey getCacheKey(final ItemStack stack) {
        return new CacheKey(stack);
    }
    
    static {
        DynamicTextureHelper.dynamicTextureCache = (Cache<CacheKey, ResourceLocation>)CacheBuilder.newBuilder().maximumSize(1000L).build();
    }
    
    public static class CacheKey
    {
        final NBTTagCompound data;
        
        public CacheKey(final ItemStack stack) {
            this.data = TagUtil.getTagSafe(stack);
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final CacheKey cacheKey = (CacheKey)o;
            return (this.data != null) ? this.data.equals((Object)cacheKey.data) : (cacheKey.data == null);
        }
        
        @Override
        public int hashCode() {
            return (this.data != null) ? this.data.hashCode() : 0;
        }
    }
}
