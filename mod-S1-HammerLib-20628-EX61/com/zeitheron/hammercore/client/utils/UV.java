// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class UV
{
    public ResourceLocation path;
    public double posX;
    public double posY;
    public double width;
    public double height;
    
    public UV(final ResourceLocation resource, final double x, final double y, final double w, final double h) {
        this.posX = x;
        this.posY = y;
        this.width = w;
        this.height = h;
        this.path = resource;
    }
    
    public void render(final double x, final double y, final double width, final double height) {
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, 0.0);
        GL11.glScaled(1.0 / this.width * width, 1.0 / this.height * height, 1.0);
        this.render(0.0, 0.0);
        GL11.glPopMatrix();
    }
    
    public void render(final double x, final double y) {
        final boolean b = GL11.glIsEnabled(3042);
        if (!b) {
            GL11.glEnable(3042);
        }
        this.bindTexture();
        RenderUtil.drawTexturedModalRect(x, y, this.posX, this.posY, this.width, this.height);
        if (!b) {
            GL11.glDisable(3042);
        }
    }
    
    public void bindTexture() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.path);
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "@[path=" + this.path + ",x=" + this.posX + ",y=" + this.posY + ",width=" + this.width + ",height=" + this.height + "]";
    }
}
