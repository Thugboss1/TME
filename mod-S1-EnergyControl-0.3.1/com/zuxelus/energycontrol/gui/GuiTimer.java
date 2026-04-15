// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.client.gui.GuiButton;
import com.zuxelus.energycontrol.gui.controls.CompactButton;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerTimer;
import net.minecraft.client.gui.GuiTextField;
import com.zuxelus.energycontrol.tileentities.TileEntityTimer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiContainerBase;

@SideOnly(Side.CLIENT)
public class GuiTimer extends GuiContainerBase
{
    private static final ResourceLocation TEXTURE;
    private TileEntityTimer timer;
    private GuiTextField textboxTimer;
    private boolean lastIsWorking;
    
    public GuiTimer(final ContainerTimer container) {
        super(container, "tile.timer.name", GuiTimer.TEXTURE);
        this.field_146999_f = 100;
        this.field_147000_g = 136;
        this.timer = container.te;
        this.lastIsWorking = this.timer.getIsWorking();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.lastIsWorking = this.timer.getIsWorking();
        this.func_189646_b((GuiButton)new CompactButton(0, this.field_147003_i + 14, this.field_147009_r + 50, 34, 12, "+1"));
        this.func_189646_b((GuiButton)new CompactButton(1, this.field_147003_i + 14, this.field_147009_r + 64, 34, 12, "+10"));
        this.func_189646_b((GuiButton)new CompactButton(2, this.field_147003_i + 50, this.field_147009_r + 50, 34, 12, "+100"));
        this.func_189646_b((GuiButton)new CompactButton(3, this.field_147003_i + 50, this.field_147009_r + 64, 34, 12, "+1000"));
        this.func_189646_b((GuiButton)new CompactButton(4, this.field_147003_i + 14, this.field_147009_r + 78, 70, 12, "+10000"));
        this.func_189646_b((GuiButton)new CompactButton(5, this.field_147003_i + 14, this.field_147009_r + 36, 34, 12, "Reset"));
        this.func_189646_b((GuiButton)new CompactButton(6, this.field_147003_i + 50, this.field_147009_r + 36, 34, 12, "Ticks"));
        this.func_189646_b((GuiButton)new CompactButton(7, this.field_147003_i + 14, this.field_147009_r + 92, 70, 12, this.timer.getInvertRedstone() ? "No Redstone" : "Redstone"));
        this.func_189646_b((GuiButton)new CompactButton(8, this.field_147003_i + 14, this.field_147009_r + 106, 70, 12, this.lastIsWorking ? "Stop" : "Start"));
        this.updateCaptions(this.timer.getIsTicks());
        (this.textboxTimer = new GuiTextField(11, this.field_146289_q, 20, 20, 58, 12)).func_146184_c(!this.lastIsWorking);
        this.textboxTimer.func_146195_b(!this.lastIsWorking);
        this.textboxTimer.func_146180_a(this.timer.getTimeString());
    }
    
    private void updateCaptions(final boolean isTicks) {
        this.field_146292_n.get(0).field_146126_j = (isTicks ? "+1" : "+1s");
        this.field_146292_n.get(1).field_146126_j = (isTicks ? "+10" : "+30s");
        this.field_146292_n.get(2).field_146126_j = (isTicks ? "+100" : "+1m");
        this.field_146292_n.get(3).field_146126_j = (isTicks ? "+1000" : "+30m");
        this.field_146292_n.get(4).field_146126_j = (isTicks ? "+10000" : "+1h");
        this.field_146292_n.get(6).field_146126_j = (isTicks ? "Ticks" : "Time");
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.name, (this.field_146999_f - this.field_146289_q.func_78256_a(this.name)) / 2, 6, 4210752);
        if (this.textboxTimer != null) {
            this.textboxTimer.func_146194_f();
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.textboxTimer != null) {
            this.textboxTimer.func_146178_a();
            final boolean isWorking = this.timer.getIsWorking();
            if (isWorking != this.lastIsWorking) {
                this.textboxTimer.func_146184_c(!isWorking);
                this.textboxTimer.func_146195_b(!isWorking);
                this.field_146292_n.get(8).field_146126_j = (isWorking ? "Stop" : "Start");
                this.lastIsWorking = isWorking;
            }
            if (isWorking) {
                this.textboxTimer.func_146180_a(this.timer.getTimeString());
            }
        }
    }
    
    public void func_146281_b() {
        this.updateTime(0);
        super.func_146281_b();
    }
    
    private void updateTime(final int delta) {
        if (this.textboxTimer == null) {
            return;
        }
        int time = 0;
        try {
            final String value = this.textboxTimer.func_146179_b();
            if (this.timer.getIsTicks()) {
                if (!"".equals(value)) {
                    time = Integer.parseInt(value);
                }
            }
            else {
                final String[] times = value.split(":");
                if (times.length == 2) {
                    time = (Integer.parseInt(times[0]) * 60 + Integer.parseInt(times[1])) * 20;
                }
                if (times.length == 3) {
                    time = (Integer.parseInt(times[0]) * 3600 + Integer.parseInt(times[1]) * 60 + Integer.parseInt(times[2])) * 20;
                }
            }
        }
        catch (final NumberFormatException ex) {}
        time += delta;
        if (time < 0) {
            time = 0;
        }
        if (time >= 1000000) {
            time = 1000000;
        }
        if (this.timer.getTime() != time) {
            NetworkHelper.updateSeverTileEntity(this.timer.func_174877_v(), 1, time);
            this.timer.setTime(time);
        }
        this.textboxTimer.func_146180_a(this.timer.getTimeString());
    }
    
    protected void func_146284_a(final GuiButton button) {
        final boolean isTicks = this.timer.getIsTicks();
        switch (button.field_146127_k) {
            case 0: {
                this.updateTime(isTicks ? 1 : 20);
                break;
            }
            case 1: {
                this.updateTime(isTicks ? 10 : 600);
                break;
            }
            case 2: {
                this.updateTime(isTicks ? 100 : 1200);
                break;
            }
            case 3: {
                this.updateTime(isTicks ? 1000 : 36000);
                break;
            }
            case 4: {
                this.updateTime(isTicks ? 10000 : 72000);
                break;
            }
            case 5: {
                NetworkHelper.updateSeverTileEntity(this.timer.func_174877_v(), 1, 0);
                this.timer.setTime(0);
                this.textboxTimer.func_146180_a(this.timer.getTimeString());
                break;
            }
            case 6: {
                NetworkHelper.updateSeverTileEntity(this.timer.func_174877_v(), 4, isTicks ? 0 : 1);
                this.timer.setIsTicks(!isTicks);
                this.textboxTimer.func_146180_a(this.timer.getTimeString());
                this.updateCaptions(!isTicks);
                break;
            }
            case 7: {
                final boolean invertRedstone = this.timer.getInvertRedstone();
                NetworkHelper.updateSeverTileEntity(this.timer.func_174877_v(), 2, invertRedstone ? 0 : 1);
                this.timer.setInvertRedstone(!invertRedstone);
                this.field_146292_n.get(7).field_146126_j = (invertRedstone ? "Redstone" : "No Redstone");
                break;
            }
            case 8: {
                this.updateTime(0);
                final boolean isWorking = this.timer.getIsWorking();
                NetworkHelper.updateSeverTileEntity(this.timer.func_174877_v(), 3, isWorking ? 0 : 1);
                this.timer.setIsWorking(!isWorking);
                this.field_146292_n.get(8).field_146126_j = (isWorking ? "Start" : "Stop");
                this.textboxTimer.func_146184_c(isWorking);
                this.textboxTimer.func_146195_b(isWorking);
                break;
            }
        }
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) {
        if (keyCode == 1) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        else if (typedChar == '\r') {
            this.updateTime(0);
        }
        else if (this.textboxTimer != null && this.textboxTimer.func_146206_l() && (Character.isDigit(typedChar) || typedChar == '\0' || typedChar == '\b')) {
            this.textboxTimer.func_146201_a(typedChar, keyCode);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_timer.png");
    }
}
