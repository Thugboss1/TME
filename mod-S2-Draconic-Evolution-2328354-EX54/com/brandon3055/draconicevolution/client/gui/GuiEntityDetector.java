// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import net.minecraft.client.gui.Gui;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import cofh.redstoneflux.api.IEnergyHandler;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.ModuleBuilder;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBackground;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.lib.EntityFilter;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonToggle;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiEnergyBar;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.MGuiEntityFilter;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEntityDetector;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.draconicevolution.inventory.ContainerDummy;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiEntityDetector extends ModularGuiContainer<ContainerDummy> implements IMGuiListener
{
    private EntityPlayer player;
    private TileEntityDetector tile;
    private MGuiEntityFilter filter;
    private MGuiEnergyBar energyBar;
    private MGuiButton incrementRange;
    private MGuiButton decrementRange;
    private MGuiButton incrementPulse;
    private MGuiButton decrementPulse;
    private MGuiButton incrementRSMin;
    private MGuiButton decrementRSMin;
    private MGuiButton incrementRSMax;
    private MGuiButton decrementRSMax;
    private MGuiButtonToggle outputMode;
    
    public GuiEntityDetector(final EntityPlayer player, final TileEntityDetector tile) {
        super((Container)new ContainerDummy((TileBCBase)tile, player, 10, 124));
        this.energyBar = new MGuiEnergyBar((IModularGui)this);
        this.player = player;
        this.tile = tile;
        this.field_146999_f = 198;
        this.field_147000_g = 204;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.guiLeft(), this.guiTop() + 3, this.field_146999_f, 12, DEFeatures.entityDetector.func_149732_F()).setTextColour(65535));
        this.filter = new MGuiEntityFilter(this, this.tile.entityFilter, this.guiLeft() + 4, this.guiTop() + 3, this.field_146999_f - 8, this.field_147000_g - 6) {
            public void addExtraElements(final MGuiEntityFilter filter) {
                this.addChild((MGuiElementBase)new MGuiButtonSolid((IModularGui)GuiEntityDetector.this, "CLOSE_FILTER", GuiEntityDetector.this.guiLeft() + GuiEntityDetector.this.field_146999_f - 44, GuiEntityDetector.this.guiTop() + GuiEntityDetector.this.field_147000_g - 15, 40, 12, I18n.func_135052_a("gui.de.button.close", new Object[0])));
                filter.childElements.addFirst(MGuiBackground.newGenericBackground((IModularGui)GuiEntityDetector.this, GuiEntityDetector.this.guiLeft(), GuiEntityDetector.this.guiTop(), GuiEntityDetector.this.field_146999_f, GuiEntityDetector.this.field_147000_g));
            }
        };
        this.filter.playerNames = this.tile.playerNames;
        this.filter.setEnabled(false);
        this.manager.add((MGuiElementBase)this.filter, 2);
        final int guiLeft = this.guiLeft();
        final int xSize = this.field_146999_f - 18;
        this.manager.add((MGuiElementBase)MGuiBackground.newGenericBackground((IModularGui)this, guiLeft, this.guiTop(), xSize, this.field_147000_g));
        final ModuleBuilder.RawColumns builder = new ModuleBuilder.RawColumns(guiLeft + 9, this.guiTop() + 14, 3, 12, 1);
        builder.add((MGuiElementBase)(this.decrementRange = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "-")));
        MGuiElementBase element;
        builder.add(element = (MGuiElementBase)new MGuiLabel(this, 0, 0, xSize - 45, 12, "") {
            public String getDisplayString() {
                return I18n.func_135052_a("gui.entityDetector.range", new Object[0]) + ": " + GuiEntityDetector.this.tile.RANGE.value + " blocks.";
            }
        });
        element.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.entityDetector.range.info", new Object[0]) }, element).setHoverDelay(10));
        builder.add((MGuiElementBase)(this.incrementRange = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "+")));
        builder.add((MGuiElementBase)(this.decrementPulse = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "-")));
        builder.add(element = (MGuiElementBase)new MGuiLabel(this, 0, 0, xSize - 45, 12, "") {
            public String getDisplayString() {
                return I18n.func_135052_a("gui.entityDetector.pulseDelay", new Object[0]) + ": " + GuiEntityDetector.this.tile.PULSE_RATE.value / 20.0 + " sec.";
            }
        });
        element.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.entityDetector.pulseDelay.info", new Object[0]) }, element).setHoverDelay(10));
        builder.add((MGuiElementBase)(this.incrementPulse = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "+")));
        builder.add((MGuiElementBase)(this.decrementRSMin = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "-")));
        builder.add(element = (MGuiElementBase)new MGuiLabel(this, 0, 0, xSize - 45, 12, "") {
            public String getDisplayString() {
                return I18n.func_135052_a("gui.entityDetector.rsMin", new Object[0]) + ": " + GuiEntityDetector.this.tile.RS_MIN_DETECTION.value;
            }
        });
        element.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.entityDetector.rsMin.info", new Object[0]) }, element).setHoverDelay(10));
        builder.add((MGuiElementBase)(this.incrementRSMin = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "+")));
        builder.add((MGuiElementBase)(this.decrementRSMax = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "-")));
        builder.add(element = (MGuiElementBase)new MGuiLabel(this, 0, 0, xSize - 45, 12, "") {
            public String getDisplayString() {
                return I18n.func_135052_a("gui.entityDetector.rsMax", new Object[0]) + ": " + GuiEntityDetector.this.tile.RS_MAX_DETECTION.value;
            }
        });
        element.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.entityDetector.rsMax.info", new Object[0]) }, element).setHoverDelay(10));
        builder.add((MGuiElementBase)(this.incrementRSMax = new MGuiButton((IModularGui)this, 0, 0, 12, 12, "+")));
        builder.finish(this.manager, 1);
        this.manager.add((MGuiElementBase)(this.outputMode = new MGuiButtonToggle(this, guiLeft + 9, builder.builderEndY + 1, xSize - 18, 12, "") {
            public String getDisplayString() {
                return GuiEntityDetector.this.tile.PULSE_RS_MODE.value ? I18n.func_135052_a("gui.entityDetector.outputPulse", new Object[0]) : I18n.func_135052_a("gui.entityDetector.outputContin", new Object[0]);
            }
            
            public boolean isPressed() {
                return GuiEntityDetector.this.tile.PULSE_RS_MODE.value;
            }
        }), 1);
        this.outputMode.setToolTip(new String[] { I18n.func_135052_a("gui.entityDetector.output.info", new Object[0]) }).setToolTipDelay(10);
        this.manager.add(element = (MGuiElementBase)new MGuiButton((IModularGui)this, guiLeft + 9, this.outputMode.yPos + 13, xSize - 18, 12, I18n.func_135052_a("gui.entityDetector.filter", new Object[0])).setButtonName("OPEN_FILTER"));
        if (DEConfig.entityDetectorPowerModifier > 0.0) {
            this.manager.add(element = (MGuiElementBase)new MGuiLabel(this, guiLeft + 9, element.yPos + 13, xSize - 18, 12, "") {
                public String getDisplayString() {
                    return I18n.func_135052_a("gui.entityDetector.energyCost", new Object[0]) + ": " + Utils.formatNumber((long)GuiEntityDetector.this.tile.getPulseCost()) + " RF";
                }
            }, 1);
            element.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.entityDetector.energyCost.info", new Object[0]) }, element).setHoverDelay(10));
            this.manager.add((MGuiElementBase)(this.energyBar = new MGuiEnergyBar((IModularGui)this, guiLeft + 9, this.guiTop() + 106, xSize - 18, 14).setEnergyHandler((IEnergyHandler)this.tile).setHorizontal(true)), 1);
        }
        this.manager.add((MGuiElementBase)new MGuiElementBase(this) {
            public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                GuiHelper.drawPlayerSlots((Gui)GuiEntityDetector.this, GuiEntityDetector.this.guiLeft() + GuiEntityDetector.this.field_146999_f / 2 - 9, GuiEntityDetector.this.guiTop() + 123, true);
            }
        });
        this.manager.initElements();
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("CLOSE_FILTER")) {
            this.filter.setEnabled(false);
            this.energyBar.setEnabled(true);
            this.filter.onClose();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("OPEN_FILTER")) {
            this.filter.setEnabled(true);
            this.energyBar.setEnabled(false);
        }
        else if (eventElement == this.decrementRange || eventElement == this.incrementRange) {
            this.tile.adjustRange(eventElement == this.decrementRange, func_146272_n());
        }
        else if (eventElement == this.decrementPulse || eventElement == this.incrementPulse) {
            this.tile.adjustPulseRate(eventElement == this.decrementPulse, func_146272_n());
        }
        else if (eventElement == this.decrementRSMin || eventElement == this.incrementRSMin) {
            this.tile.adjustRSMin(eventElement == this.decrementRSMin, func_146272_n());
        }
        else if (eventElement == this.decrementRSMax || eventElement == this.incrementRSMax) {
            this.tile.adjustRSMax(eventElement == this.decrementRSMax, func_146272_n());
        }
        else if (eventElement == this.outputMode) {
            this.tile.togglePulsemode();
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
    }
}
