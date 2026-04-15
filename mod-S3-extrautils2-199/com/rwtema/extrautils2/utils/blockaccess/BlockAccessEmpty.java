// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.blockaccess;

import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class BlockAccessEmpty extends CompatBlockAccess implements IBlockAccess
{
    public static final BlockAccessEmpty INSTANCE;
    
    public TileEntity func_175625_s(@Nonnull final BlockPos pos) {
        return null;
    }
    
    public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
        return 0;
    }
    
    @Nonnull
    public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
        return Blocks.field_150350_a.func_176223_P();
    }
    
    public boolean func_175623_d(@Nonnull final BlockPos pos) {
        final IBlockState state = this.func_180495_p(pos);
        return state.func_177230_c().isAir(state, (IBlockAccess)this, pos);
    }
    
    @Nonnull
    public Biome func_180494_b(@Nonnull final BlockPos pos) {
        return Biomes.field_76772_c;
    }
    
    @Override
    public boolean extendedLevelsInChunkCache() {
        return false;
    }
    
    public int func_175627_a(@Nonnull final BlockPos pos, @Nonnull final EnumFacing direction) {
        return 0;
    }
    
    @Nonnull
    public WorldType func_175624_G() {
        return WorldType.field_77137_b;
    }
    
    public boolean isSideSolid(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final boolean _default) {
        return this.func_180495_p(pos).isSideSolid((IBlockAccess)this, pos, side);
    }
    
    static {
        INSTANCE = new BlockAccessEmpty();
    }
}
