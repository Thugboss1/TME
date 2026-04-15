// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui.controls;

import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.zuxelus.energycontrol.tileentities.TileEntityThermalMonitor;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiThermoInvertRedstone extends GuiButton
{
    private static final ResourceLocation TEXTURE;
    TileEntityThermalMonitor thermo;
    private boolean checked;
    
    public GuiThermoInvertRedstone(final int id, final int x, final int y, final TileEntityThermalMonitor thermo) {
        super(id, x, y, 0, 0, "");
        this.field_146121_g = 15;
        this.field_146120_f = 51;
        this.thermo = thermo;
        this.checked = thermo.getInvertRedstone();
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        mc.func_110434_K().func_110577_a(GuiThermoInvertRedstone.TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int delta = this.checked ? 15 : 0;
        this.func_73729_b(this.field_146128_h, this.field_146129_i + 1, 199, delta, 51, 15);
    }
    
    public int func_146114_a(final boolean flag) {
        return 0;
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (!super.func_146116_c(mc, mouseX, mouseY)) {
            return false;
        }
        this.checked = !this.checked;
        if (this.thermo.func_145831_w().field_72995_K && this.thermo.getInvertRedstone() != this.checked) {
            NetworkHelper.updateSeverTileEntity(this.thermo.func_174877_v(), 2, this.checked ? 1 : 0);
            this.thermo.setInvertRedstone(this.checked);
        }
        return true;
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_thermal_monitor.png");
    }
}
