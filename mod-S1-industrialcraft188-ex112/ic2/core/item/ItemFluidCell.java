// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.IFluidHandler;
import ic2.core.util.StackUtil;
import net.minecraftforge.fluids.FluidUtil;
import java.util.Iterator;
import net.minecraft.item.Item;
import ic2.core.IC2;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fluids.Fluid;
import ic2.core.util.LiquidUtil;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.DispenseFluidContainer;
import net.minecraft.block.BlockDispenser;
import ic2.core.ref.ItemName;

public class ItemFluidCell extends ItemIC2FluidContainer
{
    public ItemFluidCell() {
        super(ItemName.fluid_cell, 1000);
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)DispenseFluidContainer.getInstance());
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, final EnumFacing side, final float xOffset, final float yOffset, final float zOffset) {
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        if (this.interactWithTank(player, hand, world, pos, side)) {
            player.field_71069_bz.func_75142_b();
            return EnumActionResult.SUCCESS;
        }
        final RayTraceResult position = this.func_77621_a(world, player, true);
        if (position == null) {
            return EnumActionResult.FAIL;
        }
        if (position.field_72313_a == RayTraceResult.Type.BLOCK) {
            pos = position.func_178782_a();
            if (!world.canMineBlockBody(player, pos)) {
                return EnumActionResult.FAIL;
            }
            if (!player.func_175151_a(pos, position.field_178784_b, player.func_184586_b(hand))) {
                return EnumActionResult.FAIL;
            }
            if (LiquidUtil.drainBlockToContainer(world, pos, player, hand) || LiquidUtil.fillBlockFromContainer(world, pos, player, hand) || LiquidUtil.fillBlockFromContainer(world, pos.func_177972_a(side), player, hand)) {
                player.field_71069_bz.func_75142_b();
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.FAIL;
    }
    
    @Override
    public boolean canfill(final Fluid fluid) {
        return true;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (!this.func_194125_a(tab) || IC2.version.isClassic()) {
            return;
        }
        final ItemStack emptyStack = new ItemStack((Item)this);
        subItems.add((Object)emptyStack);
        for (final Fluid fluid : LiquidUtil.getAllFluids()) {
            if (fluid == null) {
                continue;
            }
            final ItemStack stack = this.getItemStack(fluid);
            if (stack == null) {
                continue;
            }
            subItems.add((Object)stack);
        }
    }
    
    private boolean interactWithTank(final EntityPlayer player, final EnumHand hand, final World world, final BlockPos pos, final EnumFacing side) {
        assert !world.field_72995_K;
        final IFluidHandler tileHandler = FluidUtil.getFluidHandler(world, pos, side);
        if (tileHandler == null) {
            return false;
        }
        ItemStack stack = StackUtil.get(player, hand);
        final boolean single = StackUtil.getSize(stack) == 1;
        if (!single) {
            stack = StackUtil.copyWithSize(stack, 1);
        }
        boolean changeMade = false;
        do {
            final IFluidHandlerItem itemHandler = FluidUtil.getFluidHandler(StackUtil.copy(stack));
            assert itemHandler != null;
            if (FluidUtil.tryFluidTransfer(tileHandler, (IFluidHandler)itemHandler, Integer.MAX_VALUE, true) == null) {
                break;
            }
            if (single) {
                StackUtil.set(player, hand, itemHandler.getContainer());
                return true;
            }
            StackUtil.consumeOrError(player, hand, 1);
            StackUtil.storeInventoryItem(itemHandler.getContainer(), player, false);
            changeMade = true;
        } while (!StackUtil.isEmpty(player, hand));
        return changeMade;
    }
}
