// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.lumbermill;

import binnie.extratrees.items.ExtraTreeItems;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachineUtil;
import binnie.extratrees.machines.lumbermill.recipes.LumbermillRecipeManager;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.extratrees.machines.ExtraTreesErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class LumbermillLogic extends ComponentProcessSetCost implements IProcess
{
    public static final int PROCESS_ENERGY = 900;
    public static final int PROCESS_LENGTH = 30;
    public static final int WATER_PER_TICK = 10;
    
    public LumbermillLogic(final Machine machine) {
        super(machine, 900, 30);
    }
    
    @Override
    public ErrorState canWork() {
        final MachineUtil util = this.getUtil();
        final ItemStack logStack = util.getStack(0);
        if (logStack.func_190926_b()) {
            return new ErrorState(ExtraTreesErrorCode.LUMBERMILL_NO_WOOD, 0);
        }
        final ItemStack plankResult = LumbermillRecipeManager.getPlankProduct(logStack, util.getWorld());
        if (!util.isSlotEmpty(1) && !plankResult.func_190926_b()) {
            final ItemStack currentPlank = util.getStack(1);
            if (!plankResult.func_77969_a(currentPlank) || plankResult.func_190916_E() + currentPlank.func_190916_E() > currentPlank.func_77976_d()) {
                return new ErrorState(ExtraTreesErrorCode.LUMBERMILL_NO_SPACE_PLANKS, new int[] { 1 });
            }
        }
        if (!util.isSlotEmpty(2)) {
            final ItemStack itemStack = util.getStack(2);
            if (itemStack.func_190916_E() + 2 > itemStack.func_77976_d()) {
                return new ErrorState(ExtraTreesErrorCode.LUMBERMILL_NO_SPACE_BARK, new int[] { 2 });
            }
        }
        if (!util.isSlotEmpty(3)) {
            final ItemStack itemStack = util.getStack(3);
            if (itemStack.func_190916_E() + 2 > itemStack.func_77976_d()) {
                return new ErrorState(ExtraTreesErrorCode.LUMBERMILL_NO_SPACE_SAW_DUST, new int[] { 3 });
            }
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        if (!this.getUtil().liquidInTank(0, 5)) {
            return new ErrorState(ExtraTreesErrorCode.LUMBERMILL_INSUFFICIENT_WATER, 0);
        }
        return super.canProgress();
    }
    
    @Override
    protected void onFinishTask() {
        final MachineUtil util = this.getUtil();
        final ItemStack logStack = util.getStack(0);
        final ItemStack result = LumbermillRecipeManager.getPlankProduct(logStack, util.getWorld());
        if (result.func_190926_b()) {
            return;
        }
        util.addStack(1, result);
        util.addStack(3, ExtraTreeItems.SAWDUST.get(2));
        util.addStack(2, ExtraTreeItems.Bark.get(2));
        util.decreaseStack(0, 1);
    }
    
    @Override
    protected void onTickTask() {
        this.getUtil().drainTank(0, 10);
    }
}
