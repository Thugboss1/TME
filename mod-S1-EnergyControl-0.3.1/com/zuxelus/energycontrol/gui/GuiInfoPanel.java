// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import java.util.Iterator;
import java.util.List;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import net.minecraft.client.gui.GuiTextField;
import com.zuxelus.energycontrol.gui.controls.GuiInfoPanelCheckBox;
import com.zuxelus.energycontrol.api.PanelSetting;
import com.zuxelus.energycontrol.api.IItemCard;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiButton;
import com.zuxelus.zlib.gui.controls.GuiButtonGeneral;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.zlib.containers.ContainerBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiInfoPanel extends GuiPanelBase
{
    private static final ResourceLocation TEXTURE;
    private boolean isColored;
    
    public GuiInfoPanel(final ContainerBase container) {
        super(container, "tile.info_panel.name", GuiInfoPanel.TEXTURE);
        this.field_147000_g = 201;
        this.panel = (TileEntityInfoPanel)container.te;
    }
    
    @Override
    protected void initButtons() {
        this.func_189646_b((GuiButton)new GuiButtonGeneral(1, this.field_147003_i + this.field_146999_f - 24, this.field_147009_r + 42, 16, 16, GuiInfoPanel.TEXTURE, 176, this.panel.getShowLabels() ? 15 : 31).setGradient());
        this.isColored = this.panel.isColoredEval();
        if (this.isColored) {
            this.func_189646_b((GuiButton)new GuiButtonGeneral(3, this.field_147003_i + this.field_146999_f - 24, this.field_147009_r + 42 + 17, 16, 16, GuiInfoPanel.TEXTURE, 192, 0).setGradient().setScale(2));
        }
        this.func_189646_b((GuiButton)new GuiButtonGeneral(6, this.field_147003_i + this.field_146999_f - 24, this.field_147009_r + 42 + 51, 16, 16, Integer.toString(this.panel.getTickRate())).setGradient());
    }
    
    @Override
    protected void initControls() {
        final ItemStack stack = (ItemStack)this.panel.getCards().get((int)this.activeTab);
        if (ItemStack.func_77989_b(stack, this.oldStack) && this.panel.isColoredEval() == this.isColored) {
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
                this.func_189646_b((GuiButton)new GuiButtonGeneral(5, this.field_147003_i + this.field_146999_f - 24, this.field_147009_r + 42 + 34, 16, 16, "txt").setGradient());
            }
            final List<PanelSetting> settingsList = ((IItemCard)stack.func_77973_b()).getSettingsList(stack);
            final int hy = this.field_146289_q.field_78288_b + 1;
            int y = 1;
            final int x = this.field_147003_i + 24;
            if (settingsList != null) {
                for (final PanelSetting panelSetting : settingsList) {
                    this.func_189646_b((GuiButton)new GuiInfoPanelCheckBox(0, x + 4, this.field_147009_r + 28 + hy * y, panelSetting, this.panel, slot, this.field_146289_q));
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
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        if (this.textboxTitle != null) {
            this.textboxTitle.func_146194_f();
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_info_panel.png");
    }
}
