// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Drawable
{
    public final int u;
    public final int v;
    public final int uWidth;
    public final int vHeight;
    public final ResourceLocation textureLocation;
    private final int textureWidth;
    private final int textureHeight;
    
    public Drawable(final ResourceLocation textureLocation, final int u, final int v, final int uWidth, final int vHeight) {
        this(textureLocation, u, v, uWidth, vHeight, 256, 256);
    }
    
    public Drawable(final ResourceLocation textureLocation, final int u, final int v, final int uWidth, final int vHeight, final int textureWidth, final int textureHeight) {
        this.u = u;
        this.v = v;
        this.uWidth = uWidth;
        this.vHeight = vHeight;
        this.textureLocation = textureLocation;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
    }
    
    public void draw(final int xOffset, final int yOffset) {
        this.draw(xOffset, yOffset, this.uWidth, this.vHeight);
    }
    
    public void draw(final int xOffset, final int yOffset, final int width, final int height) {
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(this.textureLocation);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Gui.func_152125_a(xOffset, yOffset, (float)this.u, (float)this.v, this.uWidth, this.vHeight, width, height, (float)this.textureWidth, (float)this.textureHeight);
    }
}
