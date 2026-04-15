// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import codechicken.lib.data.MCDataOutput;
import com.brandon3055.brandonscore.client.gui.effects.GuiEffect;
import net.minecraft.world.World;
import org.lwjgl.input.Mouse;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.ModuleBuilder;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;
import com.brandon3055.brandonscore.lib.StackReference;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.resources.I18n;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.client.gui.Gui;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBackground;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import java.awt.Rectangle;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiEnergyBar;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiEffectRenderer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCelestialManipulator;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.api.IJEIClearence;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.draconicevolution.inventory.ContainerDummy;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModularGuiContainer;

public class GuiCelestialManipulator extends ModularGuiContainer<ContainerDummy> implements IMGuiListener, IJEIClearence
{
    private EntityPlayer player;
    private TileCelestialManipulator tile;
    private MGuiEffectRenderer effectRenderer;
    private MGuiButtonSolid weatherMode;
    private MGuiButtonSolid sunMode;
    private List<MGuiElementBase> weatherControls;
    private List<MGuiElementBase> sunControls;
    private MGuiEnergyBar energyBar;
    private MGuiBorderedRect rsBackGround;
    private MGuiElementBase[] rsControlButtons;
    private double rsTabAnim;
    private boolean rsTabEnabled;
    private Rectangle animRect;
    
    public GuiCelestialManipulator(final EntityPlayer player, final TileCelestialManipulator tile) {
        super((Container)new ContainerDummy((TileBCBase)tile, player, 10, 120));
        this.weatherControls = new ArrayList<MGuiElementBase>();
        this.sunControls = new ArrayList<MGuiElementBase>();
        this.rsControlButtons = new MGuiElementBase[10];
        this.rsTabAnim = 0.0;
        this.rsTabEnabled = false;
        this.animRect = new Rectangle(0, 0, 0, 0);
        this.field_146999_f = 180;
        this.field_147000_g = 200;
        this.player = player;
        this.tile = tile;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.manager.clear();
        this.weatherControls.clear();
        this.sunControls.clear();
        this.manager.add((MGuiElementBase)MGuiBackground.newGenericBackground((IModularGui)this, this.field_147003_i, this.field_147009_r + 97, this.field_146999_f, this.field_147000_g - 97));
        this.manager.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.field_147003_i, this.field_147009_r - 12, this.field_146999_f, 12, DEFeatures.celestialManipulator.func_149732_F()).setTextColour(65535));
        this.manager.add((MGuiElementBase)new MGuiElementBase(this) {
            public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
                GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                GuiHelper.drawPlayerSlots((Gui)GuiCelestialManipulator.this, GuiCelestialManipulator.this.field_147003_i + GuiCelestialManipulator.this.field_146999_f / 2, GuiCelestialManipulator.this.field_147009_r + 119, true);
            }
        });
        this.manager.add((MGuiElementBase)(this.effectRenderer = new MGuiEffectRenderer((IModularGui)this).setParticleTexture(DEParticles.DE_SHEET.toString())));
        this.manager.add((MGuiElementBase)(this.weatherMode = new MGuiButtonSolid(this, "WEATHER_MODE", this.field_147003_i + 5, this.field_147009_r + 1, 50, 12, I18n.func_135052_a("gui.de.celMod.weather", new Object[0])) {
            public int getTextColour(final boolean hovered, final boolean disabled) {
                return disabled ? -1872756736 : (hovered ? -1870594049 : -1872691360);
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return disabled ? -1878982912 : (hovering ? -1878982912 : -1878982657);
            }
        }.setColours(-1879048192, -1877929711, -1876811230)));
        this.manager.add((MGuiElementBase)(this.sunMode = new MGuiButtonSolid(this, "SUN_MODE", this.field_147003_i + this.field_146999_f - 55, this.field_147009_r + 1, 50, 12, I18n.func_135052_a("gui.de.celMod.time", new Object[0])) {
            public int getTextColour(final boolean hovered, final boolean disabled) {
                return disabled ? -1872756736 : (hovered ? -1870594049 : -1872691360);
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return disabled ? -1878982912 : (hovering ? -1878982912 : -1878982657);
            }
        }.setColours(-1879048192, -1877929711, -1876811230)));
        this.manager.add((MGuiElementBase)(this.energyBar = new MGuiEnergyBar((IModularGui)this, this.field_147003_i + 9, this.field_147009_r + 102, this.field_146999_f - 18, 14).setEnergy(this.tile.getEnergyStored(EnumFacing.UP), this.tile.getMaxEnergyStored(EnumFacing.UP)).setHorizontal(true)), 4);
        this.manager.add((MGuiElementBase)new MGuiBorderedRect((IModularGui)this, this.field_147003_i + 2, this.field_147009_r - 1, this.field_146999_f - 4, this.field_147000_g - 102).setFillColour(1073741824).setBorderColour(-1879048192));
        int i = 26;
        this.weatherControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "STOP_RAIN", this.field_147003_i + 4, this.field_147009_r + i, this.field_146999_f - 8, 14, I18n.func_135052_a("gui.de.celMod.stopRain", new Object[0])));
        final List<MGuiElementBase> weatherControls = this.weatherControls;
        final String s = "START_RAIN";
        final int n = this.field_147003_i + 4;
        final int field_147009_r = this.field_147009_r;
        i += 22;
        weatherControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, s, n, field_147009_r + i, this.field_146999_f - 8, 14, I18n.func_135052_a("gui.de.celMod.startRain", new Object[0])));
        final List<MGuiElementBase> weatherControls2 = this.weatherControls;
        final String s2 = "START_STORM";
        final int n2 = this.field_147003_i + 4;
        final int field_147009_r2 = this.field_147009_r;
        i += 22;
        weatherControls2.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, s2, n2, field_147009_r2 + i, this.field_146999_f - 8, 14, I18n.func_135052_a("gui.de.celMod.startStorm", new Object[0])));
        i = 20;
        this.sunControls.add((MGuiElementBase)new MGuiLabel((IModularGui)this, this.field_147003_i, this.field_147009_r + i, this.field_146999_f, 12, I18n.func_135052_a("gui.de.celMod.skipTo", new Object[0])));
        i += 12;
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "SUN_RISE", this.field_147003_i + 4, this.field_147009_r + i, this.field_146999_f / 3 - 4, 14, I18n.func_135052_a("gui.de.celMod.sunRise", new Object[0])));
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "MID_DAY", this.field_147003_i + 4 + this.field_146999_f / 3 - 2, this.field_147009_r + i, this.field_146999_f / 3 - 4, 14, I18n.func_135052_a("gui.de.celMod.midDay", new Object[0])));
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "SUN_SET", this.field_147003_i + 4 + this.field_146999_f / 3 * 2 - 4, this.field_147009_r + i, this.field_146999_f / 3 - 4, 14, I18n.func_135052_a("gui.de.celMod.sunSet", new Object[0])));
        i += 20;
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "MOON_RISE", this.field_147003_i + 4, this.field_147009_r + i, this.field_146999_f / 3 - 4, 14, I18n.func_135052_a("gui.de.celMod.moonRise", new Object[0])));
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "MIDNIGHT", this.field_147003_i + 4 + this.field_146999_f / 3 - 2, this.field_147009_r + i, this.field_146999_f / 3 - 4, 14, I18n.func_135052_a("gui.de.celMod.midnight", new Object[0])));
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "MOON_SET", this.field_147003_i + 4 + this.field_146999_f / 3 * 2 - 4, this.field_147009_r + i, this.field_146999_f / 3 - 4, 14, I18n.func_135052_a("gui.de.celMod.moonSet", new Object[0])));
        i += 20;
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "SKIP_24", this.field_147003_i + 4, this.field_147009_r + i, this.field_146999_f / 2 - 5, 14, I18n.func_135052_a("gui.de.celMod.skip24", new Object[0])));
        this.sunControls.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "STOP", this.field_147003_i + 1 + this.field_146999_f / 2, this.field_147009_r + i, this.field_146999_f / 2 - 5, 14, I18n.func_135052_a("gui.de.celMod.stop", new Object[0])));
        this.updateControls();
        this.manager.add((MGuiElementBase)(this.rsBackGround = new MGuiBorderedRect((IModularGui)this, this.field_147003_i + this.field_146999_f, this.field_147009_r + 97, 18, 18).setBorderColour(-11513776)));
        this.rsBackGround.addChild((MGuiElementBase)new MGuiStackIcon((IModularGui)this, this.rsBackGround.xPos, this.rsBackGround.yPos, this.rsBackGround.xSize, this.rsBackGround.ySize, new StackReference("redstone")).setToolTip(false));
        this.manager.add((MGuiElementBase)new MGuiButtonSolid((IModularGui)this, "TOGGLE_RS_PANEL", this.rsBackGround.xPos, this.rsBackGround.yPos, this.rsBackGround.xSize, this.rsBackGround.ySize, "").setColours(0, 0, 0).setToolTip(new String[] { I18n.func_135052_a("generic.configureRedstone.txt", new Object[0]) }).setToolTipDelay(2));
        final ModuleBuilder.RawColumns builder = new ModuleBuilder.RawColumns(this.rsBackGround.xPos, this.rsBackGround.yPos + 18, 3, 18, 3);
        for (int b = 0; b < this.rsControlButtons.length; ++b) {
            builder.add(this.rsControlButtons[b] = (MGuiElementBase)new MGuiBackground((IModularGui)this, 1, 1, 36, 40 + b * 18, 18, 18, "draconicevolution:textures/gui/widgets.png"));
            this.rsControlButtons[b].addChild(new MGuiButtonSolid(this, b, this.rsControlButtons[b].xPos - 1, this.rsControlButtons[b].yPos - 1, 20, 20, "") {
                public int getBorderColour(final boolean hovering, final boolean disabled) {
                    return disabled ? -1048576 : (hovering ? -9408400 : -11513776);
                }
            }.setColours(0, -11513776, -9408400).setToolTip(new String[] { I18n.func_135052_a("gui.de.celMod.rs." + b, new Object[0]) }).addToGroup("RS_BUTTON"));
        }
        builder.finish(this.manager, 0);
        this.manager.initElements();
    }
    
    private void updateControls() {
        if (this.tile.WEATHER_MODE.value) {
            for (final MGuiElementBase elementBase : this.sunControls) {
                this.manager.remove(elementBase);
            }
            for (final MGuiElementBase elementBase : this.weatherControls) {
                if (!this.manager.getElements().contains(elementBase)) {
                    this.manager.add(elementBase);
                }
            }
            this.sunMode.disabled = false;
            this.weatherMode.disabled = true;
        }
        else {
            for (final MGuiElementBase elementBase : this.sunControls) {
                if (!this.manager.getElements().contains(elementBase)) {
                    this.manager.add(elementBase);
                }
            }
            for (final MGuiElementBase elementBase : this.weatherControls) {
                this.manager.remove(elementBase);
            }
            this.sunMode.disabled = true;
            this.weatherMode.disabled = false;
        }
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton) {
            if (((MGuiButton)eventElement).buttonName.equals("TOGGLE_RS_PANEL")) {
                this.rsTabEnabled = !this.rsTabEnabled;
            }
            else if (eventElement.isInGroup("RS_BUTTON")) {
                this.tile.sendPacketToServer(output -> output.writeInt(((MGuiButton)eventElement).buttonId), 1);
            }
            else {
                this.tile.sendPacketToServer(output -> output.writeString(((MGuiButton)eventElement).buttonName), 0);
            }
        }
    }
    
    public void func_73876_c() {
        this.energyBar.setEnergy(this.tile.energySync.value);
        final int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        final int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        for (final MGuiElementBase element : this.manager.getElements()) {
            if (element instanceof MGuiButton && (element.isMouseOver(mouseX, mouseY) || ((element == this.sunMode || element == this.weatherMode) && ((MGuiButton)element).disabled))) {
                final GuiParticle particle = new GuiParticle((World)this.field_146297_k.field_71441_e, element.xPos + 4 + this.field_146297_k.field_71441_e.field_73012_v.nextInt(element.xSize - 8), element.yPos + element.ySize / 2);
                particle.setScale(0.1f);
                particle.setRBGColorF(1.0f, 1.0f, 1.0f);
                this.effectRenderer.addEffect((GuiEffect)particle);
            }
        }
        this.updateControls();
        this.effectRenderer.addEffect((GuiEffect)new GuiParticle((World)this.field_146297_k.field_71441_e, this.field_147003_i + this.field_146999_f / 2, this.field_147009_r + 6));
        if (this.rsTabEnabled && this.rsTabAnim < 1.0) {
            this.rsTabAnim += 0.2;
        }
        else if (!this.rsTabEnabled && this.rsTabAnim > 0.0) {
            this.rsTabAnim -= 0.2;
        }
        if (this.rsTabAnim > 1.0) {
            this.rsTabAnim = 1.0;
        }
        else if (this.rsTabAnim < 0.0) {
            this.rsTabAnim = 0.0;
        }
        this.rsBackGround.xSize = 18 + (int)(this.rsTabAnim * 48.0);
        this.rsBackGround.ySize = 18 + (int)(this.rsTabAnim * 84.0);
        this.animRect = new Rectangle(this.rsBackGround.xPos, this.rsBackGround.yPos, this.rsBackGround.xSize, this.rsBackGround.ySize);
        for (final MGuiElementBase elementBase : this.rsControlButtons) {
            if (elementBase != null) {
                elementBase.setEnabled(elementBase.xPos < this.animRect.x + this.animRect.width - 18 && elementBase.yPos < this.animRect.y + this.animRect.height - 18);
                final MGuiElementBase e;
                if (elementBase.childElements.size() > 0 && (e = elementBase.childElements.get(0)) instanceof MGuiButton) {
                    ((MGuiButton)e).disabled = (this.tile.rsMode.value == ((MGuiButton)e).buttonId);
                }
            }
        }
        super.func_73876_c();
    }
    
    public List<Rectangle> getGuiExtraAreas() {
        final List<Rectangle> list = new ArrayList<Rectangle>();
        list.add(this.animRect);
        return list;
    }
    
    private class GuiParticle extends GuiEffect
    {
        protected GuiParticle(final World world, final double posX, final double posY) {
            super(world, posX, posY);
            final float speed = 5.0f;
            this.motionX = (-0.5f + this.rand.nextFloat()) * speed;
            this.motionY = (-0.5f + this.rand.nextFloat()) * speed / 4.0f;
            this.particleMaxAge = 10 + this.rand.nextInt(10);
            this.particleScale = 0.5f;
            this.particleTextureIndexX = 0;
            this.particleTextureIndexY = 1;
            this.particleRed = 0.0f;
        }
        
        public GuiEffect setScale(final float scale) {
            final float speed = 5.0f * scale;
            this.motionX = (-0.5f + this.rand.nextFloat()) * speed;
            this.motionY = (-0.5f + this.rand.nextFloat()) * speed;
            return super.setScale(scale);
        }
        
        public void onUpdate() {
            super.onUpdate();
            this.particleTextureIndexX = this.rand.nextInt(5);
            final int ttd = this.particleMaxAge - this.particleAge;
            if (ttd < 10) {
                this.particleScale = ttd / 10.0f;
            }
            if (ttd == 1) {
                this.particleScale = 0.5f;
                this.setExpired();
            }
        }
        
        public void renderParticle(final float partialTicks) {
            if (this.particleAge == 0) {
                return;
            }
            super.renderParticle(partialTicks);
        }
    }
}
