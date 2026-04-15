// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.infuser;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import net.minecraft.item.ItemStack;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class InfuserLogic extends ComponentProcessSetCost implements IProcess
{
    private ItemStack infusing;
    
    public InfuserLogic(final Machine machine) {
        super(machine, 16000, 800);
    }
    
    @Override
    public int getProcessEnergy() {
        return this.getProcessLength() * 2;
    }
    
    @Override
    public int getProcessLength() {
        return 20;
    }
    
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isTankEmpty(0)) {
            return new ErrorState(CoreErrorCode.TANK_EMPTY, 0);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        final FluidStack outputTankFluid = this.getUtil().getFluid(1);
        if (!this.getUtil().isTankEmpty(1) && this.getOutput() != null && !this.getOutput().isFluidEqual(outputTankFluid)) {
            return new ErrorState(CoreErrorCode.NO_SPACE_TANK, new int[] { 1 });
        }
        if (outputTankFluid != null && !outputTankFluid.isFluidEqual(this.getOutput())) {
            return new ErrorState(CoreErrorCode.TANK_DIFFRENT_FLUID, 1);
        }
        return super.canProgress();
    }
    
    @Nullable
    private FluidStack getOutput() {
        final FluidStack fluid = this.getUtil().getFluid(0);
        if (fluid == null) {
            return null;
        }
        return InfuserRecipes.getOutput(fluid, this.infusing);
    }
    
    @Override
    protected void onFinishTask() {
        final FluidStack output = this.getOutput();
        if (output != null) {
            this.getUtil().fillTank(1, output.copy());
        }
    }
    
    @Override
    public String getTooltip() {
        return "Infusing";
    }
}
