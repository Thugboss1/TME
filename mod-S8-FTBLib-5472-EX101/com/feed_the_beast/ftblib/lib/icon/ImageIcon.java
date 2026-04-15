// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.client.PixelBuffer;
import com.feed_the_beast.ftblib.lib.client.IPixelBuffer;
import com.google.common.base.Objects;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class ImageIcon extends Icon
{
    public static final ResourceLocation MISSING_IMAGE;
    public final ResourceLocation texture;
    public double minU;
    public double minV;
    public double maxU;
    public double maxV;
    public double tileSize;
    public Color4I color;
    
    public ImageIcon(final ResourceLocation tex) {
        this.texture = tex;
        this.minU = 0.0;
        this.minV = 0.0;
        this.maxU = 1.0;
        this.maxV = 1.0;
        this.tileSize = 0.0;
        this.color = Color4I.WHITE;
    }
    
    @Override
    public ImageIcon copy() {
        final ImageIcon icon = new ImageIcon(this.texture);
        icon.minU = this.minU;
        icon.minV = this.minV;
        icon.maxU = this.maxU;
        icon.maxV = this.maxV;
        icon.tileSize = this.tileSize;
        return icon;
    }
    
    @Override
    protected void setProperties(final IconProperties properties) {
        super.setProperties(properties);
        this.minU = properties.getDouble("u0", this.minU);
        this.minV = properties.getDouble("v0", this.minV);
        this.maxU = properties.getDouble("u1", this.maxU);
        this.maxV = properties.getDouble("v1", this.maxV);
        this.tileSize = properties.getDouble("tile_size", this.tileSize);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void bindTexture() {
        final TextureManager manager = Minecraft.func_71410_x().func_110434_K();
        ITextureObject tex = manager.func_110581_b(this.texture);
        if (tex == null) {
            tex = (ITextureObject)new SimpleTexture(this.texture);
            manager.func_110579_a(this.texture, tex);
        }
        GlStateManager.func_179144_i(tex.func_110552_b());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        this.bindTexture();
        if (this.tileSize <= 0.0) {
            GuiHelper.drawTexturedRect(x, y, w, h, this.color, this.minU, this.minV, this.maxU, this.maxV);
        }
        else {
            final int r = this.color.redi();
            final int g = this.color.greeni();
            final int b = this.color.bluei();
            final int a = this.color.alphai();
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            buffer.func_181662_b((double)x, (double)(y + h), 0.0).func_187315_a(x / this.tileSize, (y + h) / this.tileSize).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a((x + w) / this.tileSize, (y + h) / this.tileSize).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b((double)(x + w), (double)y, 0.0).func_187315_a((x + w) / this.tileSize, y / this.tileSize).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b((double)x, (double)y, 0.0).func_187315_a(x / this.tileSize, y / this.tileSize).func_181669_b(r, g, b, a).func_181675_d();
            tessellator.func_78381_a();
        }
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.texture, this.minU, this.minV, this.maxU, this.maxV });
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ImageIcon) {
            final ImageIcon img = (ImageIcon)o;
            return this.texture.equals((Object)img.texture) && this.minU == img.minU && this.minV == img.minV && this.maxU == img.maxU && this.maxV == img.maxV;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return this.texture.toString();
    }
    
    @Override
    public ImageIcon withColor(final Color4I color) {
        final ImageIcon icon = this.copy();
        icon.color = color;
        return icon;
    }
    
    @Override
    public ImageIcon withTint(final Color4I c) {
        return this.withColor(this.color.withTint(c));
    }
    
    @Override
    public ImageIcon withUV(final double u0, final double v0, final double u1, final double v1) {
        final ImageIcon icon = this.copy();
        icon.minU = u0;
        icon.minV = v0;
        icon.maxU = u1;
        icon.maxV = v1;
        return icon;
    }
    
    @Override
    public boolean hasPixelBuffer() {
        return true;
    }
    
    @Nullable
    @Override
    public IPixelBuffer createPixelBuffer() {
        try {
            return PixelBuffer.from(Minecraft.func_71410_x().func_110442_L().func_110536_a(this.texture).func_110527_b());
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    static {
        MISSING_IMAGE = new ResourceLocation("ftblib", "textures/gui/missing_image.png");
    }
}
