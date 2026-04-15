// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import net.minecraft.client.gui.GuiButton;
import com.zuxelus.energycontrol.gui.controls.GuiHowlerAlarmSlider;
import com.zuxelus.energycontrol.tileentities.TileEntityHowlerAlarm;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiBase;

@SideOnly(Side.CLIENT)
public class GuiIndustrialAlarm extends GuiBase
{
    private TileEntityHowlerAlarm alarm;
    private GuiHowlerAlarmSlider slider;
    
    public GuiIndustrialAlarm(final TileEntityHowlerAlarm alarm) {
        super("tile.industrial_alarm.name", 131, 64, "energycontrol:textures/gui/gui_industrial_alarm.png");
        this.alarm = alarm;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.func_189646_b((GuiButton)(this.slider = new GuiHowlerAlarmSlider(3, this.guiLeft + 12, this.guiTop + 33, this.alarm)));
    }
    
    @Override
    protected void drawGuiContainerForegroundLayer(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.name, (this.xSize - this.field_146289_q.func_78256_a(this.name)) / 2, 6, 4210752);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int which) {
        super.func_146286_b(mouseX, mouseY, which);
        if ((which == 0 || which == 1) && this.slider.dragging) {
            this.slider.func_146118_a(mouseX, mouseY);
        }
    }
}
