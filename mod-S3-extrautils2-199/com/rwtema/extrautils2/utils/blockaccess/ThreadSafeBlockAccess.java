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
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Map;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import net.minecraft.world.IBlockAccess;

public class ThreadSafeBlockAccess extends CompatBlockAccess implements IBlockAccess
{
    public final Long2ObjectMap<Chunk> chunkMap;
    WorldServer world;
    
    public ThreadSafeBlockAccess(final WorldServer world) {
        this.world = world;
        this.chunkMap = (Long2ObjectMap<Chunk>)world.func_72863_F().field_73244_f;
    }
    
    public Chunk getChunk(final BlockPos pos) {
        final long p_76164_1_ = ChunkPos.func_77272_a(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
        return (Chunk)this.chunkMap.get(p_76164_1_);
    }
    
    public TileEntity func_175625_s(@Nonnull final BlockPos pos) {
        final Chunk chunk = this.getChunk(pos);
        if (chunk == null) {
            return null;
        }
        final Map<BlockPos, TileEntity> map = chunk.func_177434_r();
        final TileEntity tileEntity = map.get(pos);
        if (tileEntity == null || tileEntity.func_145837_r() || !pos.equals((Object)tileEntity.func_174877_v())) {
            return null;
        }
        return tileEntity;
    }
    
    @SideOnly(Side.CLIENT)
    public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
        return 0;
    }
    
    @Nonnull
    public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
        final Chunk chunk = this.getChunk(pos);
        if (chunk == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        return chunk.func_177435_g(pos);
    }
    
    public boolean func_175623_d(@Nonnull final BlockPos pos) {
        final IBlockState state = this.func_180495_p(pos);
        return state.func_177230_c().isAir(state, (IBlockAccess)this, pos);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public Biome func_180494_b(@Nonnull final BlockPos pos) {
        return Biomes.field_76767_f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean extendedLevelsInChunkCache() {
        return false;
    }
    
    public int func_175627_a(@Nonnull final BlockPos pos, @Nonnull final EnumFacing direction) {
        final IBlockState iblockstate = this.func_180495_p(pos);
        return iblockstate.func_177230_c().func_176211_b(iblockstate, (IBlockAccess)this, pos, direction);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public WorldType func_175624_G() {
        return this.world.func_175624_G();
    }
    
    public boolean isSideSolid(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final boolean _default) {
        final Chunk chunk = this.getChunk(pos);
        if (chunk == null || chunk.func_76621_g()) {
            return _default;
        }
        return this.func_180495_p(pos).isSideSolid((IBlockAccess)this, pos, side);
    }
}
