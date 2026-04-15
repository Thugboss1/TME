// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBackground;
import javax.annotation.Nullable;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import com.brandon3055.draconicevolution.inventory.ContainerDummy;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.base.Predicate;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.draconicevolution.blocks.tileentity.flowgate.TileFlowGate;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiFlowGate extends ModularGuiContainer implements IMGuiListener
{
    public TileFlowGate tile;
    private MGuiTextField minField;
    private MGuiTextField maxField;
    private int ltMin;
    private int ltMax;
    private Predicate<String> fieldValidator;
    
    public GuiFlowGate(final TileFlowGate tile, final EntityPlayer player) {
        super((Container)new ContainerDummy(tile, player, -1, -1));
        this.ltMin = -1;
        this.ltMax = -1;
        this.fieldValidator = (Predicate<String>)new Predicate<String>() {
            public boolean apply(@Nullable final String input) {
                try {
                    if (input.equals("")) {
                        return true;
                    }
                    Long.parseLong(input);
                }
                catch (final Exception e) {
                    return false;
                }
                return true;
            }
        };
        this.tile = tile;
        this.field_146999_f = 197;
        this.field_147000_g = 88;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.manager.add((MGuiElementBase)MGuiBackground.newGenericBackground((IModularGui)this, this.guiLeft(), this.guiTop(), this.field_146999_f, this.field_147000_g));
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.guiLeft(), this.guiTop() + 4, this.field_146999_f, 8, I18n.func_135052_a(this.tile.getName(), new Object[0])).setTextColour(65535));
        if (this.tile.flowOverridden.value) {
            this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.guiLeft(), this.guiTop(), this.field_146999_f, this.field_147000_g, I18n.func_135052_a("gui.de.flowGateOverridden.txt", new Object[0])).setTextColour(65280));
        }
        else {
            this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.guiLeft(), this.guiTop() + 16, this.field_146999_f, 8, I18n.func_135052_a("gui.de.flowGateRSHigh.name", new Object[0])).setTextColour(16711680).setShadow(false).setAlignment(EnumAlignment.LEFT));
            this.manager.add((MGuiElementBase)(this.maxField = new MGuiTextField((IModularGui)this, this.guiLeft() + 4, this.guiTop() + 26, this.field_146999_f - 44, 16, this.field_146289_q)));
            this.manager.add((MGuiElementBase)new MGuiButton((IModularGui)this, "SAVE_HIGH", this.guiLeft() + this.field_146999_f - 39, this.guiTop() + 26, 35, 16, I18n.func_135052_a("gui.button.save", new Object[0])));
            this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.guiLeft(), this.guiTop() + 44, this.field_146999_f, 8, I18n.func_135052_a("gui.de.flowGateRSLow.name", new Object[0])).setTextColour(6684672).setShadow(false).setAlignment(EnumAlignment.LEFT));
            this.manager.add((MGuiElementBase)(this.minField = new MGuiTextField((IModularGui)this, this.guiLeft() + 4, this.guiTop() + 54, this.field_146999_f - 44, 16, this.field_146289_q)));
            this.manager.add((MGuiElementBase)new MGuiButton((IModularGui)this, "SAVE_LOW", this.guiLeft() + this.field_146999_f - 39, this.guiTop() + 54, 35, 16, I18n.func_135052_a("gui.button.save", new Object[0])));
            this.minField.setValidator((Predicate)this.fieldValidator);
            this.maxField.setValidator((Predicate)this.fieldValidator);
        }
        this.manager.add((MGuiElementBase)new MGuiLabel(this, this.guiLeft(), this.guiTop() + this.field_147000_g - 12, this.field_146999_f, 8, "") {
            public String getDisplayString() {
                return I18n.func_135052_a("gui.de.flowGateCurrentFlow.name", new Object[0]) + ": " + Utils.addCommas(GuiFlowGate.this.tile.getFlow()) + GuiFlowGate.this.tile.getUnits();
            }
        }.setTextColour(2894892).setShadow(false));
        this.manager.initElements();
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("SAVE_HIGH")) {
            this.tile.setMax(this.maxField.getText());
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("SAVE_LOW")) {
            this.tile.setMin(this.minField.getText());
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.tile.minFlow.value != this.ltMin && this.minField != null) {
            this.ltMin = this.tile.minFlow.value;
            this.minField.setText(String.valueOf(this.ltMin));
        }
        if (this.tile.maxFlow.value != this.ltMax && this.maxField != null) {
            this.ltMax = this.tile.maxFlow.value;
            this.maxField.setText(String.valueOf(this.ltMax));
        }
        if (this.maxField != null && !this.maxField.isFocused() && this.maxField.getText().equals("")) {
            this.maxField.setText("0");
        }
        if (this.minField != null && !this.minField.isFocused() && this.minField.getText().equals("")) {
            this.minField.setText("0");
        }
    }
}
