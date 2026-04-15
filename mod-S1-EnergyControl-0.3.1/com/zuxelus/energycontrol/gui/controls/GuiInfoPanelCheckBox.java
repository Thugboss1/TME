// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui.controls;

import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import com.zuxelus.energycontrol.api.PanelSetting;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiInfoPanelCheckBox extends GuiButton
{
    private static final ResourceLocation TEXTURE;
    private TileEntityInfoPanel panel;
    private boolean checked;
    private PanelSetting setting;
    private int slot;
    
    public GuiInfoPanelCheckBox(final int id, final int x, final int y, final PanelSetting setting, final TileEntityInfoPanel panel, final int slot, final FontRenderer renderer) {
        super(id, x, y, renderer.func_78256_a(setting.title) + 8, renderer.field_78288_b + 1, setting.title);
        this.setting = setting;
        this.slot = slot;
        this.panel = panel;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        this.checked = ((this.panel.getDisplaySettingsForCardInSlot(this.slot) & this.setting.displayBit) > 0);
        mc.func_110434_K().func_110577_a(GuiInfoPanelCheckBox.TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int delta = this.checked ? 6 : 0;
        this.func_73729_b(this.field_146128_h, this.field_146129_i + 1, 176, delta, 6, 6);
        mc.field_71466_p.func_78276_b(this.field_146126_j, this.field_146128_h + 8, this.field_146129_i, 4210752);
    }
    
    public boolean func_146116_c(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (super.func_146116_c(minecraft, mouseX, mouseY)) {
            this.checked = !this.checked;
            int value;
            if (this.checked) {
                value = (this.panel.getDisplaySettingsForCardInSlot(this.slot) | this.setting.displayBit);
            }
            else {
                value = (this.panel.getDisplaySettingsForCardInSlot(this.slot) & ~this.setting.displayBit);
            }
            this.UpdateServerSettings(value);
            this.panel.setDisplaySettings(this.slot, value);
            return true;
        }
        return false;
    }
    
    private void UpdateServerSettings(final int value) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", 1);
        tag.func_74768_a("slot", this.slot);
        tag.func_74768_a("value", value);
        NetworkHelper.updateSeverTileEntity(this.panel.func_174877_v(), tag);
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_info_panel.png");
    }
}
