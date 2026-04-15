// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.TileManaFlame;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensLight extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        final BlockPos coords = burst.getBurstSourceBlockPos();
        if (!entity.field_70170_p.field_72995_K && pos.func_178782_a() != null && !coords.equals((Object)pos.func_178782_a()) && !burst.isFake() && !isManaBlock) {
            final BlockPos pos_ = pos.func_178782_a().func_177972_a(pos.field_178784_b);
            final Block blockAt = entity.field_70170_p.func_180495_p(pos.func_178782_a()).func_177230_c();
            final Block blockAt_ = entity.field_70170_p.func_180495_p(pos_).func_177230_c();
            if (blockAt == ModBlocks.manaFlame) {
                entity.field_70170_p.func_175656_a(pos.func_178782_a(), Blocks.field_150350_a.func_176223_P());
            }
            else if (blockAt_.isAir(entity.field_70170_p.func_180495_p(pos_), (IBlockAccess)entity.field_70170_p, pos_) || blockAt_.func_176200_f((IBlockAccess)entity.field_70170_p, pos_)) {
                entity.field_70170_p.func_175656_a(pos_, ModBlocks.manaFlame.func_176223_P());
                final TileEntity tile = entity.field_70170_p.func_175625_s(pos_);
                if (tile instanceof TileManaFlame) {
                    ((TileManaFlame)tile).setColor(burst.getColor());
                }
            }
        }
        return dead;
    }
}
