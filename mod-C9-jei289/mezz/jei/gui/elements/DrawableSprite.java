// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import mezz.jei.gui.textures.TextureInfo;
import mezz.jei.api.gui.IDrawableStatic;

public class DrawableSprite implements IDrawableStatic
{
    private final TextureInfo info;
    
    public DrawableSprite(final TextureInfo info) {
        this.info = info;
    }
    
    @Override
    public int getWidth() {
        return this.info.getWidth();
    }
    
    @Override
    public int getHeight() {
        return this.info.getHeight();
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        this.draw(minecraft, xOffset, yOffset, 0, 0, 0, 0);
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset, int maskTop, int maskBottom, int maskLeft, int maskRight) {
        final ResourceLocation location = this.info.getLocation();
        final TextureAtlasSprite sprite = this.info.getSprite();
        final int textureWidth = this.info.getWidth();
        final int textureHeight = this.info.getHeight();
        final TextureManager textureManager = minecraft.func_110434_K();
        textureManager.func_110577_a(location);
        maskTop += this.info.getTrimTop();
        maskBottom += this.info.getTrimBottom();
        maskLeft += this.info.getTrimLeft();
        maskRight += this.info.getTrimRight();
        final int x = xOffset + maskLeft;
        final int y = yOffset + maskTop;
        final int width = textureWidth - maskRight - maskLeft;
        final int height = textureHeight - maskBottom - maskTop;
        final float uSize = sprite.func_94212_f() - sprite.func_94209_e();
        final float vSize = sprite.func_94210_h() - sprite.func_94206_g();
        final float minU = sprite.func_94209_e() + uSize * (maskLeft / (float)textureWidth);
        final float minV = sprite.func_94206_g() + vSize * (maskTop / (float)textureHeight);
        final float maxU = sprite.func_94212_f() - uSize * (maskRight / (float)textureWidth);
        final float maxV = sprite.func_94210_h() - vSize * (maskBottom / (float)textureHeight);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferBuilder = tessellator.func_178180_c();
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferBuilder.func_181662_b((double)x, (double)(y + height), 0.0).func_187315_a((double)minU, (double)maxV).func_181675_d();
        bufferBuilder.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a((double)maxU, (double)maxV).func_181675_d();
        bufferBuilder.func_181662_b((double)(x + width), (double)y, 0.0).func_187315_a((double)maxU, (double)minV).func_181675_d();
        bufferBuilder.func_181662_b((double)x, (double)y, 0.0).func_187315_a((double)minU, (double)minV).func_181675_d();
        tessellator.func_78381_a();
    }
}
