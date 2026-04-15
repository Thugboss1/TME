// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyBool;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public class BlockPeacefulTable extends XUBlockStatic
{
    public static final PropertyEnumSimple<Type> TYPE;
    public static final PropertyBool ACTIVE;
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        return null;
    }
    
    static {
        TYPE = new PropertyEnumSimple<Type>(Type.class);
        ACTIVE = PropertyBool.func_177716_a("activated");
    }
    
    private enum Type
    {
        LEG, 
        TOP, 
        CONTROLLER;
    }
}
