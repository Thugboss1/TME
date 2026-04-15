// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.utils.ItemStackUtil;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.FluidTank;

public class ContainerFiller
{
    private final FluidTank fluidTank;
    private final int fillingTime;
    private final IInventory inventory;
    private final int inputSlot;
    private final int outputSlot;
    @Nullable
    private ItemStack usedInput;
    private int fillingProgress;
    
    public ContainerFiller(final FluidTank fluidTank, final int fillingTime, final IInventory inventory, final int inputSlot, final int outputSlot) {
        this.fluidTank = fluidTank;
        this.fillingTime = fillingTime;
        this.inventory = inventory;
        this.inputSlot = inputSlot;
        this.outputSlot = outputSlot;
    }
    
    public void updateServerSide() {
        final ItemStack input = this.inventory.func_70301_a(this.inputSlot);
        if (this.usedInput == null || !ItemStackUtil.isIdenticalItem(this.usedInput, input)) {
            this.fillingProgress = 0;
            this.usedInput = input;
        }
        if (this.usedInput != null) {
            final FluidStack tankContents = this.fluidTank.getFluid();
            if (tankContents != null && tankContents.amount > 0) {
                if (this.fillingProgress == 0) {
                    final Fluid tankFluid = tankContents.getFluid();
                    final FluidHelper.FillStatus canFill = FluidHelper.fillContainers((IFluidHandler)this.fluidTank, this.inventory, this.inputSlot, this.outputSlot, tankFluid, false);
                    if (canFill == FluidHelper.FillStatus.SUCCESS) {
                        this.fillingProgress = 1;
                    }
                }
                else {
                    ++this.fillingProgress;
                    if (this.fillingProgress >= this.fillingTime) {
                        final Fluid tankFluid = tankContents.getFluid();
                        final FluidHelper.FillStatus filled = FluidHelper.fillContainers((IFluidHandler)this.fluidTank, this.inventory, this.inputSlot, this.outputSlot, tankFluid, true);
                        if (filled == FluidHelper.FillStatus.SUCCESS) {
                            this.fillingProgress = 0;
                        }
                    }
                }
            }
        }
    }
    
    public int getFillingProgress() {
        return this.fillingProgress;
    }
}
