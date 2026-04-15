// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import net.minecraft.client.gui.GuiScreen;
import com.zuxelus.energycontrol.network.NetworkHelper;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import net.minecraft.client.gui.GuiTextField;
import com.zuxelus.energycontrol.gui.controls.GuiInfoPanelCheckBox;
import com.zuxelus.energycontrol.api.PanelSetting;
import com.zuxelus.energycontrol.api.IItemCard;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import net.minecraft.client.gui.GuiButton;
import com.zuxelus.zlib.gui.controls.GuiButtonGeneral;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.zlib.containers.ContainerBase;
import com.zuxelus.energycontrol.containers.ContainerAdvancedInfoPanel;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiAdvancedInfoPanel extends GuiPanelBase
{
    private static final ResourceLocation TEXTURE;
    
    public GuiAdvancedInfoPanel(final ContainerAdvancedInfoPanel container) {
        super(container, "tile.info_panel_advanced.name", GuiAdvancedInfoPanel.TEXTURE);
        this.field_147000_g = 223;
        this.panel = (TileEntityInfoPanel)container.te;
    }
    
    @Override
    protected void initButtons() {
        this.func_189646_b((GuiButton)new GuiButtonGeneral(1, this.field_147003_i + 83, this.field_147009_r + 42, 16, 16, GuiAdvancedInfoPanel.TEXTURE, 176, this.panel.getShowLabels() ? 15 : 31).setGradient());
        this.func_189646_b((GuiButton)new GuiButtonGeneral(2, this.field_147003_i + 83 + 17, this.field_147009_r + 42, 16, 16, GuiAdvancedInfoPanel.TEXTURE, 192, 15).setGradient());
        this.func_189646_b((GuiButton)new GuiButtonGeneral(3, this.field_147003_i + 83 + 34, this.field_147009_r + 42, 16, 16, GuiAdvancedInfoPanel.TEXTURE, 192, 28).setGradient().setScale(2));
        this.func_189646_b((GuiButton)new GuiButtonGeneral(4, this.field_147003_i + 83 + 51, this.field_147009_r + 42, 16, 16, GuiAdvancedInfoPanel.TEXTURE, 176, this.getIconPowerTopOffset(((TileEntityAdvancedInfoPanel)this.panel).getPowerMode())).setGradient());
        this.func_189646_b((GuiButton)new GuiButtonGeneral(6, this.field_147003_i + 83 + 68, this.field_147009_r + 42 + 17, 16, 16, Integer.toString(this.panel.getTickRate())).setGradient());
    }
    
    @Override
    protected void initControls() {
        final ItemStack stack = (ItemStack)this.panel.getCards().get((int)this.activeTab);
        if (ItemStack.func_77989_b(stack, this.oldStack)) {
            return;
        }
        if (!this.oldStack.func_190926_b() && stack.func_190926_b()) {
            this.updateTitle();
        }
        this.oldStack = stack.func_77946_l();
        this.field_146292_n.clear();
        this.initButtons();
        if (ItemCardMain.isCard(stack)) {
            final int slot = this.panel.getCardSlot(stack);
            if (stack.func_77952_i() == 18) {
                this.func_189646_b((GuiButton)new GuiButtonGeneral(5, this.field_147003_i + 83 + 68, this.field_147009_r + 42, 16, 16, "txt").setGradient());
            }
            final List<PanelSetting> settingsList = ((IItemCard)stack.func_77973_b()).getSettingsList(stack);
            final int hy = this.field_146289_q.field_78288_b + 1;
            int y = 1;
            final int x = this.field_147003_i + 24;
            if (settingsList != null) {
                for (final PanelSetting panelSetting : settingsList) {
                    this.func_189646_b((GuiButton)new GuiInfoPanelCheckBox(0, x + 4, this.field_147009_r + 51 + hy * y, panelSetting, this.panel, slot, this.field_146289_q));
                    ++y;
                }
            }
            if (!this.modified) {
                (this.textboxTitle = new GuiTextField(0, this.field_146289_q, 7, 16, 162, 18)).func_146195_b(true);
                this.textboxTitle.func_146180_a(new ItemCardReader(stack).getTitle());
            }
        }
        else {
            this.modified = false;
            this.textboxTitle = null;
        }
    }
    
    private int getIconPowerTopOffset(final byte mode) {
        switch (mode) {
            case 0: {
                return 47;
            }
            case 1: {
                return 63;
            }
            case 2: {
                return 79;
            }
            case 3: {
                return 95;
            }
            default: {
                return 47;
            }
        }
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        this.func_73729_b(this.field_147003_i + 24, this.field_147009_r + 62 + this.activeTab * 14, 182, 0, 1, 15);
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        if (this.textboxTitle != null) {
            this.textboxTitle.func_146194_f();
        }
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (mouseX >= this.field_147003_i + 7 && mouseX <= this.field_147003_i + 24 && mouseY >= this.field_147009_r + 62 && mouseY <= this.field_147009_r + 104) {
            byte newTab = (byte)((mouseY - this.field_147009_r - 62) / 14);
            if (newTab > 2) {
                newTab = 2;
            }
            if (newTab != this.activeTab && this.modified) {
                this.updateTitle();
                this.modified = false;
            }
            if (this.activeTab != newTab) {
                this.activeTab = newTab;
                this.initControls();
            }
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton button) {
        switch (button.field_146127_k) {
            case 4: {
                final byte mode = ((TileEntityAdvancedInfoPanel)this.panel).getNextPowerMode();
                ((GuiButtonGeneral)button).setTextureTop(this.getIconPowerTopOffset(mode));
                NetworkHelper.updateSeverTileEntity(this.panel.func_174877_v(), 11, mode);
                ((TileEntityAdvancedInfoPanel)this.panel).powerMode = mode;
                return;
            }
            case 2: {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiPanelSlope(this, (TileEntityAdvancedInfoPanel)this.panel));
                return;
            }
            default: {
                super.func_146284_a(button);
            }
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_advanced_info_panel.png");
    }
}
