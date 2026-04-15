// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.block.Block;
import mekanism.common.block.property.PropertyColor;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockGlowPanel;
import net.minecraftforge.common.property.ExtendedBlockState;

public class BlockStateGlowPanel extends ExtendedBlockState
{
    public BlockStateGlowPanel(final BlockGlowPanel block) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty }, new IUnlistedProperty[] { (IUnlistedProperty)PropertyColor.INSTANCE });
    }
}
