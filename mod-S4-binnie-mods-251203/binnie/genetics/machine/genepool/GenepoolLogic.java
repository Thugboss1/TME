// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.genepool;

import binnie.core.machines.inventory.IChargedSlots;
import binnie.genetics.item.GeneticLiquid;
import binnie.core.machines.MachineUtil;
import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.core.machines.errors.ErrorState;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.apiculture.BeeManager;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import binnie.core.machines.IMachine;
import binnie.genetics.config.ConfigurationMain;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class GenepoolLogic extends ComponentProcessSetCost implements IProcess
{
    public static final float ENZYME_PER_PROCESS = 0.25f;
    private float ethanolDrain;
    
    public GenepoolLogic(final Machine machine) {
        super(machine, ConfigurationMain.genepoolEnergy, ConfigurationMain.genepoolTime);
        this.ethanolDrain = 0.0f;
    }
    
    public static int getDNAAmount(final ItemStack stack) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(stack);
        if (root != BeeManager.beeRoot) {
            return 10;
        }
        if (BeeManager.beeRoot.isDrone(stack)) {
            return 10;
        }
        if (BeeManager.beeRoot.isMated(stack)) {
            return 50;
        }
        return 30;
    }
    
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isSlotEmpty(0)) {
            return new ErrorState(GeneticsErrorCode.NO_INDIVIDUAL, 0);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        final MachineUtil util = this.getUtil();
        final ItemStack individual = util.getStack(0);
        if (!util.spaceInTank(0, getDNAAmount(individual))) {
            return new ErrorState(CoreErrorCode.NO_SPACE_TANK, new int[] { 0 });
        }
        if (!util.liquidInTank(1, 1)) {
            return new ErrorState(GeneticsErrorCode.GENEPOOL_INSUFFICIENT_ETHANOL, 1);
        }
        if (util.getSlotCharge(7) == 0.0f) {
            return new ErrorState(GeneticsErrorCode.GENEPOOL_INSUFFICIENT_ENZYME, 7);
        }
        return super.canProgress();
    }
    
    @Override
    protected void onFinishTask() {
        super.onFinishTask();
        final MachineUtil util = this.getUtil();
        final ItemStack individual = util.getStack(0);
        final int amount = getDNAAmount(individual);
        util.fillTank(0, GeneticLiquid.RawDNA.get(amount));
        util.deleteStack(0);
    }
    
    @Override
    protected void onTickTask() {
        final MachineUtil util = this.getUtil();
        final ItemStack individual = util.getStack(0);
        this.ethanolDrain += getDNAAmount(individual) * 1.2f * this.getProgressPerTick() / 100.0f;
        if (this.ethanolDrain >= 1.0f) {
            util.drainTank(1, 1);
            --this.ethanolDrain;
        }
        final IChargedSlots chargedSlots = this.getMachine().getInterface(IChargedSlots.class);
        chargedSlots.alterCharge(7, -0.25f * this.getProgressPerTick() / 100.0f);
    }
}
