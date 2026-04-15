// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class Sprite
{
    private final ResourceLocation textureLocation;
    private final int textureX;
    private final int textureY;
    private final int textureWidth;
    private final int textureHeight;
    
    public Sprite(final ResourceLocation textureLocation, final int textureX, final int textureY, final int textureWidth, final int textureHeight) {
        this.textureLocation = textureLocation;
        this.textureX = textureX;
        this.textureY = textureY;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
    }
    
    public ResourceLocation getTextureLocation() {
        return this.textureLocation;
    }
    
    public int getTextureX() {
        return this.textureX;
    }
    
    public int getTextureY() {
        return this.textureY;
    }
    
    public int getTextureWidth() {
        return this.textureWidth;
    }
    
    public int getTextureHeight() {
        return this.textureHeight;
    }
    
    public void draw(final int x, final int y) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.textureLocation);
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)(y + this.getTextureHeight()), 1.0).func_187315_a((double)(this.getTextureX() * f), (double)((this.getTextureY() + this.getTextureHeight()) * f2)).func_181675_d();
        buffer.func_181662_b((double)(x + this.getTextureWidth()), (double)(y + this.getTextureHeight()), 1.0).func_187315_a((double)((this.getTextureX() + this.getTextureWidth()) * f), (double)((this.getTextureY() + this.getTextureHeight()) * f2)).func_181675_d();
        buffer.func_181662_b((double)(x + this.getTextureWidth()), (double)y, 1.0).func_187315_a((double)((this.getTextureX() + this.getTextureWidth()) * f), (double)(this.getTextureY() * f2)).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 1.0).func_187315_a((double)(this.getTextureX() * f), (double)(this.getTextureY() * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
}
