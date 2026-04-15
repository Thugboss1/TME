// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockBounding;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;

public class BlockStateBounding extends BlockStateContainer
{
    public static PropertyBool advancedProperty;
    
    public BlockStateBounding(final BlockBounding block) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateBounding.advancedProperty });
    }
    
    static {
        BlockStateBounding.advancedProperty = PropertyBool.func_177716_a("advanced");
    }
}
