// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.inventory.container;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.ItemStack;
import mekanism.common.inventory.slot.SlotEnergy;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.generators.common.tile.TileEntityBioGenerator;

public class ContainerBioGenerator extends ContainerFuelGenerator<TileEntityBioGenerator>
{
    public ContainerBioGenerator(final InventoryPlayer inventory, final TileEntityBioGenerator generator) {
        super(inventory, (TileEntityElectricBlock)generator);
    }
    
    protected void addSlots() {
        this.func_75146_a(new Slot((IInventory)this.tileEntity, 0, 17, 35));
        this.func_75146_a((Slot)new SlotEnergy.SlotCharge((IInventory)this.tileEntity, 1, 143, 35));
    }
    
    @Override
    protected boolean tryFuel(final ItemStack slotStack) {
        if (((TileEntityBioGenerator)this.tileEntity).getFuel(slotStack) > 0) {
            return true;
        }
        if (FluidRegistry.isFluidRegistered("bioethanol")) {
            final FluidStack fluidContained = FluidUtil.getFluidContained(slotStack);
            return fluidContained != null && fluidContained.getFluid() == FluidRegistry.getFluid("bioethanol");
        }
        return false;
    }
}
