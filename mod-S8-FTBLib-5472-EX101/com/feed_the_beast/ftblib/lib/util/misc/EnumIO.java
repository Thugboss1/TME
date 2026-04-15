// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.IStringSerializable;

public enum EnumIO implements IStringSerializable
{
    IO("io"), 
    IN("in"), 
    OUT("out"), 
    NONE("none");
    
    public static final NameMap<EnumIO> NAME_MAP;
    private final String name;
    
    private EnumIO(final String n) {
        this.name = n;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public Icon getIcon() {
        switch (this) {
            case IO: {
                return GuiIcons.INV_IO;
            }
            case IN: {
                return GuiIcons.INV_IN;
            }
            case OUT: {
                return GuiIcons.INV_OUT;
            }
            default: {
                return GuiIcons.INV_NONE;
            }
        }
    }
    
    public boolean canInsert() {
        return this == EnumIO.IO || this == EnumIO.IN;
    }
    
    public boolean canExtract() {
        return this == EnumIO.IO || this == EnumIO.OUT;
    }
    
    static {
        NAME_MAP = NameMap.createWithBaseTranslationKey(EnumIO.IO, "io_mode", values());
    }
}
