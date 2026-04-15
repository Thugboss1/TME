// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.colour;

import codechicken.lib.math.MathHelper;
import java.awt.image.BufferedImage;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.util.ResourceLocation;

public class CustomGradient
{
    public int[] gradient;
    
    public CustomGradient(final ResourceLocation textureFile) {
        final BufferedImage img = TextureUtils.loadBufferedImage(textureFile);
        if (img == null) {
            throw new RuntimeException("File not found: " + textureFile.toString());
        }
        final int[] data = new int[img.getWidth()];
        img.getRGB(0, 0, img.getWidth(), 1, data, 0, img.getWidth());
        this.gradient = new int[img.getWidth()];
        for (int i = 0; i < data.length; ++i) {
            this.gradient[i] = (data[i] << 8 | (data[i] >> 24 & 0xFF));
        }
    }
    
    public ColourRGBA getColour(final double position) {
        return new ColourRGBA(this.getColourI(position));
    }
    
    public int getColourI(final double position) {
        final int off = (int)MathHelper.clip(this.gradient.length * position, 0.0, this.gradient.length - 1);
        return this.gradient[off];
    }
}
