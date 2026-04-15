// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

public final class StackUtils
{
    public static boolean equalsWildcard(final ItemStack wild, final ItemStack check) {
        return (wild.func_190926_b() && check.func_190926_b()) || (wild.func_77973_b() == check.func_77973_b() && (wild.func_77952_i() == 32767 || check.func_77952_i() == 32767 || wild.func_77952_i() == check.func_77952_i()));
    }
    
    public static boolean equalsWildcardWithNBT(final ItemStack wild, final ItemStack check) {
        final boolean wildcard = equalsWildcard(wild, check);
        if (wild.func_190926_b() || check.func_190926_b()) {
            return wildcard;
        }
        return wildcard && !(wild.func_77942_o() ? (wild.func_77978_p() != check.func_77978_p() && !wild.func_77978_p().equals((Object)check.func_77978_p())) : check.func_77942_o());
    }
    
    public static ItemStack subtract(final ItemStack stack1, final ItemStack stack2) {
        if (stack1.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (stack2.func_190926_b()) {
            return stack1;
        }
        return size(stack1, stack1.func_190916_E() - stack2.func_190916_E());
    }
    
    public static ItemStack size(final ItemStack stack, final int size) {
        if (size <= 0 || stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack ret = stack.func_77946_l();
        ret.func_190920_e(size);
        return ret;
    }
    
    public static List<ItemStack> getMergeRejects(final NonNullList<ItemStack> orig, final NonNullList<ItemStack> toAdd) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        for (int i = 0; i < toAdd.size(); ++i) {
            if (!((ItemStack)toAdd.get(i)).func_190926_b()) {
                final ItemStack reject = getMergeReject((ItemStack)orig.get(i), (ItemStack)toAdd.get(i));
                if (!reject.func_190926_b()) {
                    ret.add(reject);
                }
            }
        }
        return ret;
    }
    
    public static void merge(final NonNullList<ItemStack> orig, final NonNullList<ItemStack> toAdd) {
        for (int i = 0; i < toAdd.size(); ++i) {
            if (!((ItemStack)toAdd.get(i)).func_190926_b()) {
                orig.set(i, (Object)merge((ItemStack)orig.get(i), (ItemStack)toAdd.get(i)));
            }
        }
    }
    
    private static ItemStack merge(final ItemStack orig, final ItemStack toAdd) {
        if (orig.func_190926_b()) {
            return toAdd;
        }
        if (toAdd.func_190926_b() || !ItemHandlerHelper.canItemStacksStack(orig, toAdd)) {
            return orig;
        }
        return size(orig, Math.min(orig.func_77976_d(), orig.func_190916_E() + toAdd.func_190916_E()));
    }
    
    private static ItemStack getMergeReject(final ItemStack orig, final ItemStack toAdd) {
        if (orig.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (toAdd.func_190926_b() || !ItemHandlerHelper.canItemStacksStack(orig, toAdd)) {
            return orig;
        }
        final int newSize = orig.func_190916_E() + toAdd.func_190916_E();
        if (newSize > orig.func_77976_d()) {
            return size(orig, newSize - orig.func_77976_d());
        }
        return size(orig, newSize);
    }
    
    public static int hashItemStack(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return -1;
        }
        final ResourceLocation registryName = stack.func_77973_b().getRegistryName();
        final int nameHash = (registryName == null) ? 0 : registryName.hashCode();
        return nameHash << 8 | stack.func_77960_j();
    }
    
    @Nonnull
    public static IBlockState getStateForPlacement(final ItemStack stack, final World world, final BlockPos pos, final EntityPlayer player) {
        final Block blockFromItem = Block.func_149634_a(stack.func_77973_b());
        return blockFromItem.getStateForPlacement(world, pos, EnumFacing.UP, 0.0f, 0.0f, 0.0f, stack.func_77960_j(), (EntityLivingBase)player, EnumHand.MAIN_HAND);
    }
}
