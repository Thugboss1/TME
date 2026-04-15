// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.fruitpress;

import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.machines.fruitpress.recipes.FruitPressRecipeManager;
import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.extratrees.machines.ExtraTreesErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class FruitPressLogic extends ComponentProcessSetCost implements IProcess
{
    public static final int PROCESS_ENERGY = 1000;
    public static final int PROCESS_LENGTH = 50;
    private int lastProgress;
    private boolean newItem;
    
    public FruitPressLogic(final Machine machine) {
        super(machine, 1000, 50);
        this.lastProgress = 0;
    }
    
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isSlotEmpty(1)) {
            return new ErrorState(ExtraTreesErrorCode.FRUITPRESS_NO_FRUIT, 1);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        if (!this.getUtil().spaceInTank(0, 5)) {
            return new ErrorState(CoreErrorCode.NO_SPACE_TANK, 0);
        }
        final FluidStack fluidOutputTank = this.getUtil().getFluid(0);
        final FluidStack recipeOutput = FruitPressRecipeManager.getOutput(this.getUtil().getStack(1));
        if (fluidOutputTank != null && !fluidOutputTank.isFluidEqual(recipeOutput)) {
            return new ErrorState(CoreErrorCode.TANK_DIFFRENT_FLUID, 0);
        }
        return super.canProgress();
    }
    
    @Override
    protected void onFinishTask() {
        this.getUtil().decreaseStack(1, 1);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        final FluidStack output = FruitPressRecipeManager.getOutput(this.getUtil().getStack(1));
        if (output == null) {
            return;
        }
        final int newProgress = (int)this.getProgress();
        if (this.newItem) {
            final FluidStack tank = new FluidStack(output, output.amount / 25);
            this.getUtil().fillTank(0, tank);
            this.newItem = false;
        }
        while (this.lastProgress + 4 <= newProgress) {
            final int change = newProgress - this.lastProgress;
            final int amount = output.amount * change / 100;
            final FluidStack tank2 = new FluidStack(output, amount);
            this.getUtil().fillTank(0, tank2);
            this.lastProgress += 4;
        }
        if (this.lastProgress > newProgress) {
            this.lastProgress = 0;
            this.newItem = true;
        }
    }
    
    @Override
    protected void onStartTask() {
        super.onStartTask();
        this.lastProgress = 0;
        this.newItem = true;
    }
}
