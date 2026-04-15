// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensPiston extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        final BlockPos coords = burst.getBurstSourceBlockPos();
        if (!entity.field_70170_p.field_72995_K && pos.func_178782_a() != null && !coords.equals((Object)pos.func_178782_a()) && !burst.isFake() && !isManaBlock) {
            final BlockPos pos_ = pos.func_178782_a().func_177972_a(pos.field_178784_b.func_176734_d());
            if (entity.field_70170_p.func_175623_d(pos_) || entity.field_70170_p.func_180495_p(pos_).func_177230_c().func_176200_f((IBlockAccess)entity.field_70170_p, pos_)) {
                final IBlockState state = entity.field_70170_p.func_180495_p(pos.func_178782_a());
                final TileEntity tile = entity.field_70170_p.func_175625_s(pos.func_178782_a());
                if (state.func_185905_o() == EnumPushReaction.NORMAL && state.func_177230_c() != Blocks.field_150343_Z && state.func_185887_b(entity.field_70170_p, pos_) >= 0.0f && tile == null) {
                    entity.field_70170_p.func_175655_b(pos.func_178782_a(), false);
                    entity.field_70170_p.func_180501_a(pos_, state, 3);
                }
            }
        }
        return dead;
    }
}
