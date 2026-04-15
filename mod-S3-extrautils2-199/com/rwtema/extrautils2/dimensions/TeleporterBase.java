// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions;

import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.tile.TileTeleporter;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.blocks.BlockTeleporter;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter;

public class TeleporterBase extends Teleporter
{
    protected final WorldServer field_85192_a;
    protected final int destDim;
    protected final int startDim;
    
    public TeleporterBase(final WorldServer world, final int destDim, final int startDim) {
        super(world);
        this.field_85192_a = world;
        this.destDim = destDim;
        this.startDim = startDim;
    }
    
    public void func_180266_a(@Nonnull final Entity entityIn, final float rotationYaw) {
        if (!this.func_180620_b(entityIn, rotationYaw)) {
            this.func_85188_a(entityIn);
            this.func_180620_b(entityIn, rotationYaw);
        }
    }
    
    public boolean func_180620_b(final Entity entityIn, final float rotationYaw) {
        double x = (int)Math.floor(entityIn.field_70165_t) + 0.5;
        double z = (int)Math.floor(entityIn.field_70161_v) + 0.5;
        if (this.destDim == -1) {
            x /= 8.0;
            z /= 8.0;
        }
        if (this.startDim == -1) {
            x *= 8.0;
            z *= 8.0;
        }
        final Chunk chunk = this.field_85192_a.func_175726_f(new BlockPos(x, 0.0, z));
        final int y = Math.min(chunk.func_76625_h() + 16, 255);
        boolean foundFree = this.field_85192_a.field_73011_w.func_76569_d();
        BlockPos nextBlock;
        for (BlockPos blockpos = new BlockPos(x, (double)y, z); blockpos.func_177956_o() >= 0; blockpos = nextBlock) {
            nextBlock = blockpos.func_177977_b();
            final IBlockState state = chunk.func_177435_g(nextBlock);
            if (state.func_185904_a().func_76230_c() || state.func_185904_a() == Material.field_151586_h) {
                if (foundFree) {
                    entityIn.func_70012_b(x, (double)blockpos.func_177956_o(), z, entityIn.field_70177_z, entityIn.field_70125_A);
                    return true;
                }
            }
            else {
                foundFree = true;
            }
        }
        entityIn.func_70012_b(x, (double)(this.field_85192_a.field_73011_w.func_76557_i() + 1), z, entityIn.field_70177_z, entityIn.field_70125_A);
        return false;
    }
    
    public boolean func_85188_a(final Entity entityIn) {
        return false;
    }
    
    @Nullable
    public BlockPos findTeleporterDest(@Nonnull final BlockPos pos, @Nullable final BlockTeleporter.Type type) {
        BlockPos closest = null;
        double minDist = 0.0;
        for (int x = pos.func_177958_n() - 8 >> 4; x <= pos.func_177958_n() + 8 >> 4; ++x) {
            for (int z = pos.func_177952_p() - 8 >> 4; z <= pos.func_177952_p() + 8 >> 4; ++z) {
                final Chunk chunk = this.field_85192_a.func_72964_e(x, z);
                for (final Map.Entry<BlockPos, TileEntity> entry : chunk.func_177434_r().entrySet()) {
                    final TileEntity tileEntity = entry.getValue();
                    if (tileEntity instanceof TileTeleporter) {
                        final BlockPos key = entry.getKey();
                        if (type != null) {
                            final IBlockState state = this.field_85192_a.func_180495_p(key);
                            if (state.func_177230_c() != XU2Entries.teleporter.value) {
                                continue;
                            }
                            if (state.func_177229_b((IProperty)BlockTeleporter.property_type) != type) {
                                continue;
                            }
                        }
                        if (key == null) {
                            continue;
                        }
                        final double dist = pos.func_177951_i((Vec3i)key);
                        if (closest != null && dist >= minDist) {
                            continue;
                        }
                        closest = key;
                        minDist = dist;
                    }
                }
            }
        }
        return closest;
    }
}
