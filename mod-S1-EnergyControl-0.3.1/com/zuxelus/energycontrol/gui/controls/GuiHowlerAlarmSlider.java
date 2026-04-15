// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui.controls;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.EnergyControlConfig;
import com.zuxelus.energycontrol.tileentities.TileEntityHowlerAlarm;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiHowlerAlarmSlider extends GuiButton
{
    private static final ResourceLocation TEXTURE;
    public float sliderValue;
    public boolean dragging;
    private int minValue;
    private int maxValue;
    private int step;
    private TileEntityHowlerAlarm alarm;
    
    public GuiHowlerAlarmSlider(final int id, final int x, final int y, final TileEntityHowlerAlarm alarm) {
        super(id, x, y, 107, 16, "");
        this.maxValue = 256;
        this.step = 8;
        this.alarm = alarm;
        this.dragging = false;
        if (alarm.func_145831_w().field_72995_K) {
            this.maxValue = EnergyControlConfig.maxAlarmRange;
        }
        int currentRange = alarm.getRange();
        if (alarm.func_145831_w().field_72995_K && currentRange > this.maxValue) {
            currentRange = this.maxValue;
        }
        this.sliderValue = (currentRange - (float)this.minValue) / (this.maxValue - this.minValue);
        this.field_146126_j = I18n.func_135052_a("msg.ec.HowlerAlarmSoundRange", new Object[] { this.getNormalizedValue() });
    }
    
    private int getNormalizedValue() {
        return (this.minValue + (int)Math.floor((this.maxValue - this.minValue) * this.sliderValue)) / this.step * this.step;
    }
    
    private void setSliderPos(final int targetX) {
        this.sliderValue = (targetX - (this.field_146128_h + 4)) / (float)(this.field_146120_f - 8);
        if (this.sliderValue < 0.0f) {
            this.sliderValue = 0.0f;
        }
        if (this.sliderValue > 1.0f) {
            this.sliderValue = 1.0f;
        }
        final int newValue = this.getNormalizedValue();
        if (this.alarm.func_145831_w().field_72995_K && this.alarm.getRange() != newValue) {
            NetworkHelper.updateSeverTileEntity(this.alarm.func_174877_v(), 2, newValue);
            this.alarm.setRange(newValue);
        }
        this.field_146126_j = I18n.func_135052_a("msg.ec.HowlerAlarmSoundRange", new Object[] { newValue });
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        mc.func_110434_K().func_110577_a(GuiHowlerAlarmSlider.TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.dragging) {
            this.setSliderPos(mouseX);
        }
        this.func_73729_b(this.field_146128_h + (int)(this.sliderValue * (this.field_146120_f - 8)), this.field_146129_i, 131, 0, 8, 16);
        mc.field_71466_p.func_78276_b(this.field_146126_j, this.field_146128_h, this.field_146129_i - 12, 4210752);
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (!super.func_146116_c(mc, mouseX, mouseY)) {
            return false;
        }
        this.setSliderPos(mouseX);
        return this.dragging = true;
    }
    
    public void func_146118_a(final int mouseX, final int mouseY) {
        super.func_146118_a(mouseX, mouseY);
        this.dragging = false;
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_howler_alarm.png");
    }
}
