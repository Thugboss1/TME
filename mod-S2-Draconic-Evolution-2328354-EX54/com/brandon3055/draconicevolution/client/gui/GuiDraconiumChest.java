// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import codechicken.lib.math.MathHelper;
import java.io.IOException;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileDraconiumChest;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSlider;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiColourPicker;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSelectDialog;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiPopUpDialog;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import java.util.Locale;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSlotRender;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;
import com.brandon3055.brandonscore.lib.StackReference;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import java.util.ArrayList;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBackground;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonToggle;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.draconicevolution.inventory.ContainerDraconiumChest;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiDraconiumChest extends ModularGuiContainer<ContainerDraconiumChest> implements IMGuiListener
{
    public final TileDraconiumChest tile;
    public MGuiButtonToggle regionEditButton;
    public RegionEditor regionEditor;
    
    public GuiDraconiumChest(final TileDraconiumChest tile, final ContainerDraconiumChest container) {
        super((Container)container);
        this.tile = tile;
        this.field_146999_f = 480;
        this.field_147000_g = 266;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.manager.add((MGuiElementBase)new MGuiBackground((IModularGui)this, this.guiLeft(), this.guiTop(), 0, 0, this.xSize(), this.ySize(), "draconicevolution:textures/gui/draconium_chest.png").setTextureSize(512, 512));
        this.manager.add((MGuiElementBase)new MGuiBackground(this, this.guiLeft() + 45, this.guiTop() + 227, 0, 282, 88, 0, "draconicevolution:textures/gui/draconium_chest.png") {
            public boolean onUpdate() {
                final double progress = GuiDraconiumChest.this.tile.burnRate.value;
                this.ySize = (int)(14.0 * progress);
                this.yPos = GuiDraconiumChest.this.guiTop() + 227 + (int)(14.0 * (1.0 - progress));
                this.textureY = 282 + (14 - this.ySize);
                return super.onUpdate();
            }
        }.setTextureSize(512, 512));
        this.manager.add((MGuiElementBase)new MGuiBackground(this, this.guiLeft() + 44, this.guiTop() + 245, 0, 266, 0, 16, "draconicevolution:textures/gui/draconium_chest.png") {
            public boolean onUpdate() {
                final double progress = GuiDraconiumChest.this.tile.energySync.value / (double)GuiDraconiumChest.this.tile.energyStorage.getMaxEnergyStored();
                this.xSize = (int)(90.0 * progress);
                return super.onUpdate();
            }
        }.setTextureSize(512, 512));
        this.manager.add(new MGuiElementBase((IModularGui)this, this.guiLeft() + 44, this.guiTop() + 245, 90, 16).addChild((MGuiElementBase)new MGuiHoverPopup(this) {
            public List<String> getToolTip() {
                final List<String> list = new ArrayList<String>();
                list.add(InfoHelper.ITC() + I18n.func_135052_a("gui.de.energyStorage.txt", new Object[0]));
                list.add(InfoHelper.HITC() + Utils.formatNumber((long)GuiDraconiumChest.this.tile.energySync.value) + " / " + Utils.formatNumber((long)GuiDraconiumChest.this.tile.energyStorage.getMaxEnergyStored()));
                list.add(I18n.func_135052_a("gui.draconiumChest.energyConsumption.info", new Object[0]) + ": " + Utils.addCommas(GuiDraconiumChest.this.tile.smeltEnergyPerTick.value) + " RF/t");
                return list;
            }
        }.setHoverDelay(0)));
        this.manager.add((MGuiElementBase)new MGuiBackground(this, this.guiLeft() + 139, this.guiTop() + 202, 0, 297, 16, 0, "draconicevolution:textures/gui/draconium_chest.png") {
            public boolean onUpdate() {
                final double progress = Math.min(GuiDraconiumChest.this.tile.smeltProgress.value / GuiDraconiumChest.this.tile.smeltTime.value, 1.0);
                this.ySize = (int)(22.0 * progress);
                this.yPos = GuiDraconiumChest.this.guiTop() + 202 + (int)(22.0 * (1.0 - progress));
                this.textureY = 297 + (22 - this.ySize);
                return super.onUpdate();
            }
        }.setTextureSize(512, 512));
        this.manager.add(new MGuiElementBase((IModularGui)this, this.guiLeft() + 45, this.guiTop() + 227, 88, 13).addChild((MGuiElementBase)new MGuiHoverPopup(this) {
            public List<String> getToolTip() {
                final List<String> list = new ArrayList<String>();
                list.add(I18n.func_135052_a("gui.draconiumChest.processTime.info", new Object[0]) + ": " + Utils.round(GuiDraconiumChest.this.tile.smeltTime.value / 20.0, 100.0) + "s");
                return list;
            }
        }.setHoverDelay(0)));
        this.manager.add((MGuiElementBase)new MGuiStackIcon((IModularGui)this, this.guiLeft() + 7, this.guiTop() + 197, 36, 36, new StackReference("draconicevolution:draconic_core")).setToolTip(false)).addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.draconiumChest.speedBoost.info", new Object[0]) }));
        this.manager.add((MGuiElementBase)new MGuiSlotRender(this, this.guiLeft() + 16, this.guiTop() + 206, 18, 18) {
            public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                this.zOffset += 100.0;
                super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
                this.zOffset -= 100.0;
            }
        });
        this.manager.add(new MGuiButtonSolid(this, "SELECT_MODE", this.guiLeft() + 44, this.guiTop() + 190, 90, 12, "") {
            public String getDisplayString() {
                return I18n.func_135052_a("gui.draconiumChest.fMode.btn", new Object[0]) + ": " + TextFormatting.GOLD + I18n.func_135052_a("gui.draconiumChest.fMode." + GuiDraconiumChest.this.tile.autoSmeltMode.toString().toLowerCase(Locale.ENGLISH) + ".btn", new Object[0]);
            }
        }.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.draconiumChest.fMode.info", new Object[0]) }).setHoverDelay(10)), 1);
        this.manager.add((MGuiElementBase)(this.regionEditButton = (MGuiButtonToggle)new MGuiButtonToggle((IModularGui)this, "EDIT_REGIONS", this.guiLeft() + 390, this.guiTop() + 188, 84, 12, I18n.func_135052_a("gui.draconiumChest.ioRegions.btn", new Object[0])).setToolTip(new String[] { I18n.func_135052_a("gui.draconiumChest.ioRegions.info", new Object[0]) })));
        this.manager.add((MGuiElementBase)new MGuiButtonSolid(this, "PICK_COLOUR", this.guiLeft() + 390, this.guiTop() + 248, 84, 12, I18n.func_135052_a("gui.draconiumChest.pickColour.btn", new Object[0])) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return 0xFF000000 | GuiDraconiumChest.this.tile.colour.value;
            }
        }.setToolTip(new String[] { I18n.func_135052_a("gui.draconiumChest.pickColour.info", new Object[0]) }));
        this.manager.initElements();
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase element) {
        if (element instanceof MGuiButton && ((MGuiButton)element).buttonName.equals("SELECT_MODE")) {
            final MGuiPopUpDialog dialog = new MGuiPopUpDialog((IModularGui)this, element.xPos, element.yPos + element.ySize, element.xSize, 51, element);
            dialog.setCloseOnCapturedClick(true);
            final MGuiSelectDialog selector = new MGuiSelectDialog((IModularGui)this, dialog.xPos, dialog.yPos, dialog.xSize, dialog.ySize);
            final List<MGuiElementBase> modeButtons = new ArrayList<MGuiElementBase>();
            for (final TileDraconiumChest.AutoSmeltMode mode : TileDraconiumChest.AutoSmeltMode.values()) {
                final MGuiButtonSolid modeButton = new MGuiButtonSolid((IModularGui)this, mode.name(), 0, 0, dialog.xSize - 2, 12, mode.name().toLowerCase());
                modeButton.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.draconiumChest.fMode." + mode.name().toLowerCase(Locale.ENGLISH) + ".info", new Object[0]) }));
                modeButtons.add((MGuiElementBase)modeButton);
            }
            selector.setOptions((List)modeButtons, false);
            selector.setListener((IMGuiListener)this);
            final MGuiSelectDialog mGuiSelectDialog = selector;
            mGuiSelectDialog.xSize -= 10;
            dialog.addChild((MGuiElementBase)selector);
            dialog.show();
        }
        else if (eventString.equals("SELECTOR_PICK") && element instanceof MGuiButton) {
            final TileDraconiumChest.AutoSmeltMode newMode = TileDraconiumChest.AutoSmeltMode.valueOf(((MGuiButton)element).buttonName);
            this.tile.setAutoSmeltMode(newMode);
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
        else if (element instanceof MGuiButtonToggle && ((MGuiButtonToggle)element).buttonName.equals("EDIT_REGIONS")) {
            if (((MGuiButtonToggle)element).isPressed()) {
                this.regionEditor = new RegionEditor((IModularGui)this, this.guiLeft() + 160, this.guiTop() + 188, this.tile);
                this.manager.add((MGuiElementBase)this.regionEditor, 2);
                this.regionEditor.initElement();
            }
            else if (this.regionEditor != null) {
                this.manager.remove((MGuiElementBase)this.regionEditor);
                this.regionEditor = null;
            }
        }
        else if (element instanceof MGuiButton && ((MGuiButton)element).buttonName.equals("PICK_COLOUR")) {
            final MGuiColourPicker picker = new MGuiColourPicker(this, this.guiLeft() + this.xSize() / 2 - 40, this.guiTop() + this.ySize() / 2 - 40, element) {
                public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
                    super.onMGuiEvent(eventString, eventElement);
                    if (eventElement instanceof MGuiSlider || eventElement instanceof MGuiTextField) {
                        this.listener.onMGuiEvent("COLOUR_PICKED", (MGuiElementBase)this);
                    }
                }
            };
            picker.setColour(this.tile.colour.value);
            picker.setListener((IMGuiListener)this);
            picker.setIncludeAlpha(false);
            picker.initElement();
            picker.cancelButton.setEnabled(false);
            picker.selectButton.xSize = 72;
            picker.show();
        }
        else if (element instanceof MGuiColourPicker && eventString.equals("COLOUR_PICKED")) {
            this.tile.setColour(((MGuiColourPicker)element).getColourARGB());
        }
    }
    
    public void renderBackgroundLayer(final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(mouseX, mouseY, partialTicks);
        for (final TileDraconiumChest.SlotRegion region : this.tile.slotRegions) {
            if (region.enabled && !region.isDefault && (!region.invalid || this.regionEditor != null)) {
                int fill = 0;
                if (this.regionEditor != null && this.regionEditor.editingRegion == region.regionID) {
                    fill = (region.colour | 0x33000000);
                    if (region.invalid) {
                        fill = ((ClientEventHandler.elapsedTicks % 20 > 10) ? 0 : -65536);
                    }
                }
                GuiHelper.drawBorderedRect(this.guiLeft() + 6 + region.xPos * 18, this.guiTop() + 6 + region.yPos * 18, region.xSize * 18, region.ySize * 18, 1, fill, region.colour | 0xFF000000);
            }
        }
    }
    
    public class RegionEditor extends MGuiElementBase implements IMGuiListener
    {
        private final TileDraconiumChest tile;
        private int editingRegion;
        private boolean selectingRegion;
        private int selectStartX;
        private int selectStartY;
        private int selectEndX;
        private int selectEndY;
        
        public RegionEditor(final IModularGui modularGui, final int xPos, final int yPos, final TileDraconiumChest tile) {
            super(modularGui, xPos, yPos, 162, 74);
            this.editingRegion = -1;
            this.selectingRegion = false;
            this.selectStartX = 0;
            this.selectStartY = 0;
            this.selectEndX = 0;
            this.selectEndY = 0;
            this.tile = tile;
        }
        
        public void initElement() {
            for (int i = 0; i < 6; ++i) {
                final int colour = this.tile.slotRegions[i].colour | 0xA0000000;
                final int hColour = this.tile.slotRegions[i].colour | 0xFF000000;
                final int x = this.xPos + 1 + i % 2 * (this.xSize / 2);
                final int y = this.yPos + 1 + i / 2 * 19;
                this.addChild(new MGuiButtonSolid(this.modularGui, i, x, y, (this.xSize - 4) / 2, 18, I18n.func_135052_a("gui.draconiumChest.editRegion.btn", new Object[0]) + " " + (i + 1)).setColours(-16777216, colour, hColour).setListener((IMGuiListener)this).setButtonName("SELECT_REGION").addToGroup("R_SELECTORS"));
            }
            this.addChild(new MGuiButtonSolid(this.modularGui, 6, this.xPos + 1, this.yPos + this.ySize - 16, this.xSize - 2, 15, I18n.func_135052_a("gui.draconiumChest.editDefaultRegion.btn", new Object[0])).setColours(-16777216, -6250336, -1).setListener((IMGuiListener)this).setButtonName("SELECT_REGION").addToGroup("R_SELECTORS"));
            this.addChild(new MGuiLabel(this.modularGui, this.xPos + this.xSize, this.yPos + 14, this.xSize - 5, 60, I18n.func_135052_a("gui.draconiumChest.regionSelect.info", new Object[0])).setWrap(true).setEnabled(false).addToGroup("REGION_EDITOR").addToGroup("EXCLUDE_DEFAULT"));
            this.addChild(new MGuiBorderedRect(this.modularGui, this.xPos + this.xSize + 5, this.yPos + 14, this.xSize - 15, 60).setEnabled(false).addToGroup("REGION_EDITOR").addToGroup("EXCLUDE_DEFAULT"));
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_REGION", this.xPos + 45, this.yPos + 1, this.xSize - 46, 12, "") {
                public String getDisplayString() {
                    if (RegionEditor.this.editingRegion < 0 || RegionEditor.this.editingRegion >= 6) {
                        return "Error-InvalidGroup";
                    }
                    return RegionEditor.this.tile.slotRegions[RegionEditor.this.editingRegion].enabled ? (TextFormatting.RED + I18n.func_135052_a("gui.draconiumChest.disableRegion.btn", new Object[0])) : (TextFormatting.GREEN + I18n.func_135052_a("gui.draconiumChest.enableRegion.btn", new Object[0]));
                }
            }.setColours(-16777216, -5197648, -1).setListener((IMGuiListener)this).setEnabled(false).addToGroup("REGION_EDITOR").addToGroup("EXCLUDE_DEFAULT"));
            this.addChild(new MGuiButtonSolid(this.modularGui, "BACK", this.xPos + 1, this.yPos + 1, 43, 12, "Back").setColours(-16777216, -5197648, -1).setListener((IMGuiListener)this).setEnabled(false).addToGroup("REGION_EDITOR"));
            final int yAlign = this.yPos + this.ySize / 2 - 3;
            this.addChild(new MGuiElementBase(this.modularGui, this.xPos + this.xSize / 4 - 18, yAlign, 18, 18) {
                public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                    if (RegionEditor.this.editingRegion >= 0 && RegionEditor.this.editingRegion < RegionEditor.this.tile.slotRegions.length) {
                        this.drawBorderedRect((double)this.parent.xPos, (double)this.parent.yPos, (double)this.parent.xSize, (double)this.parent.ySize, 1.0, 0, 0xFF000000 | RegionEditor.this.tile.slotRegions[RegionEditor.this.editingRegion].colour);
                    }
                    this.drawBorderedRect((double)(this.xPos - 20), (double)(this.yPos - 1), 58.0, 20.0, 1.0, 0, -1);
                    this.drawBorderedRect((double)(this.xPos - 1), (double)(this.yPos - 20), 20.0, 58.0, 1.0, 0, -1);
                    this.drawBorderedRect((double)(this.xPos + 58), (double)(this.yPos - 20), 20.0, 58.0, 1.0, 0, -1);
                    this.drawBorderedRect((double)(this.xPos + 58), (double)(this.yPos - 1), 20.0, 20.0, 1.0, 0, -1);
                    this.drawBorderedRect((double)(this.xPos + 99), (double)(this.yPos - 20), 20.0, 39.0, 1.0, 0, -1);
                    this.drawBorderedRect((double)(this.xPos + 99), (double)(this.yPos - 1), 20.0, 20.0, 1.0, 0, -1);
                }
                
                public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                    ResourceHelperDE.bindTexture("textures/gui/draconium_chest.png");
                    if (RegionEditor.this.editingRegion >= 0 && RegionEditor.this.editingRegion < RegionEditor.this.tile.slotRegions.length) {
                        final TileDraconiumChest.SlotRegion region = RegionEditor.this.tile.slotRegions[RegionEditor.this.editingRegion];
                        this.drawModalRectWithCustomSizedTexture((double)(this.xPos + 61), (double)(this.yPos + 21), 0.0, (double)(319 + region.getFaceIO(EnumFacing.DOWN) * 14), 14.0, 14.0, 512.0, 512.0);
                        this.drawModalRectWithCustomSizedTexture((double)(this.xPos + 61), (double)(this.yPos - 17), 14.0, (double)(319 + region.getFaceIO(EnumFacing.UP) * 14), 14.0, 14.0, 512.0, 512.0);
                        this.drawModalRectWithCustomSizedTexture((double)(this.xPos + 2), (double)(this.yPos - 17), 14.0, (double)(319 + region.getFaceIO(EnumFacing.SOUTH) * 14), 14.0, 14.0, 512.0, 512.0);
                        this.drawModalRectWithCustomSizedTexture((double)(this.xPos + 2), (double)(this.yPos + 21), 0.0, (double)(319 + region.getFaceIO(EnumFacing.NORTH) * 14), 14.0, 14.0, 512.0, 512.0);
                        this.drawModalRectWithCustomSizedTexture((double)(this.xPos + 21), (double)(this.yPos + 2), 28.0, (double)(319 + region.getFaceIO(EnumFacing.WEST) * 14), 14.0, 14.0, 512.0, 512.0);
                        this.drawModalRectWithCustomSizedTexture((double)(this.xPos - 17), (double)(this.yPos + 2), 42.0, (double)(319 + region.getFaceIO(EnumFacing.EAST) * 14), 14.0, 14.0, 512.0, 512.0);
                        this.drawModalRectWithCustomSizedTexture((double)(this.xPos + 102), (double)(this.yPos - 17), 14.0, (double)(319 + region.getFurnaceIO() * 14), 14.0, 14.0, 512.0, 512.0);
                    }
                }
            }.addToGroup("REGION_EDITOR").setEnabled(false));
            this.addChild(new MGuiElementBase(this.modularGui, this.xPos + this.xSize / 4 - 18, yAlign, 18, 18) {
                public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                    super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
                    ResourceHelperDE.bindTexture("textures/models/draconium_chest.png");
                    final float red = (50 + (RegionEditor.this.tile.colour.value >> 16 & 0xFF)) / 255.0f;
                    final float green = (50 + (RegionEditor.this.tile.colour.value >> 8 & 0xFF)) / 255.0f;
                    final float blue = (50 + (RegionEditor.this.tile.colour.value & 0xFF)) / 255.0f;
                    GlStateManager.func_179124_c(red, green, blue);
                    final float scale = 16.0f;
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b((float)(this.xPos + 1), (float)(this.yPos + 16), 500.0f);
                    GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179152_a(scale, scale, -scale);
                    RenderTileDraconiumChest.modelChest.func_78231_a();
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b((float)(this.xPos + 60), (float)this.yPos, 500.0f);
                    GlStateManager.func_179152_a(scale, scale, -scale);
                    RenderTileDraconiumChest.modelChest.field_78234_a.field_78795_f = 0.0f;
                    RenderTileDraconiumChest.modelChest.func_78231_a();
                    GlStateManager.func_179121_F();
                }
            }.addToGroup("REGION_EDITOR").setEnabled(false));
            this.addChild(new MGuiStackIcon(this.modularGui, this.xPos + this.xSize / 4 + 82, yAlign, 18, 18, new StackReference(new ItemStack(Blocks.field_150460_al))).setToolTip(false).addToGroup("REGION_EDITOR").setEnabled(false));
            final Function<EnumFacing, List<String>> ioTooltipGetter = (Function<EnumFacing, List<String>>)(facing -> {
                final List<String> list = new ArrayList<String>();
                int io = 0;
                if (this.editingRegion >= 0) {
                    io = this.tile.slotRegions[this.editingRegion].getFaceIO(facing);
                }
                list.add(InfoHelper.ITC() + I18n.func_135052_a("gui.draconiumChest.toggleIOMode." + ((facing == null) ? "furnace" : facing.func_176610_l()) + ".btn", new Object[0]));
                list.add(InfoHelper.HITC() + I18n.func_135052_a("gui.draconiumChest.ioState" + io + ".btn", new Object[0]));
                return list;
            });
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_FACE_D", this.xPos + 81, yAlign + 19, 18, 18, "").setButtonId(0).setListener((IMGuiListener)this).addToGroup("REGION_EDITOR").setEnabled(false).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui) {
                public List<String> getToolTip() {
                    return ioTooltipGetter.apply(EnumFacing.DOWN);
                }
            }));
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_FACE_U", this.xPos + 81, yAlign - 19, 18, 18, "").setButtonId(1).setListener((IMGuiListener)this).addToGroup("REGION_EDITOR").setEnabled(false).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui) {
                public List<String> getToolTip() {
                    return ioTooltipGetter.apply(EnumFacing.UP);
                }
            }));
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_FACE_N", this.xPos + this.xSize / 4 - 18, yAlign + 19, 18, 18, "").setButtonId(2).setListener((IMGuiListener)this).addToGroup("REGION_EDITOR").setEnabled(false).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui) {
                public List<String> getToolTip() {
                    return ioTooltipGetter.apply(EnumFacing.NORTH);
                }
            }));
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_FACE_S", this.xPos + this.xSize / 4 - 18, yAlign - 19, 18, 18, "").setButtonId(3).setListener((IMGuiListener)this).addToGroup("REGION_EDITOR").setEnabled(false).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui) {
                public List<String> getToolTip() {
                    return ioTooltipGetter.apply(EnumFacing.SOUTH);
                }
            }));
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_FACE_W", this.xPos + this.xSize / 4 + 1, yAlign, 18, 18, "").setButtonId(4).setListener((IMGuiListener)this).addToGroup("REGION_EDITOR").setEnabled(false).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui) {
                public List<String> getToolTip() {
                    return ioTooltipGetter.apply(EnumFacing.WEST);
                }
            }));
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_FACE_E", this.xPos + this.xSize / 4 - 37, yAlign, 18, 18, "").setButtonId(5).setListener((IMGuiListener)this).addToGroup("REGION_EDITOR").setEnabled(false).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui) {
                public List<String> getToolTip() {
                    return ioTooltipGetter.apply(EnumFacing.EAST);
                }
            }));
            this.addChild(new MGuiButtonSolid(this.modularGui, "TOGGLE_FACE_E", this.xPos + 122, yAlign - 19, 18, 18, "").setButtonId(6).setListener((IMGuiListener)this).addToGroup("REGION_EDITOR").setEnabled(false).addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui) {
                public List<String> getToolTip() {
                    return ioTooltipGetter.apply(null);
                }
            }));
            super.initElement();
        }
        
        public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
            this.drawBorderedRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, 1.0, -16777216, -16777216);
            final int yAlign = this.yPos + this.ySize / 2 - 3;
            super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        }
        
        public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
            this.selectingRegion = false;
            int changeRegion = -1;
            final int x = (mouseX - 6 - GuiDraconiumChest.this.guiLeft()) / 18;
            final int y = (mouseY - 6 - GuiDraconiumChest.this.guiTop()) / 18;
            for (final TileDraconiumChest.SlotRegion region : this.tile.slotRegions) {
                if (region.enabled && region.getRectangle().contains(x, y) && region.regionID != this.editingRegion && !region.isDefault) {
                    changeRegion = region.regionID;
                    break;
                }
            }
            if (changeRegion != -1) {
                this.setChildGroupEnabled("R_SELECTORS", false);
                this.setChildGroupEnabled("REGION_EDITOR", true);
                this.editingRegion = changeRegion;
                this.setChildGroupEnabled("EXCLUDE_DEFAULT", this.editingRegion != 6);
                return true;
            }
            if (this.editingRegion < 0 || this.editingRegion >= this.tile.slotRegions.length || !GuiHelper.isInRect(GuiDraconiumChest.this.guiLeft() + 6, GuiDraconiumChest.this.guiTop() + 6, 468, 180, mouseX, mouseY)) {
                return super.mouseClicked(mouseX, mouseY, mouseButton) || (GuiDraconiumChest.this.regionEditButton != null && !GuiDraconiumChest.this.regionEditButton.isMouseOver(mouseX, mouseY));
            }
            if (!this.tile.slotRegions[this.editingRegion].enabled) {
                return this.tile.slotRegions[this.editingRegion].enabled = true;
            }
            final int n = (mouseX - 6 - GuiDraconiumChest.this.guiLeft()) / 18;
            this.selectEndX = n;
            this.selectStartX = n;
            final int n2 = (mouseY - 6 - GuiDraconiumChest.this.guiTop()) / 18;
            this.selectEndY = n2;
            this.selectStartY = n2;
            for (final TileDraconiumChest.SlotRegion region : this.tile.slotRegions) {
                if (region.enabled && region.getRectangle().contains(this.selectStartX, this.selectStartY) && region.regionID != this.editingRegion) {
                    return true;
                }
            }
            this.tile.slotRegions[this.editingRegion].xPos = this.selectStartX;
            this.tile.slotRegions[this.editingRegion].yPos = this.selectStartY;
            this.tile.slotRegions[this.editingRegion].xSize = 1;
            this.tile.slotRegions[this.editingRegion].ySize = 1;
            for (final TileDraconiumChest.SlotRegion r : this.tile.slotRegions) {
                r.validate();
            }
            return this.selectingRegion = true;
        }
        
        public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
            if (this.selectingRegion && this.editingRegion >= 0 && this.editingRegion < this.tile.slotRegions.length) {
                this.selectEndX = MathHelper.clip((mouseX - 6 - GuiDraconiumChest.this.guiLeft()) / 18, 0, 25);
                this.selectEndY = MathHelper.clip((mouseY - 6 - GuiDraconiumChest.this.guiTop()) / 18, 0, 9);
                final int xSize = this.selectEndX - this.selectStartX;
                final int ySize = this.selectEndY - this.selectStartY;
                this.tile.slotRegions[this.editingRegion].xPos = ((xSize < 0) ? this.selectEndX : this.selectStartX);
                this.tile.slotRegions[this.editingRegion].yPos = ((ySize < 0) ? this.selectEndY : this.selectStartY);
                this.tile.slotRegions[this.editingRegion].xSize = Math.abs(xSize) + 1;
                this.tile.slotRegions[this.editingRegion].ySize = Math.abs(ySize) + 1;
                for (final TileDraconiumChest.SlotRegion r : this.tile.slotRegions) {
                    r.validate();
                }
            }
            return super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
        }
        
        public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
            this.selectingRegion = false;
            if (this.editingRegion >= 0 || this.editingRegion < this.tile.slotRegions.length) {
                for (final TileDraconiumChest.SlotRegion r : this.tile.slotRegions) {
                    r.validate();
                }
                this.tile.setRegionState(this.editingRegion);
            }
            return super.mouseReleased(mouseX, mouseY, state);
        }
        
        public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
            if (eventElement instanceof MGuiButton && eventElement.isInGroup("R_SELECTORS") && ((MGuiButton)eventElement).buttonName.equals("SELECT_REGION")) {
                this.setChildGroupEnabled("R_SELECTORS", false);
                this.setChildGroupEnabled("REGION_EDITOR", true);
                this.editingRegion = ((MGuiButton)eventElement).buttonId;
                this.setChildGroupEnabled("EXCLUDE_DEFAULT", this.editingRegion != 6);
            }
            else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("TOGGLE_REGION")) {
                if (this.editingRegion >= 0 || this.editingRegion < this.tile.slotRegions.length) {
                    this.tile.slotRegions[this.editingRegion].enabled = !this.tile.slotRegions[this.editingRegion].enabled;
                    for (final TileDraconiumChest.SlotRegion r : this.tile.slotRegions) {
                        r.validate();
                    }
                    this.tile.setRegionState(this.editingRegion);
                }
            }
            else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("BACK")) {
                this.editingRegion = -1;
                this.setChildGroupEnabled("R_SELECTORS", true);
                this.setChildGroupEnabled("REGION_EDITOR", false);
            }
            else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.startsWith("TOGGLE_FACE_") && (this.editingRegion >= 0 || this.editingRegion < this.tile.slotRegions.length)) {
                final int bID = ((MGuiButton)eventElement).buttonId;
                final EnumFacing facing = (bID == 6) ? null : EnumFacing.func_82600_a(bID);
                final int io = this.tile.slotRegions[this.editingRegion].getFaceIO(facing);
                this.tile.slotRegions[this.editingRegion].setFaceIO(facing, (io == 3) ? 0 : (io + 1));
                this.tile.setRegionState(this.editingRegion);
            }
        }
    }
}
