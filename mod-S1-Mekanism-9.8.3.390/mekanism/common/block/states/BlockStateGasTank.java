// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.block.Block;
import mekanism.common.block.BlockGasTank;
import mekanism.common.tier.GasTankTier;
import net.minecraft.block.properties.PropertyEnum;

public class BlockStateGasTank extends BlockStateFacing
{
    public static final PropertyEnum<GasTankTier> typeProperty;
    
    public BlockStateGasTank(final BlockGasTank block) {
        super((Block)block, BlockStateGasTank.typeProperty);
    }
    
    static {
        typeProperty = PropertyEnum.func_177709_a("tier", (Class)GasTankTier.class);
    }
}
