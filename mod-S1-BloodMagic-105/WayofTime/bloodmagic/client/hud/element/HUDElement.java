// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud.element;

import javax.vecmath.Vector2f;
import WayofTime.bloodmagic.client.hud.ElementRegistry;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class HUDElement
{
    private int width;
    private int height;
    
    public HUDElement(final int width, final int height) {
        this.width = width;
        this.height = height;
    }
    
    public boolean shouldRender(final Minecraft minecraft) {
        return true;
    }
    
    public abstract void draw(final ScaledResolution p0, final float p1, final int p2, final int p3);
    
    public final int getWidth() {
        return this.width;
    }
    
    public final int getHeight() {
        return this.height;
    }
    
    protected void drawTexturedModalRect(final double x, final double y, final double textureX, final double textureY, final double width, final double height) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x + 0.0, y + height, 0.0).func_187315_a((double)((float)(textureX + 0.0) * f), (double)((float)(textureY + height) * f2)).func_181675_d();
        buffer.func_181662_b(x + width, y + height, 0.0).func_187315_a((double)((float)(textureX + width) * f), (double)((float)(textureY + height) * f2)).func_181675_d();
        buffer.func_181662_b(x + width, y + 0.0, 0.0).func_187315_a((double)((float)(textureX + width) * f), (double)((float)(textureY + 0.0) * f2)).func_181675_d();
        buffer.func_181662_b(x + 0.0, y + 0.0, 0.0).func_187315_a((double)((float)(textureX + 0.0) * f), (double)((float)(textureY + 0.0) * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    @Override
    public String toString() {
        final Vector2f point = ElementRegistry.getPosition(ElementRegistry.getKey(this));
        return ElementRegistry.getKey(this) + "@" + point.x + "," + point.y;
    }
}
