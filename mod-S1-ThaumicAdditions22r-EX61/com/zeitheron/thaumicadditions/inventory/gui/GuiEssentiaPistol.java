// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import net.minecraft.client.gui.GuiButton;
import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.util.math.MathHelper;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.inventory.Container;
import com.zeitheron.thaumicadditions.inventory.container.ContainerEssentiaPistol;
import com.zeitheron.hammercore.client.gui.GuiWTFMojang;

public class GuiEssentiaPistol extends GuiWTFMojang<ContainerEssentiaPistol>
{
    public GuiEssentiaPistol(final ContainerEssentiaPistol inventorySlotsIn) {
        super((Container)inventorySlotsIn);
        this.field_146999_f = 176;
        this.field_147000_g = 192;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
    }
    
    protected void func_146976_a(float partialTicks, final int mouseX, final int mouseY) {
        partialTicks = this.field_146297_k.func_184121_ak();
        UtilsFX.bindTexture("thaumadditions", "textures/gui/essentia_pistol.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        float fill = ((ContainerEssentiaPistol)this.getContainer()).getAmount() / 32.0f;
        final float hov = (mouseX >= this.field_147003_i + 45 && mouseX < this.field_147003_i + 57 && mouseY >= this.field_147009_r + 30 && mouseY < this.field_147009_r + 80) ? (1.0f - (mouseY - this.field_147009_r - 30) / 50.0f) : -1.0f;
        this.func_73729_b(this.field_147003_i + 45, this.field_147009_r + 24, 191, 0, 12, 62);
        ColorHelper.gl(0xFF000000 | MathHelper.func_181758_c(fill / 3.0f, 1.0f, 1.0f));
        RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 47), (double)(this.field_147009_r + 30 + 50 - fill * 50.0f), 176.0, 0.0, 8.0, (double)(fill * 50.0f));
        RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 47), (double)(this.field_147009_r + 30 + 50 - fill * 50.0f), 248.0, (double)((Minecraft.func_71410_x().field_71439_g.field_70173_aa + partialTicks) % 256.0f), 8.0, (double)(fill * 50.0f));
        if (hov > 0.0f) {
            fill = hov;
            ColorHelper.gl(0x1E000000 | MathHelper.func_181758_c(fill / 3.0f, 1.0f, 1.0f));
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 47), (double)(this.field_147009_r + 30 + 50 - fill * 50.0f), 176.0, 0.0, 8.0, (double)(fill * 50.0f));
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 47), (double)(this.field_147009_r + 30 + 50 - fill * 50.0f), 248.0, (double)((Minecraft.func_71410_x().field_71439_g.field_70173_aa + partialTicks) % 256.0f), 8.0, (double)(fill * 50.0f));
        }
        ColorHelper.gl(-1);
        if (hov >= 0.0f) {
            final int amt = Math.round(32.0f * hov);
            this.func_146279_a(I18n.func_135052_a("tooltip.thaumadditions:essentia_pistol.shoot", new Object[] { amt }), mouseX, mouseY);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final float hov = (mouseX >= this.field_147003_i + 45 && mouseX < this.field_147003_i + 57 && mouseY >= this.field_147009_r + 30 && mouseY < this.field_147009_r + 80) ? (1.0f - (mouseY - this.field_147009_r - 30) / 50.0f) : -1.0f;
        if (hov >= 0.0f) {
            final int amt = Math.round(32.0f * hov);
            this.field_146297_k.field_71442_b.func_78756_a(((ContainerEssentiaPistol)this.getContainer()).field_75152_c, amt);
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundsTC.tool, 1.0f));
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        super.func_146284_a(button);
    }
}
