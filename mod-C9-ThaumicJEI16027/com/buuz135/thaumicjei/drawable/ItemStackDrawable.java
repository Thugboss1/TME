// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.drawable;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IDrawableStatic;

public class ItemStackDrawable implements IDrawableStatic
{
    private final ItemStack stack;
    
    public ItemStackDrawable(final ItemStack stack) {
        this.stack = stack;
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset, final int maskTop, final int maskBottom, final int maskLeft, final int maskRight) {
        RenderHelper.func_74520_c();
        GlStateManager.func_179126_j();
        minecraft.func_175599_af().func_184391_a((EntityLivingBase)null, this.stack, xOffset, yOffset);
        GlStateManager.func_179097_i();
        RenderHelper.func_74518_a();
    }
    
    public int getWidth() {
        return 16;
    }
    
    public int getHeight() {
        return 16;
    }
    
    public void draw(final Minecraft minecraft) {
        this.draw(minecraft, 0, 0);
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        this.draw(minecraft, xOffset, yOffset, 0, 0, 0, 0);
    }
}
