// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.button;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiButton;

public class ItemStackButton extends GuiButton
{
    private ItemStack stack;
    
    public ItemStackButton(final int buttonId, final int x, final int y, final String buttonText, final ItemStack stack) {
        super(buttonId, x, y, buttonText);
        this.stack = stack;
    }
    
    public ItemStackButton(final int buttonId, final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final ItemStack stack) {
        super(buttonId, x, y, widthIn, heightIn, buttonText);
        this.stack = stack;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseX <= this.field_146128_h + this.field_146120_f && mouseY >= this.field_146129_i && mouseY <= this.field_146129_i + this.field_146121_g);
            RenderHelper.func_74520_c();
            GlStateManager.func_179152_a(this.field_146120_f / 16.0f, this.field_146120_f / 16.0f, this.field_146120_f / 16.0f);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            mc.func_175599_af().func_175042_a(this.stack, (int)(this.field_146128_h / (this.field_146120_f / 16.0f)), (int)(this.field_146129_i / (this.field_146120_f / 16.0f)));
            GlStateManager.func_179152_a(1.0f / (this.field_146120_f / 16.0f), 1.0f / (this.field_146120_f / 16.0f), 1.0f / (this.field_146120_f / 16.0f));
        }
    }
}
