// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import javax.imageio.ImageTypeSpecifier;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;

public class SpriteGenBase extends SpriteLoader
{
    private final int frameNo;
    
    public SpriteGenBase(final String spriteName, final int frameNo) {
        super(spriteName);
        this.frameNo = frameNo;
    }
    
    @Override
    public boolean load(final IResourceManager manager, final ResourceLocation location) {
        final int mipmapLevels = Minecraft.func_71410_x().field_71474_y.field_151442_I;
        final BufferedImage[] abufferedimage = new BufferedImage[1 + mipmapLevels];
        final int w = 16;
        final int h = 16;
        final int total_h = h * this.frameNo;
        final BufferedImage newImage = ImageTypeSpecifier.createFromBufferedImageType(2).createBufferedImage(w, total_h);
        for (int i = 0; i < this.frameNo; ++i) {
            ImageTypeSpecifier.createFromBufferedImageType(2).createBufferedImage(w, total_h);
        }
        abufferedimage[0] = newImage;
        this.func_147963_d(mipmapLevels);
        return false;
    }
}
