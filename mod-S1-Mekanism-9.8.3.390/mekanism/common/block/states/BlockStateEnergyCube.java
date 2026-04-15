// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.block.Block;
import mekanism.common.block.BlockEnergyCube;
import mekanism.common.tier.EnergyCubeTier;
import net.minecraft.block.properties.PropertyEnum;

public class BlockStateEnergyCube extends BlockStateFacing
{
    public static final PropertyEnum<EnergyCubeTier> typeProperty;
    
    public BlockStateEnergyCube(final BlockEnergyCube block) {
        super((Block)block, BlockStateEnergyCube.typeProperty);
    }
    
    static {
        typeProperty = PropertyEnum.func_177709_a("tier", (Class)EnergyCubeTier.class);
    }
}
