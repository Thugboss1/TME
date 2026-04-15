// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import com.google.common.collect.ImmutableMap;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.block.state.IBlockState;
import java.util.Map;

public class LensWeight extends Lens
{
    private static final Map<IBlockState, IBlockState> TECHNICAL_BLOCK_REMAP;
    
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        if (!entity.field_70170_p.field_72995_K && !burst.isFake() && pos.func_178782_a() != null) {
            final int harvestLevel = ConfigHandler.harvestLevelWeight;
            final BlockPos bPos = pos.func_178782_a();
            final Block block = entity.field_70170_p.func_180495_p(bPos).func_177230_c();
            IBlockState state = entity.field_70170_p.func_180495_p(bPos);
            final int neededHarvestLevel = block.getHarvestLevel(state);
            if (entity.field_70170_p.func_175623_d(bPos.func_177977_b()) && state.func_185887_b(entity.field_70170_p, bPos) != -1.0f && neededHarvestLevel <= harvestLevel && entity.field_70170_p.func_175625_s(bPos) == null && block.canSilkHarvest(entity.field_70170_p, bPos, state, (EntityPlayer)null)) {
                state = LensWeight.TECHNICAL_BLOCK_REMAP.getOrDefault(state, state);
                final EntityFallingBlock falling = new EntityFallingBlock(entity.field_70170_p, bPos.func_177958_n() + 0.5, (double)bPos.func_177956_o(), bPos.func_177952_p() + 0.5, state);
                falling.field_145812_b = 1;
                entity.field_70170_p.func_175698_g(bPos);
                ((WorldServer)entity.field_70170_p).func_175739_a(EnumParticleTypes.FALLING_DUST, bPos.func_177958_n() + 0.5, bPos.func_177956_o() + 0.5, bPos.func_177952_p() + 0.5, 10, 0.45, 0.45, 0.45, 5.0, new int[] { Block.func_176210_f(state) });
                entity.field_70170_p.func_72838_d((Entity)falling);
            }
        }
        return dead;
    }
    
    static {
        TECHNICAL_BLOCK_REMAP = (Map)ImmutableMap.of((Object)Blocks.field_150439_ay.func_176223_P(), (Object)Blocks.field_150450_ax.func_176223_P(), (Object)Blocks.field_150374_bv.func_176223_P(), (Object)Blocks.field_150379_bu.func_176223_P());
    }
}
