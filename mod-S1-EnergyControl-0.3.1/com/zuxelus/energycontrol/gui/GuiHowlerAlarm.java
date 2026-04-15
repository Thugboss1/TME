// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import net.minecraft.client.resources.I18n;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import java.util.Collection;
import java.util.ArrayList;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.gui.controls.GuiHowlerAlarmListBox;
import com.zuxelus.energycontrol.gui.controls.GuiHowlerAlarmSlider;
import com.zuxelus.energycontrol.tileentities.TileEntityHowlerAlarm;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiBase;

@SideOnly(Side.CLIENT)
public class GuiHowlerAlarm extends GuiBase
{
    private TileEntityHowlerAlarm alarm;
    private GuiHowlerAlarmSlider slider;
    private GuiHowlerAlarmListBox listBox;
    
    public GuiHowlerAlarm(final TileEntityHowlerAlarm alarm) {
        super("tile.howler_alarm.name", 131, 136, "energycontrol:textures/gui/gui_howler_alarm.png");
        this.alarm = alarm;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slider = new GuiHowlerAlarmSlider(3, this.guiLeft + 12, this.guiTop + 33, this.alarm);
        final List<String> items = new ArrayList<String>(EnergyControl.instance.availableAlarms);
        items.retainAll(EnergyControl.instance.serverAllowedAlarms);
        this.listBox = new GuiHowlerAlarmListBox(4, this.guiLeft + 13, this.guiTop + 63, 105, 65, items, this.alarm);
        this.func_189646_b((GuiButton)this.slider);
        this.func_189646_b((GuiButton)this.listBox);
    }
    
    @Override
    protected void drawGuiContainerForegroundLayer(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.name, (this.xSize - this.field_146289_q.func_78256_a(this.name)) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("msg.ec.HowlerAlarmSound", new Object[0]), 12, 53, 4210752);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int which) {
        super.func_146286_b(mouseX, mouseY, which);
        if ((which == 0 || which == 1) && (this.slider.dragging || this.listBox.dragging)) {
            this.slider.func_146118_a(mouseX, mouseY);
            this.listBox.func_146118_a(mouseX, mouseY);
        }
    }
}
