// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly.utils;

import java.util.Iterator;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraft.item.ItemBucket;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import hellfirepvp.modularmachinery.common.block.BlockController;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class StackUtils
{
    public static boolean isNotEmpty(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() != Items.field_151117_aB;
    }
    
    public static boolean isStackFilter(final ItemStack stack) {
        return isNotEmpty(stack) && !(Block.func_149634_a(stack.func_77973_b()) instanceof BlockController);
    }
    
    public static ItemStack getStackFromBlockState(final IBlockState state) {
        final Block block = state.func_177230_c();
        if (block instanceof BlockFluidBase) {
            return FluidUtil.getFilledBucket(new FluidStack(((BlockFluidBase)block).getFluid(), 1000));
        }
        if (block instanceof BlockLiquid) {
            final Material m = state.func_185904_a();
            if (m == Material.field_151587_i) {
                return new ItemStack(Items.field_151129_at);
            }
            if (m == Material.field_151586_h) {
                return new ItemStack(Items.field_151131_as);
            }
        }
        return new ItemStack(Item.func_150898_a(block), 1, block.func_180651_a(state));
    }
    
    public static ItemStack hasStacks(final List<ItemStack> inputStacks, final List<ItemStack> outputStacks, final boolean isRemove) {
        return outputStacks.stream().filter(stack -> isNotEmpty(hasStack(stack, inputStacks, isRemove))).findFirst().orElse(ItemStack.field_190927_a);
    }
    
    public static int getIndex(final List<ItemStack> stacks, final ItemStack stack) {
        for (int i = 0; i < stacks.size(); ++i) {
            if (stacks.get(i).func_77969_a(stack)) {
                return i;
            }
        }
        return -1;
    }
    
    public static ItemStack hasStack(final ItemStack stack, final List<ItemStack> stacks, final boolean isRemove) {
        for (final ItemStack stackInSlot : stacks) {
            final ItemStack copy = stackInSlot.func_77946_l();
            if (stackInSlot.func_190926_b()) {
                continue;
            }
            if (FluidUtils.areFluidHandler(stack, stackInSlot)) {
                if (!FluidUtils.equalsFluidFromStack(stackInSlot, stack)) {
                    continue;
                }
                if (stackInSlot.func_77973_b() instanceof ItemBucket || stackInSlot.func_77973_b() instanceof UniversalBucket) {
                    if (isRemove) {
                        stackInSlot.func_190918_g(stack.func_190916_E());
                    }
                    return copy;
                }
                return ItemStack.field_190927_a;
            }
            else {
                if (stackInSlot.func_77969_a(stack) && stackInSlot.func_190916_E() >= stack.func_190916_E()) {
                    if (isRemove) {
                        stackInSlot.func_190918_g(stack.func_190916_E());
                    }
                    return copy;
                }
                continue;
            }
        }
        return ItemStack.field_190927_a;
    }
}
