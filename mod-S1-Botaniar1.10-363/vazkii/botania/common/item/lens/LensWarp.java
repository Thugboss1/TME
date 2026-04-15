// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import vazkii.botania.api.mana.IManaReceiver;
import net.minecraft.block.Block;
import vazkii.botania.common.block.BlockPistonRelay;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensWarp extends Lens
{
    private static final String TAG_WARPED = "botania:warped";
    
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        if (burst.isFake() || pos.func_178782_a() == null) {
            return dead;
        }
        final Block block = entity.field_70170_p.func_180495_p(pos.func_178782_a()).func_177230_c();
        if (block == ModBlocks.pistonRelay) {
            final BlockPistonRelay.DimWithPos key = ((BlockPistonRelay)ModBlocks.pistonRelay).mappedPositions.get(new BlockPistonRelay.DimWithPos(entity.field_70170_p.field_73011_w.getDimension(), pos.func_178782_a()));
            if (key != null && key.dim == entity.field_70170_p.field_73011_w.getDimension()) {
                entity.func_70107_b(key.blockPos.func_177958_n() + 0.5, key.blockPos.func_177956_o() + 0.5, key.blockPos.func_177952_p() + 0.5);
                burst.setCollidedAt(key.blockPos);
                entity.getEntityData().func_74757_a("botania:warped", true);
                return false;
            }
        }
        return dead;
    }
    
    @Override
    public int getManaToTransfer(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack, final IManaReceiver receiver) {
        return entity.getEntityData().func_74767_n("botania:warped") ? 0 : burst.getMana();
    }
}
