// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui.controls;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class CompactButton extends GuiButton
{
    private static final ResourceLocation TEXTURE;
    
    public CompactButton(final int buttonId, final int x, final int y, final int widthIn, final int heightIn, final String buttonText) {
        super(buttonId, x, y, widthIn, heightIn, buttonText);
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        final FontRenderer fontRenderer = mc.field_71466_p;
        mc.func_110434_K().func_110577_a(CompactButton.TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146123_n = (mouseX > this.field_146128_h && mouseY > this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
        final int i = this.func_146114_a(this.field_146123_n);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 64 + i * 12, this.field_146120_f / 2 + this.field_146120_f % 2, this.field_146121_g);
        this.func_73729_b(this.field_146128_h + this.field_146120_f / 2 + this.field_146120_f % 2, this.field_146129_i, 200 - this.field_146120_f / 2, 64 + i * 12, this.field_146120_f / 2, this.field_146121_g);
        this.func_146119_b(mc, mouseX, mouseY);
        fontRenderer.func_78276_b(this.field_146126_j, this.field_146128_h + (this.field_146120_f - fontRenderer.func_78256_a(this.field_146126_j)) / 2, this.field_146129_i + 2, 4210752);
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_thermal_monitor.png");
    }
}
