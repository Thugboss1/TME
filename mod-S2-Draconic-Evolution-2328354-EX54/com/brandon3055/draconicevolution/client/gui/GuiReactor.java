// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import java.util.Collections;
import java.awt.Rectangle;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModuleManager;
import java.util.Locale;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import java.util.List;
import codechicken.lib.math.MathHelper;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTexturedPointer;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.gui.Gui;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import net.minecraft.client.resources.I18n;
import com.brandon3055.draconicevolution.client.render.tile.RenderTileReactorCore;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBackground;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorComponent;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.api.IJEIClearence;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.draconicevolution.inventory.ContainerReactor;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiReactor extends ModularGuiContainer<ContainerReactor> implements IMGuiListener, IJEIClearence
{
    private EntityPlayer player;
    private final TileReactorCore tile;
    public TileReactorComponent component;
    private static double compPanelAnim;
    private static boolean compPanelExtended;
    private MGuiElementBase compPanel;
    
    public GuiReactor(final EntityPlayer player, final TileReactorCore tile) {
        super((Container)new ContainerReactor(player, tile));
        this.component = null;
        this.player = player;
        this.tile = tile;
        this.field_146999_f = 248;
        this.field_147000_g = 222;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.manager.add(this.compPanel = (MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.field_147003_i + this.field_146999_f, this.field_147009_r + 125, 0, 91));
        this.manager.add((MGuiElementBase)new MGuiBackground(this, this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g, "draconicevolution:textures/gui/reactor.png") {
            public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                super.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
                RenderTileReactorCore.renderGUI(GuiReactor.this.tile, GuiReactor.this.field_147003_i + this.xSize / 2, GuiReactor.this.field_147009_r + 70);
            }
        });
        this.manager.add((MGuiElementBase)new MGuiBorderedRect(this, this.field_147003_i + 12, this.field_147009_r + 138, 162, 77) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD;
            }
        });
        int y = this.field_147009_r + 140;
        this.manager.add(new MGuiLabel(this, this.field_147003_i + 10, y, 162, 8, I18n.func_135052_a("gui.reactor.coreVolume.info", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(49407).addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.reactor.coreVolume.txt", new Object[0]) }).setHoverDelay(2)));
        final ModuleManager manager = this.manager;
        final int x1 = this.field_147003_i + 13;
        y += 8;
        manager.add((MGuiElementBase)new MGuiLabel(this, x1, y, 162, 8, "") {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
            
            public String getDisplayString() {
                return Utils.round((GuiReactor.this.tile.reactableFuel.value + GuiReactor.this.tile.convertedFuel.value) / 1296.0, 100.0) + "m^3";
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(11579568));
        final ModuleManager manager2 = this.manager;
        final int x2 = this.field_147003_i + 10;
        y += 11;
        manager2.add(new MGuiLabel(this, x2, y, 162, 8, I18n.func_135052_a("gui.reactor.genRate.info", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(49407).addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.reactor.genRate.txt", new Object[0]) }).setHoverDelay(2)));
        final ModuleManager manager3 = this.manager;
        final int x3 = this.field_147003_i + 13;
        y += 8;
        manager3.add((MGuiElementBase)new MGuiLabel(this, x3, y, 162, 8, "") {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
            
            public String getDisplayString() {
                return Utils.addCommas((int)GuiReactor.this.tile.generationRate.value) + " RF/t";
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(11579568));
        final ModuleManager manager4 = this.manager;
        final int x4 = this.field_147003_i + 10;
        y += 11;
        manager4.add(new MGuiLabel(this, x4, y, 162, 8, I18n.func_135052_a("gui.reactor.fieldInputRate.info", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(49407).addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.reactor.inputRate.txt", new Object[0]) }).setHoverDelay(2)));
        final ModuleManager manager5 = this.manager;
        final int x5 = this.field_147003_i + 13;
        y += 8;
        manager5.add((MGuiElementBase)new MGuiLabel(this, x5, y, 162, 8, "") {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
            
            public String getDisplayString() {
                final double inputRate = GuiReactor.this.tile.fieldDrain.value / (1.0 - GuiReactor.this.tile.shieldCharge.value / GuiReactor.this.tile.maxShieldCharge.value);
                return Utils.addCommas((int)Math.min(inputRate, 2.147483647E9)) + "RF/t";
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(11579568));
        final ModuleManager manager6 = this.manager;
        final int x6 = this.field_147003_i + 10;
        y += 11;
        manager6.add(new MGuiLabel(this, x6, y, 162, 8, I18n.func_135052_a("gui.reactor.fuelConversionRate.info", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(49407).addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.reactor.conversionRate.txt", new Object[0]) }).setHoverDelay(2)));
        final ModuleManager manager7 = this.manager;
        final int x7 = this.field_147003_i + 13;
        y += 8;
        manager7.add((MGuiElementBase)new MGuiLabel(this, x7, y, 162, 8, "") {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
            
            public String getDisplayString() {
                return Utils.addCommas((int)Math.round(GuiReactor.this.tile.fuelUseRate.value * 1000000.0)) + "nb/t";
            }
        }.setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(11579568));
        this.manager.add((MGuiElementBase)new MGuiLabel(this, this.field_147003_i + 13, this.field_147009_r + 139, 161, 77, "Emergency shield reserve is now active but it wont last long! There is no way to stop the overload the stabilizers are fried. I suggest you run!") {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value == TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setWrap(true).setAlignment(EnumAlignment.LEFT).setShadow(false).setTextColour(11579568));
        this.manager.add((MGuiElementBase)new MGuiElementBase(this) {
            public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                if (GuiReactor.this.tile.reactorState.value == TileReactorCore.ReactorState.COLD) {
                    GuiHelper.drawPlayerSlots((Gui)GuiReactor.this, GuiReactor.this.field_147003_i + 43 - 31, GuiReactor.this.field_147009_r + 139, false);
                    ResourceHelperBC.bindTexture("textures/gui/bc_widgets.png");
                    for (int x = 0; x < 3; ++x) {
                        this.drawTexturedModalRect(GuiReactor.this.field_147003_i + 182 + x * 18, GuiReactor.this.field_147009_r + 148, 138, 0, 18, 18);
                    }
                    for (int x = 0; x < 3; ++x) {
                        this.drawTexturedModalRect(GuiReactor.this.field_147003_i + 182 + x * 18, GuiReactor.this.field_147009_r + 179, 138, 0, 18, 18);
                    }
                }
            }
        });
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.field_147003_i, this.field_147009_r + 2, this.field_146999_f, 12, I18n.func_135052_a("gui.reactor.draconicReactor.txt", new Object[0])).setAlignment(EnumAlignment.CENTER).setTextColour(65535));
        this.manager.add((MGuiElementBase)new MGuiLabel(this, this.field_147003_i + 182, this.field_147009_r + 139, 54, 8, I18n.func_135052_a("gui.reactor.fuelIn.txt", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value == TileReactorCore.ReactorState.COLD;
            }
        }.setAlignment(EnumAlignment.CENTER));
        this.manager.add((MGuiElementBase)new MGuiLabel(this, this.field_147003_i + 182, this.field_147009_r + 170, 54, 8, I18n.func_135052_a("gui.reactor.chaosOut.txt", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value == TileReactorCore.ReactorState.COLD;
            }
        }.setAlignment(EnumAlignment.CENTER));
        this.manager.add((MGuiElementBase)new MGuiLabel(this, this.field_147003_i + 7, this.field_147009_r + 127, this.field_146999_f, 12, "") {
            public String getDisplayString() {
                String s = ((TileReactorCore.ReactorState)GuiReactor.this.tile.reactorState.value).localize();
                if (GuiReactor.this.tile.reactorState.value == TileReactorCore.ReactorState.BEYOND_HOPE && ClientEventHandler.elapsedTicks % 10 > 5) {
                    s = TextFormatting.DARK_RED + "**" + s + "**";
                }
                else if (GuiReactor.this.tile.reactorState.value == TileReactorCore.ReactorState.BEYOND_HOPE) {
                    s = TextFormatting.DARK_RED + "--" + s + "--";
                }
                return TextFormatting.GOLD + I18n.func_135052_a("gui.reactor.status.info", new Object[0]) + ": " + s;
            }
            
            public boolean isEnabled() {
                return super.isEnabled();
            }
            
            public boolean getDropShadow() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setAlignment(EnumAlignment.LEFT));
        this.manager.add(new MGuiTexturedPointer(this, this.field_147003_i + 11, this.field_147009_r + 5, 14, 112, 0, 222, 5, ResourceHelperDE.getResource("textures/gui/reactor.png")) {
            public double getPos() {
                return MathHelper.clip(GuiReactor.this.tile.temperature.value / 10000.0, 0.0, 1.0);
            }
        }.addChild((MGuiElementBase)new MGuiHoverPopup(this) {
            public List<String> getToolTip() {
                return GuiReactor.this.getTempStats();
            }
        }.setHoverDelay(5)));
        this.manager.add(new MGuiTexturedPointer(this, this.field_147003_i + 35, this.field_147009_r + 5, 14, 112, 0, 222, 5, ResourceHelperDE.getResource("textures/gui/reactor.png")) {
            public double getPos() {
                return MathHelper.clip(GuiReactor.this.tile.shieldCharge.value / Math.max(GuiReactor.this.tile.maxShieldCharge.value, 1.0), 0.0, 1.0);
            }
        }.addChild((MGuiElementBase)new MGuiHoverPopup(this) {
            public List<String> getToolTip() {
                return GuiReactor.this.getShieldStats();
            }
        }.setHoverDelay(5)));
        this.manager.add(new MGuiTexturedPointer(this, this.field_147003_i + 199, this.field_147009_r + 5, 14, 112, 0, 222, 5, ResourceHelperDE.getResource("textures/gui/reactor.png")) {
            public double getPos() {
                return MathHelper.clip(GuiReactor.this.tile.saturation.value / (double)Math.max(GuiReactor.this.tile.maxSaturation.value, 1), 0.0, 1.0);
            }
        }.addChild((MGuiElementBase)new MGuiHoverPopup(this) {
            public List<String> getToolTip() {
                return GuiReactor.this.getSaturationStats();
            }
        }.setHoverDelay(5)));
        this.manager.add(new MGuiTexturedPointer(this, this.field_147003_i + 223, this.field_147009_r + 5, 14, 112, 0, 222, 5, ResourceHelperDE.getResource("textures/gui/reactor.png")) {
            public double getPos() {
                return MathHelper.clip(GuiReactor.this.tile.convertedFuel.value / Math.max(GuiReactor.this.tile.reactableFuel.value + GuiReactor.this.tile.convertedFuel.value, 1.0), 0.0, 1.0);
            }
        }.addChild((MGuiElementBase)new MGuiHoverPopup(this) {
            public List<String> getToolTip() {
                return GuiReactor.this.getFuelStats();
            }
        }.setHoverDelay(5)));
        this.manager.add((MGuiElementBase)new MGuiButtonSolid(this, "CHARGE", this.field_147003_i + 182, this.field_147009_r + 199, 54, 14, I18n.func_135052_a("gui.reactor.charge.btn", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.canCharge();
            }
        });
        this.manager.add((MGuiElementBase)new MGuiButtonSolid(this, "ACTIVATE", this.field_147003_i + 182, this.field_147009_r + 182, 54, 14, I18n.func_135052_a("gui.reactor.activate.btn", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.canActivate();
            }
        });
        this.manager.add((MGuiElementBase)new MGuiButtonSolid(this, "SHUTDOWN", this.field_147003_i + 182, this.field_147009_r + 199, 54, 14, I18n.func_135052_a("gui.reactor.shutdown.btn", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.canStop();
            }
        });
        this.manager.add(new MGuiButtonSolid(this, "FAIL_SAFE", this.field_147003_i + 182, this.field_147009_r + 165, 54, 14, I18n.func_135052_a("gui.reactor.failSafe.btn", new Object[0])) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
            
            public void onPressed(final int mouseX, final int mouseY, final int mouseButton) {
                GuiReactor.this.tile.toggleFailSafe();
            }
            
            public int getFillColour(final boolean hovering, final boolean disabled) {
                if (GuiReactor.this.tile.failSafeMode.value) {
                    return -12566273;
                }
                return super.getFillColour(hovering, disabled);
            }
        }.addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.reactor.failSafe.txt", new Object[0]) })));
        this.manager.add(new MGuiLabel(this, this.field_147003_i + 180, this.field_147009_r + 138, 58, 24, I18n.func_135052_a("gui.reactor.rsMode.btn", new Object[0]).replaceAll("\\\\n", "\n")) {
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.COLD && GuiReactor.this.component != null && GuiReactor.this.tile.reactorState.value != TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setWrap(true).addChild((MGuiElementBase)new MGuiButtonSolid(this, "TOGGLE_COMP_P", this.field_147003_i + 182, this.field_147009_r + 138, 54, 24, "") {
            public String getDisplayString() {
                return super.getDisplayString();
            }
        }).addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.reactor.redstoneMode.txt", new Object[0]) })));
        this.manager.add((MGuiElementBase)new MGuiLabel(this, this.field_147003_i + 175, this.field_147009_r + 138, 68, 80, "ETE") {
            public String getDisplayString() {
                return "Estimated\nTime\nUntil\nDetonation\n\n" + TextFormatting.UNDERLINE + ((GuiReactor.this.tile.explosionCountdown.value >= 0) ? (GuiReactor.this.tile.explosionCountdown.value / 20 + "s") : "Calculating..");
            }
            
            public boolean isEnabled() {
                return GuiReactor.this.tile.reactorState.value == TileReactorCore.ReactorState.BEYOND_HOPE;
            }
        }.setWrap(true).setTextColour(16711680).setShadow(false));
        y = 0;
        for (final TileReactorComponent.RSMode mode : TileReactorComponent.RSMode.values()) {
            this.manager.add(new MGuiButtonSolid(this, "RS_T", this.field_147003_i + this.field_146999_f + 2, this.field_147009_r + 127 + y, 66, 10, I18n.func_135052_a("gui.reactor.rsMode_" + mode.name().toLowerCase(Locale.ENGLISH) + ".btn", new Object[0])) {
                public boolean isEnabled() {
                    return GuiReactor.compPanelAnim == 1.0 && GuiReactor.this.component != null;
                }
                
                public int getFillColour(final boolean hovering, final boolean disabled) {
                    if (GuiReactor.this.component != null && GuiReactor.this.component.rsMode.value == mode) {
                        return -5636096;
                    }
                    if (hovering) {
                        return -10132123;
                    }
                    return super.getFillColour(hovering, disabled);
                }
                
                public int getBorderColour(final boolean hovering, final boolean disabled) {
                    return this.getFillColour(hovering, disabled);
                }
                
                public void onPressed(final int mouseX, final int mouseY, final int mouseButton) {
                    if (GuiReactor.this.component != null) {
                        GuiReactor.this.component.setRSMode(GuiReactor.this.player, mode);
                    }
                }
            }.setColours(-12237499, -12237499, -12237499).addChild((MGuiElementBase)new MGuiHoverPopup((IModularGui)this, new String[] { I18n.func_135052_a("gui.reactor.rsMode_" + mode.name().toLowerCase(Locale.ENGLISH) + ".txt", new Object[0]) })));
            y += 11;
        }
        this.manager.initElements();
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton) {
            if (((MGuiButton)eventElement).buttonName.equals("CHARGE")) {
                this.tile.chargeReactor();
            }
            else if (((MGuiButton)eventElement).buttonName.equals("ACTIVATE")) {
                this.tile.activateReactor();
            }
            else if (((MGuiButton)eventElement).buttonName.equals("SHUTDOWN")) {
                this.tile.shutdownReactor();
            }
            else if (((MGuiButton)eventElement).buttonName.equals("TOGGLE_COMP_P")) {
                GuiReactor.compPanelExtended = !GuiReactor.compPanelExtended;
            }
        }
    }
    
    public List<String> getTempStats() {
        final List<String> list = new ArrayList<String>();
        list.add(I18n.func_135052_a("gui.reactor.reactionTemp.info", new Object[0]));
        list.add(Utils.round(this.tile.temperature.value, 10.0) + "C");
        return list;
    }
    
    public List<String> getShieldStats() {
        final List<String> list = new ArrayList<String>();
        list.add(I18n.func_135052_a("gui.reactor.fieldStrength.info", new Object[0]));
        if (this.tile.maxShieldCharge.value > 0.0) {
            list.add(Utils.round(this.tile.shieldCharge.value / this.tile.maxShieldCharge.value * 100.0, 100.0) + "%");
        }
        list.add(Utils.addCommas((int)this.tile.shieldCharge.value) + " / " + Utils.addCommas((int)this.tile.maxShieldCharge.value));
        return list;
    }
    
    public List<String> getSaturationStats() {
        final List<String> list = new ArrayList<String>();
        list.add(I18n.func_135052_a("gui.reactor.energySaturation.info", new Object[0]));
        if (this.tile.maxSaturation.value > 0) {
            list.add(Utils.round(this.tile.saturation.value / (double)this.tile.maxSaturation.value * 100.0, 100.0) + "%");
        }
        list.add(Utils.addCommas(this.tile.saturation.value) + " / " + Utils.addCommas(this.tile.maxSaturation.value));
        return list;
    }
    
    public List<String> getFuelStats() {
        final List<String> list = new ArrayList<String>();
        list.add(I18n.func_135052_a("gui.reactor.fuelConversion.info", new Object[0]));
        if (this.tile.reactableFuel.value + this.tile.convertedFuel.value > 0.0) {
            list.add(Utils.round(this.tile.convertedFuel.value / (this.tile.reactableFuel.value + this.tile.convertedFuel.value) * 100.0, 100.0) + "%");
        }
        list.add(Utils.round(this.tile.convertedFuel.value, 100.0) + " / " + Utils.round(this.tile.convertedFuel.value + this.tile.reactableFuel.value, 100.0));
        return list;
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.tile.reactorState.value == TileReactorCore.ReactorState.COLD != ((ContainerReactor)this.container).fuelSlots) {
            ((ContainerReactor)this.container).setSlotState();
        }
        if (GuiReactor.compPanelExtended && (GuiReactor.compPanelAnim < 1.0 || this.compPanel.xSize != 70)) {
            GuiReactor.compPanelAnim += 0.1;
            if (GuiReactor.compPanelAnim > 1.0) {
                GuiReactor.compPanelAnim = 1.0;
            }
            this.compPanel.xSize = (int)(GuiReactor.compPanelAnim * 70.0);
        }
        else if (!GuiReactor.compPanelExtended && GuiReactor.compPanelAnim > 0.0) {
            GuiReactor.compPanelAnim -= 0.1;
            if (GuiReactor.compPanelAnim < 0.0) {
                GuiReactor.compPanelAnim = 0.0;
            }
            this.compPanel.xSize = (int)(GuiReactor.compPanelAnim * 70.0);
        }
        if (this.compPanel.isEnabled() && GuiReactor.compPanelAnim == 0.0) {
            this.compPanel.setEnabled(false);
        }
        else if (!this.compPanel.isEnabled() && GuiReactor.compPanelAnim > 0.0) {
            this.compPanel.setEnabled(true);
        }
    }
    
    public List<Rectangle> getGuiExtraAreas() {
        if (this.compPanel == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(new Rectangle(this.compPanel.xPos, this.compPanel.yPos, this.compPanel.xSize, this.compPanel.ySize));
    }
    
    static {
        GuiReactor.compPanelAnim = 0.0;
        GuiReactor.compPanelExtended = false;
    }
}
