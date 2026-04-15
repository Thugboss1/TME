// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.block;

import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;

public class ThrEngProps
{
    public static final PropertyBool ACTIVE;
    public static final IProperty<EnumFacing> ROTATION;
    
    static {
        ACTIVE = PropertyBool.func_177716_a("active");
        ROTATION = (IProperty)PropertyEnum.func_177706_a("rotation", (Class)EnumFacing.class, (Enum[])EnumFacing.field_176754_o);
    }
}
