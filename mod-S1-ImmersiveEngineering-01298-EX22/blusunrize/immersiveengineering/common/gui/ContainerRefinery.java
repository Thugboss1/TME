// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRefinery;

public class ContainerRefinery extends ContainerIEBase<TileEntityRefinery>
{
    public ContainerRefinery(final InventoryPlayer inventoryPlayer, final TileEntityRefinery tile) {
        super(inventoryPlayer, tile);
        final TileEntityRefinery tileF = tile;
        this.func_75146_a((Slot)new IESlot.FluidContainer(this, this.inv, 0, 37, 15, 2) {
            @Override
            public boolean func_75214_a(final ItemStack itemStack) {
                final IFluidHandler h = (IFluidHandler)itemStack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (h == null || h.getTankProperties().length == 0) {
                    return false;
                }
                final FluidStack fs = h.getTankProperties()[0].getContents();
                if (fs == null) {
                    return false;
                }
                if (RefineryRecipe.findIncompleteRefineryRecipe(fs, null) == null) {
                    return false;
                }
                if (tileF.tanks[0].getFluidAmount() > 0 && !fs.isFluidEqual(tileF.tanks[0].getFluid())) {
                    return false;
                }
                if (tileF.tanks[1].getFluidAmount() <= 0) {
                    return true;
                }
                final List<RefineryRecipe> incomplete = RefineryRecipe.findIncompleteRefineryRecipe(fs, tileF.tanks[1].getFluid());
                return incomplete != null && !incomplete.isEmpty();
            }
        });
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 1, 37, 54));
        this.func_75146_a((Slot)new IESlot.FluidContainer(this, this.inv, 2, 85, 15, 2) {
            @Override
            public boolean func_75214_a(final ItemStack itemStack) {
                final IFluidHandler h = (IFluidHandler)itemStack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (h == null || h.getTankProperties().length == 0) {
                    return false;
                }
                final FluidStack fs = h.getTankProperties()[0].getContents();
                if (fs == null) {
                    return false;
                }
                if (RefineryRecipe.findIncompleteRefineryRecipe(fs, null) == null) {
                    return false;
                }
                if (tileF.tanks[1].getFluidAmount() > 0 && !fs.isFluidEqual(tileF.tanks[1].getFluid())) {
                    return false;
                }
                if (tileF.tanks[0].getFluidAmount() <= 0) {
                    return true;
                }
                final List<RefineryRecipe> incomplete = RefineryRecipe.findIncompleteRefineryRecipe(fs, tileF.tanks[0].getFluid());
                return incomplete != null && !incomplete.isEmpty();
            }
        });
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 3, 85, 54));
        this.func_75146_a((Slot)new IESlot.FluidContainer(this, this.inv, 4, 133, 15, 0));
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 5, 133, 54));
        this.slotCount = 6;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 85 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 143));
        }
    }
}
