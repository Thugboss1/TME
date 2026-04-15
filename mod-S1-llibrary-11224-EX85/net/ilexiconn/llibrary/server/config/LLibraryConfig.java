// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.config;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.File;
import net.ilexiconn.llibrary.LLibrary;
import net.ilexiconn.llibrary.server.nbt.NBTHandler;
import java.awt.Color;
import net.ilexiconn.llibrary.server.nbt.NBTMutatorProperty;
import net.ilexiconn.llibrary.client.gui.element.color.ColorMode;
import net.ilexiconn.llibrary.server.nbt.NBTProperty;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class LLibraryConfig implements INBTSerializable<NBTTagCompound>
{
    @NBTProperty
    private int accentColor;
    @NBTMutatorProperty(type = String.class)
    private ColorMode colorMode;
    @NBTProperty
    private boolean patreonEffects;
    @NBTProperty
    private boolean versionCheck;
    @NBTProperty
    private boolean tabsAlwaysVisible;
    @NBTProperty
    private boolean tabsLeftSide;
    
    public LLibraryConfig() {
        this.accentColor = -16547192;
        this.colorMode = ColorMode.LIGHT;
        this.patreonEffects = true;
        this.versionCheck = false;
        this.tabsAlwaysVisible = false;
        this.tabsLeftSide = true;
    }
    
    public int getPrimaryColor() {
        return this.colorMode.getPrimaryColor();
    }
    
    public int getSecondaryColor() {
        return this.colorMode.getSecondaryColor();
    }
    
    public int getTertiaryColor() {
        return this.colorMode.getTertiaryColor();
    }
    
    public int getPrimarySubcolor() {
        return this.colorMode.getPrimarySubcolor();
    }
    
    public int getSecondarySubcolor() {
        return this.colorMode.getSecondarySubcolor();
    }
    
    public int getTextColor() {
        return this.colorMode.getTextColor();
    }
    
    public int getInvertedTextColor() {
        return this.colorMode.getInvertedTextColor();
    }
    
    public int getAccentColor() {
        return this.accentColor;
    }
    
    public void setAccentColor(final int accentColor) {
        this.accentColor = accentColor;
    }
    
    public int getDarkAccentColor() {
        final int r = this.accentColor >> 16 & 0xFF;
        final int g = this.accentColor >> 8 & 0xFF;
        final int b = this.accentColor & 0xFF;
        final float[] hsb = Color.RGBtoHSB(r, g, b, null);
        final Color newColor = Color.getHSBColor(hsb[0], hsb[1], hsb[2] * 0.85f);
        return newColor.getRGB() | 0xFF000000;
    }
    
    public String getColorMode() {
        return this.colorMode.getName();
    }
    
    public void setColorMode(final String colorMode) {
        this.colorMode = ColorMode.getColorMode(colorMode);
    }
    
    public boolean hasPatreonEffects() {
        return this.patreonEffects;
    }
    
    public void setPatreonEffects(final boolean patreonEffects) {
        this.patreonEffects = patreonEffects;
    }
    
    public boolean hasVersionCheck() {
        return this.versionCheck;
    }
    
    public void setVersionCheck(final boolean versionCheck) {
        this.versionCheck = versionCheck;
    }
    
    public boolean areTabsAlwaysVisible() {
        return this.tabsAlwaysVisible;
    }
    
    public void setTabsAlwaysVisible(final boolean tabsAlwaysVisible) {
        this.tabsAlwaysVisible = tabsAlwaysVisible;
    }
    
    public boolean areTabsLeftSide() {
        return this.tabsLeftSide;
    }
    
    public void setTabsLeftSide(final boolean tabsLeftSide) {
        this.tabsLeftSide = tabsLeftSide;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        NBTHandler.INSTANCE.saveNBTData(this, compound);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        NBTHandler.INSTANCE.loadNBTData(this, compound);
    }
    
    public void load() {
        if (!LLibrary.LLIBRARY_ROOT.exists()) {
            LLibrary.LLIBRARY_ROOT.mkdirs();
        }
        final File file = new File(LLibrary.LLIBRARY_ROOT, "config.dat");
        try {
            if (!file.exists() && file.createNewFile()) {
                this.save();
            }
            this.deserializeNBT(CompressedStreamTools.func_74797_a(file));
        }
        catch (final Exception e) {
            LLibrary.LOGGER.error("Failed to load config", (Throwable)e);
        }
    }
    
    public void save() {
        if (!LLibrary.LLIBRARY_ROOT.exists()) {
            LLibrary.LLIBRARY_ROOT.mkdirs();
        }
        final File file = new File(LLibrary.LLIBRARY_ROOT, "config.dat");
        try {
            CompressedStreamTools.func_74795_b(this.serializeNBT(), file);
        }
        catch (final Exception e) {
            LLibrary.LOGGER.error("Failed to save config", (Throwable)e);
        }
    }
}
