// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.BlockShulkerBox;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import vazkii.botania.api.mana.IManaBlock;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.init.Blocks;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensMine extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult rtr, final boolean isManaBlock, boolean dead, final ItemStack stack) {
        final World world = entity.field_70170_p;
        final BlockPos collidePos = rtr.func_178782_a();
        if (world.field_72995_K || collidePos == null) {
            return false;
        }
        final IBlockState state = world.func_180495_p(collidePos);
        final Block block = state.func_177230_c();
        final ItemStack composite = ((ItemLens)ModItems.lens).getCompositeLens(stack);
        final boolean warp = composite != null && composite.func_77973_b() == ModItems.lens && composite.func_77952_i() == 18;
        if (warp && (block == ModBlocks.pistonRelay || block == Blocks.field_150331_J || block == Blocks.field_180384_M || block == Blocks.field_150332_K)) {
            return false;
        }
        final int harvestLevel = ConfigHandler.harvestLevelBore;
        final TileEntity tile = world.func_175625_s(collidePos);
        final float hardness = state.func_185887_b(world, collidePos);
        final int neededHarvestLevel = block.getHarvestLevel(state);
        final int mana = burst.getMana();
        final BlockPos source = burst.getBurstSourceBlockPos();
        if (!source.equals((Object)rtr.func_178782_a()) && !(tile instanceof IManaBlock) && neededHarvestLevel <= harvestLevel && hardness != -1.0f && hardness < 50.0f && (burst.isFake() || mana >= 24)) {
            if (!burst.hasAlreadyCollidedAt(collidePos) && !burst.isFake()) {
                final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                block.getDrops((NonNullList)items, (IBlockAccess)world, collidePos, world.func_180495_p(collidePos), 0);
                final float chance = ForgeEventFactory.fireBlockHarvesting((List)items, world, collidePos, state, 0, 1.0f, false, (EntityPlayer)null);
                world.func_175698_g(collidePos);
                if (ConfigHandler.blockBreakParticles) {
                    world.func_175718_b(2001, collidePos, Block.func_176210_f(state));
                }
                final boolean offBounds = source.func_177956_o() < 0;
                final boolean doWarp = warp && !offBounds;
                final BlockPos dropCoord = doWarp ? source : collidePos;
                for (final ItemStack stack_ : items) {
                    if (block instanceof BlockShulkerBox && Block.func_149634_a(stack_.func_77973_b()) instanceof BlockShulkerBox) {
                        continue;
                    }
                    if (world.field_73012_v.nextFloat() > chance) {
                        continue;
                    }
                    Block.func_180635_a(world, dropCoord, stack_);
                }
                burst.setMana(mana - 24);
            }
            dead = false;
        }
        return dead;
    }
}
