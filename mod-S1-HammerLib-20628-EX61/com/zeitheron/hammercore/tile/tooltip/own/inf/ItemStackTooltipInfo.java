// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own.inf;

import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.tile.tooltip.own.IRenderableInfo;

public class ItemStackTooltipInfo implements IRenderableInfo
{
    public ItemStack stack;
    public int width;
    public int height;
    
    public ItemStackTooltipInfo(final ItemStack stack, final int width, final int height) {
        this.stack = stack;
        this.width = width;
        this.height = height;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public void render(final float x, final float y, final float partialTime) {
        RenderHelper.func_74520_c();
        GL11.glPushMatrix();
        GL11.glTranslatef(x, y, 0.0f);
        GL11.glScaled(this.width / 16.0, this.height / 16.0, 1.0);
        Minecraft.func_71410_x().func_175599_af().func_180450_b(this.stack, 0, 0);
        GL11.glPopMatrix();
    }
}
