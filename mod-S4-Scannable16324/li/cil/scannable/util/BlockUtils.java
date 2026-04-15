// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.util;

import java.util.Collections;
import java.util.HashSet;
import net.minecraft.block.Block;
import li.cil.scannable.common.config.Settings;
import java.util.Objects;
import net.minecraft.item.Item;
import li.cil.scannable.common.Scannable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import java.util.Set;

public final class BlockUtils
{
    private static final Set<IBlockState> loggedWarningFor;
    
    public static ItemStack getItemStackFromState(final IBlockState state, @Nullable final World world) {
        final Block block = state.func_177230_c();
        try {
            final ItemStack stack = block.getPickBlock(state, (RayTraceResult)null, world, BlockPos.field_177992_a, (EntityPlayer)null);
            if (stack == null) {
                Scannable.getLog().warn("Some mod returns null from Block.getPickBlock, should return ItemStack.EMPTY at this point. Block in question: {}", (Object)block.toString());
                return ItemStack.field_190927_a;
            }
            return stack;
        }
        catch (final Throwable t) {
            try {
                final Item item = Item.func_150898_a(block);
                final int damage = block.func_180651_a(state);
                final ItemStack stack2 = new ItemStack(item, 1, damage);
                final int meta = item.getMetadata(stack2);
                if (Objects.equals(block.func_176203_a(meta), state)) {
                    return stack2;
                }
                throw new Exception("Block/Item implementation does not allow round-trip via Block.damageDropped/Item.getMetadata/Block.getStateFromMeta: " + block.toString() + ", " + item.toString());
            }
            catch (final Throwable t2) {
                if (Settings.logBlockDropLookupFailures && BlockUtils.loggedWarningFor.add(state)) {
                    Scannable.getLog().debug("Failed determining dropped block for " + state.toString() + " via getPickBlock, trying to resolve via meta.", t);
                    Scannable.getLog().debug("Failed determining dropped block for " + state.toString() + " via meta.", t2);
                }
                return ItemStack.field_190927_a;
            }
        }
    }
    
    private BlockUtils() {
    }
    
    static {
        loggedWarningFor = Collections.synchronizedSet(new HashSet<IBlockState>());
    }
}
