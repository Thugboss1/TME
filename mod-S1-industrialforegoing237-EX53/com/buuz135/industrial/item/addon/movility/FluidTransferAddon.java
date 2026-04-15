// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon.movility;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class FluidTransferAddon extends TransferAddon
{
    public FluidTransferAddon(final ActionMode mode) {
        super("fluid_transfer_addon", mode);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), "pcp", "dtd", "pcp", 'p', ItemRegistry.plastic, 'c', Items.field_151133_ar, 'd', "dyeLightBlue", 't', (this.getMode() == ActionMode.PUSH) ? Blocks.field_150331_J : Blocks.field_150320_F);
    }
    
    @Override
    public boolean actionTransfer(final World world, final BlockPos pos, final EnumFacing facing, final int transferAmount) {
        final TileEntity tileEntityOrigin = world.func_175625_s(pos);
        final TileEntity tileEntityDestination = world.func_175625_s(pos.func_177972_a(facing));
        if (tileEntityOrigin != null && tileEntityDestination != null && tileEntityOrigin.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing) && tileEntityDestination.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing.func_176734_d())) {
            final IFluidHandler fluidHandlerOrigin = this.getCapabilityOriginByMode(tileEntityOrigin, tileEntityDestination, facing);
            final IFluidHandler fluidHandlerDestination = this.getCapabilityDestinationByMode(tileEntityOrigin, tileEntityDestination, facing);
            final FluidStack fluidStack = fluidHandlerOrigin.drain(transferAmount * 100, false);
            if (fluidStack != null) {
                fluidHandlerOrigin.drain(fluidHandlerDestination.fill(fluidStack, true), true);
                return true;
            }
        }
        return false;
    }
    
    public IFluidHandler getCapabilityOriginByMode(final TileEntity origin, final TileEntity destination, final EnumFacing facing) {
        return (IFluidHandler)((this.getMode() == ActionMode.PUSH) ? origin.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing) : ((IFluidHandler)destination.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing.func_176734_d())));
    }
    
    public IFluidHandler getCapabilityDestinationByMode(final TileEntity origin, final TileEntity destination, final EnumFacing facing) {
        return (IFluidHandler)((this.getMode() == ActionMode.PUSH) ? destination.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing.func_176734_d()) : ((IFluidHandler)origin.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, facing)));
    }
}
