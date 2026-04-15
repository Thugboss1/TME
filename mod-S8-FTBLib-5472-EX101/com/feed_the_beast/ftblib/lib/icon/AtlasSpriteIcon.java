// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.client.PixelBuffer;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.client.IPixelBuffer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;

public class AtlasSpriteIcon extends Icon
{
    public final String name;
    public Color4I color;
    
    AtlasSpriteIcon(final String n) {
        this.name = n;
        this.color = Color4I.WHITE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(TextureMap.field_110575_b);
        textureManager.func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        final TextureAtlasSprite sprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(this.name);
        final int r = this.color.redi();
        final int g = this.color.greeni();
        final int b = this.color.bluei();
        final int a = this.color.alphai();
        buffer.func_181662_b((double)x, (double)(y + h), 0.0).func_187315_a((double)sprite.func_94209_e(), (double)sprite.func_94210_h()).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a((double)sprite.func_94212_f(), (double)sprite.func_94210_h()).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)y, 0.0).func_187315_a((double)sprite.func_94212_f(), (double)sprite.func_94206_g()).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 0.0).func_187315_a((double)sprite.func_94209_e(), (double)sprite.func_94206_g()).func_181669_b(r, g, b, a).func_181675_d();
        tessellator.func_78381_a();
        textureManager.func_110581_b(TextureMap.field_110575_b).func_174935_a();
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @Override
    public boolean hasPixelBuffer() {
        return true;
    }
    
    @Nullable
    @Override
    public IPixelBuffer createPixelBuffer() {
        try {
            final ResourceLocation rl = new ResourceLocation(this.name);
            return PixelBuffer.from(Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation(rl.func_110624_b(), "textures/" + rl.func_110623_a() + ".png")).func_110527_b());
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    @Override
    public AtlasSpriteIcon copy() {
        return new AtlasSpriteIcon(this.name);
    }
    
    @Override
    public AtlasSpriteIcon withColor(final Color4I color) {
        final AtlasSpriteIcon icon = this.copy();
        icon.color = color;
        return icon;
    }
    
    @Override
    public AtlasSpriteIcon withTint(final Color4I c) {
        return this.withColor(this.color.withTint(c));
    }
}
