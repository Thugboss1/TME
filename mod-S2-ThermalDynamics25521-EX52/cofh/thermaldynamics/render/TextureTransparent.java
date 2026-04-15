// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import java.awt.image.BufferedImage;
import net.minecraft.client.settings.GameSettings;
import java.io.IOException;
import cofh.thermaldynamics.ThermalDynamics;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.renderer.texture.PngSizeInfo;
import codechicken.lib.texture.CustomIResource;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import java.util.function.Function;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TextureTransparent extends TextureAtlasSprite
{
    byte transparency;
    ResourceLocation location;
    
    public static TextureAtlasSprite registerTransparentIcon(final TextureMap textureMap, final String name, final byte transparency) {
        if (transparency == -1) {
            return textureMap.func_174942_a(new ResourceLocation(name));
        }
        TextureAtlasSprite icon = textureMap.getTextureExtry(transformedName(name, transparency));
        if (icon == null) {
            icon = new TextureTransparent(name, transparency);
            textureMap.setTextureEntry(icon);
        }
        return icon;
    }
    
    protected TextureTransparent(final String icon, final byte transparency) {
        super(transformedName(icon, transparency));
        this.transparency = transparency;
        String s1 = "minecraft";
        String s2 = icon;
        final int i = icon.indexOf(58);
        if (i >= 0) {
            s2 = icon.substring(i + 1, icon.length());
            if (i > 1) {
                s1 = icon.substring(0, i);
            }
        }
        this.location = new ResourceLocation(s1, "textures/" + s2 + ".png");
    }
    
    private static String transformedName(final String icon, final byte transparency) {
        return icon + "_trans_" + transparency;
    }
    
    public boolean hasCustomLoader(final IResourceManager manager, final ResourceLocation location) {
        return true;
    }
    
    public boolean load(final IResourceManager p_110571_1_, final ResourceLocation location, final Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
        final GameSettings settings = Minecraft.func_71410_x().field_71474_y;
        try {
            final IResource iresource = p_110571_1_.func_110536_a(this.location);
            final BufferedImage image = ImageIO.read(iresource.func_110527_b());
            final int[] data = new int[image.getWidth() * image.getHeight()];
            image.getRGB(0, 0, image.getWidth(), image.getHeight(), data, 0, image.getWidth());
            for (int i = 0; i < data.length; ++i) {
                if ((data[i] & 0xFF000000) != 0x0) {
                    data[i] = ((data[i] & 0xFFFFFF) | this.transparency << 24);
                }
            }
            image.setRGB(0, 0, image.getWidth(), image.getHeight(), data, 0, image.getWidth());
            final AnimationMetadataSection metadataSection = (AnimationMetadataSection)iresource.func_110526_a("animation");
            final PngSizeInfo sizeInfo = PngSizeInfo.func_188532_a((IResource)new CustomIResource(this.location, image, iresource));
            final CustomIResource resource = new CustomIResource(this.location, image, iresource);
            this.func_188538_a(sizeInfo, metadataSection != null);
            this.func_188539_a((IResource)resource, settings.field_151442_I + 1);
        }
        catch (final IOException ioexception1) {
            ThermalDynamics.LOG.error("Using missing texture, unable to load " + this.location, (Throwable)ioexception1);
            return true;
        }
        return false;
    }
}
