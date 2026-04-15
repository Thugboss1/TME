// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.block.Block;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.common.block.tile.TileIncensePlate;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensFire extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult rtr, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        final BlockPos coords = burst.getBurstSourceBlockPos();
        final BlockPos pos = rtr.func_178782_a();
        if (!entity.field_70170_p.field_72995_K && pos != null && !coords.equals((Object)pos) && !burst.isFake() && !isManaBlock) {
            final EnumFacing dir = rtr.field_178784_b;
            final BlockPos offPos = pos.func_177972_a(dir);
            final Block blockAt = entity.field_70170_p.func_180495_p(pos).func_177230_c();
            final Block blockAtOffset = entity.field_70170_p.func_180495_p(offPos).func_177230_c();
            if (blockAt == Blocks.field_150427_aO) {
                entity.field_70170_p.func_175656_a(pos, Blocks.field_150350_a.func_176223_P());
            }
            if (blockAtOffset == Blocks.field_150427_aO) {
                entity.field_70170_p.func_175656_a(offPos, Blocks.field_150350_a.func_176223_P());
            }
            else if (blockAt == ModBlocks.incensePlate) {
                final TileIncensePlate plate = (TileIncensePlate)entity.field_70170_p.func_175625_s(pos);
                plate.ignite();
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(plate);
            }
            else if (blockAtOffset.isAir(entity.field_70170_p.func_180495_p(offPos), (IBlockAccess)entity.field_70170_p, offPos)) {
                entity.field_70170_p.func_175656_a(offPos, Blocks.field_150480_ab.func_176223_P());
            }
        }
        return dead;
    }
}
