// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.minecraft.util.IStringSerializable;

public enum EnumTypeVoltage implements IStringSerializable
{
    LowVoltage(0, 1, "lv"), 
    MediumVoltage(1, 2, "mv"), 
    HighVoltage(2, 3, "hv"), 
    ExtremeVoltage(3, 4, "ev"), 
    IndustrialVoltage(4, 5, "iv");
    
    private int meta;
    private int tier;
    private String name;
    
    private EnumTypeVoltage(final int meta, final int tier, final String name) {
        this.meta = meta;
        this.tier = tier;
        this.name = name;
    }
    
    public int getMeta() {
        return this.meta;
    }
    
    public int getTier() {
        return this.tier;
    }
    
    public String func_176610_l() {
        return this.name;
    }
}
