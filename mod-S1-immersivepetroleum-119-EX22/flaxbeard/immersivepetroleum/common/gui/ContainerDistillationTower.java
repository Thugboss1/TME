// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.gui;

import net.minecraft.inventory.Slot;
import flaxbeard.immersivepetroleum.api.crafting.DistillationRecipe;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.IESlot;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import blusunrize.immersiveengineering.common.gui.ContainerIEBase;

public class ContainerDistillationTower extends ContainerIEBase<TileEntityDistillationTower>
{
    public ContainerDistillationTower(final InventoryPlayer inventoryPlayer, final TileEntityDistillationTower tile) {
        super(inventoryPlayer, (TileEntity)tile);
        final TileEntityDistillationTower tileF = tile;
        this.func_75146_a((Slot)new IESlot.FluidContainer(this, this.inv, 0, 12, 17, 2) {
            public boolean func_75214_a(final ItemStack itemStack) {
                final IFluidHandler h = (IFluidHandler)itemStack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (h == null || h.getTankProperties().length == 0) {
                    return false;
                }
                final FluidStack fs = h.getTankProperties()[0].getContents();
                if (fs == null) {
                    return false;
                }
                if (RefineryRecipe.findIncompleteRefineryRecipe(fs, (FluidStack)null) == null) {
                    return false;
                }
                if (tileF.tanks[0].getFluidAmount() > 0 && !fs.isFluidEqual(tileF.tanks[0].getFluid())) {
                    return false;
                }
                final DistillationRecipe incomplete = DistillationRecipe.findRecipe(fs);
                return incomplete != null;
            }
        });
        this.func_75146_a((Slot)new IESlot.Output((Container)this, this.inv, 1, 12, 53));
        this.func_75146_a((Slot)new IESlot.FluidContainer(this, this.inv, 2, 134, 17, 0) {
            public boolean func_75214_a(final ItemStack itemStack) {
                return super.func_75214_a(itemStack) || (!itemStack.func_190926_b() && itemStack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null));
            }
        });
        this.func_75146_a((Slot)new IESlot.Output((Container)this, this.inv, 3, 134, 53));
        this.slotCount = 4;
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
