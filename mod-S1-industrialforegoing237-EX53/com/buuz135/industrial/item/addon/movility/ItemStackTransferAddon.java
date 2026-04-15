// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon.movility;

import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemStackTransferAddon extends TransferAddon
{
    public ItemStackTransferAddon(final ActionMode mode) {
        super("itemstack_transfer_addon", mode);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), "pcp", "dtd", "pcp", 'p', ItemRegistry.plastic, 'c', "chestWood", 'd', "dyeMagenta", 't', (this.getMode() == ActionMode.PUSH) ? Blocks.field_150331_J : Blocks.field_150320_F);
    }
    
    @Override
    public boolean actionTransfer(final World world, final BlockPos pos, final EnumFacing facing, final int transferAmount) {
        final TileEntity tileEntityOrigin = world.func_175625_s(pos);
        final TileEntity tileEntityDestination = world.func_175625_s(pos.func_177972_a(facing));
        if (tileEntityOrigin != null && tileEntityDestination != null && tileEntityOrigin.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing) && tileEntityDestination.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())) {
            final IItemHandler itemHandlerOrigin = this.getCapabilityOriginByMode(tileEntityOrigin, tileEntityDestination, facing);
            final IItemHandler itemHandlerDestination = this.getCapabilityDestinationByMode(tileEntityOrigin, tileEntityDestination, facing);
            for (int i = 0; i < itemHandlerOrigin.getSlots(); ++i) {
                final ItemStack input = itemHandlerOrigin.extractItem(i, transferAmount, true);
                if (!input.func_190926_b()) {
                    ItemStack result = ItemHandlerHelper.insertItem(itemHandlerDestination, input, true);
                    final int amountInserted = input.func_190916_E() - result.func_190916_E();
                    if (amountInserted > 0) {
                        result = ItemHandlerHelper.insertItem(itemHandlerDestination, itemHandlerOrigin.extractItem(i, amountInserted, false), false);
                        if (!result.func_190926_b()) {
                            ItemHandlerHelper.insertItem(itemHandlerOrigin, result, false);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public IItemHandler getCapabilityOriginByMode(final TileEntity origin, final TileEntity destination, final EnumFacing facing) {
        return (IItemHandler)((this.getMode() == ActionMode.PUSH) ? origin.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing) : ((IItemHandler)destination.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())));
    }
    
    public IItemHandler getCapabilityDestinationByMode(final TileEntity origin, final TileEntity destination, final EnumFacing facing) {
        return (IItemHandler)((this.getMode() == ActionMode.PUSH) ? destination.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d()) : ((IItemHandler)origin.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing)));
    }
}
