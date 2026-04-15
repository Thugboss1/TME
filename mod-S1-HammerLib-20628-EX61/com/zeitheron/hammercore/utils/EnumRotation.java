// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.IStringSerializable;

public enum EnumRotation implements IStringSerializable
{
    SOUTH, 
    NORTH, 
    EAST, 
    WEST;
    
    public static final PropertyEnum<EnumFacing> EFACING;
    public static final PropertyEnum<EnumRotation> FACING;
    public static final PropertyEnum<EnumRotation> ROTATION;
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    static {
        EFACING = PropertyEnum.func_177709_a("facing", (Class)EnumFacing.class);
        FACING = PropertyEnum.func_177709_a("facing", (Class)EnumRotation.class);
        ROTATION = PropertyEnum.func_177709_a("rotation", (Class)EnumRotation.class);
    }
}
