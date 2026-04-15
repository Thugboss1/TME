// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;
import com.rwtema.extrautils2.power.IPower;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.blocks.BlockPassiveGenerator;
import com.rwtema.extrautils2.power.IPowerSubType;

public class TilePassiveGenerator extends TilePower implements IPowerSubType
{
    @Override
    public float getPower() {
        final BlockPassiveGenerator.GeneratorType value = (BlockPassiveGenerator.GeneratorType)this.getBlockState().func_177229_b((IProperty)BlockPassiveGenerator.GENERATOR_TYPE);
        return -value.getPowerLevel(this, this.field_145850_b);
    }
    
    @Override
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
        PowerManager.instance.markDirty(this);
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    @Override
    public IWorldPowerMultiplier getMultiplier() {
        return (IWorldPowerMultiplier)this.getBlockState().func_177229_b((IProperty)BlockPassiveGenerator.GENERATOR_TYPE);
    }
    
    @Override
    public Collection<ResourceLocation> getTypes() {
        return ((BlockPassiveGenerator.GeneratorType)this.getBlockState().func_177229_b((IProperty)BlockPassiveGenerator.GENERATOR_TYPE)).types;
    }
}
