// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.polymeriser;

import com.google.common.base.Preconditions;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.core.util.I18N;
import binnie.genetics.genetics.Engineering;
import net.minecraft.item.ItemStack;
import binnie.core.machines.IMachine;
import binnie.genetics.config.ConfigurationMain;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class PolymeriserLogic extends ComponentProcessSetCost implements IProcess
{
    private static final float chargePerProcess = 0.4f;
    private float dnaDrain;
    private float bacteriaDrain;
    
    public PolymeriserLogic(final Machine machine) {
        super(machine, ConfigurationMain.polymeriserEnergy, ConfigurationMain.polymeriserTime);
        this.dnaDrain = 0.0f;
        this.bacteriaDrain = 0.0f;
    }
    
    public static float getDNAPerProcess(final ItemStack serum) {
        return (float)(getNumberOfGenes(serum) * 50);
    }
    
    public static float getBacteriaPerProcess(final ItemStack serum) {
        return 0.2f * getDNAPerProcess(serum);
    }
    
    private static int getNumberOfGenes(final ItemStack serum) {
        if (serum.func_190926_b()) {
            return 1;
        }
        return Engineering.getGenes(serum).length;
    }
    
    private float getCatalyst() {
        return (this.getUtil().getSlotCharge(1) > 0.0f) ? 0.2f : 1.0f;
    }
    
    @Override
    public int getProcessLength() {
        final ItemStack serum = this.getUtil().getStack(0);
        return (int)(super.getProcessLength() * getNumberOfGenes(serum) * this.getCatalyst());
    }
    
    @Override
    public int getProcessEnergy() {
        final ItemStack serum = this.getUtil().getStack(0);
        return (int)(super.getProcessEnergy() * getNumberOfGenes(serum) * this.getCatalyst());
    }
    
    public void onTickTask() {
        super.onTickTask();
        final ItemStack serum = this.getUtil().getStack(0);
        this.getUtil().useCharge(1, 0.4f * this.getProgressPerTick() / 100.0f);
        this.dnaDrain += getDNAPerProcess(serum) * this.getProgressPerTick() / 100.0f;
        this.bacteriaDrain += getBacteriaPerProcess(serum) * this.getProgressPerTick() / 100.0f;
        if (this.dnaDrain >= 1.0f) {
            this.getUtil().drainTank(1, 1);
            --this.dnaDrain;
        }
        if (this.bacteriaDrain >= 1.0f) {
            this.getUtil().drainTank(0, 1);
            --this.bacteriaDrain;
        }
    }
    
    @Override
    public String getTooltip() {
        final ItemStack serum = this.getUtil().getStack(0);
        final int n = getNumberOfGenes(serum);
        if (n > 1) {
            return String.format(I18N.localise("genetics.machine.polymeriser.tooltips.logic.genes"), Integer.valueOf(n).toString());
        }
        return I18N.localise("genetics.machine.polymeriser.tooltips.logic.gene");
    }
    
    @Override
    public ErrorState canWork() {
        final ItemStack serumStack = this.getUtil().getStack(0);
        if (serumStack.func_190926_b()) {
            return new ErrorState(GeneticsErrorCode.POLYMERISER_NO_ITEM, 0);
        }
        if (!serumStack.func_77951_h()) {
            return new ErrorState(GeneticsErrorCode.POLYMERISER_ITEM_FILLED, 0);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        if (this.getUtil().getFluid(0) == null) {
            return new ErrorState(GeneticsErrorCode.POLYMERISER_INSUFFICIENT_BACTERIA, 0);
        }
        if (this.getUtil().getFluid(1) == null) {
            return new ErrorState(GeneticsErrorCode.POLYMERISER_INSUFFICIENT_DNA, 1);
        }
        return super.canProgress();
    }
    
    @Override
    protected void onFinishTask() {
        super.onFinishTask();
        final ItemStack serumStack = this.getUtil().getStack(0);
        Preconditions.checkState(!serumStack.func_190926_b());
        this.getUtil().damageItem(serumStack, 0, -1);
    }
}
