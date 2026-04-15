// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.analyser;

import net.minecraft.item.ItemStack;
import binnie.core.genetics.ManagerGenetics;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.core.machines.IMachine;
import binnie.genetics.config.ConfigurationMain;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class AnalyserLogic extends ComponentProcessSetCost implements IProcess
{
    private static final float DYE_PER_TICK = 0.002f;
    
    public AnalyserLogic(final Machine machine) {
        super(machine, ConfigurationMain.analyserEnergy, ConfigurationMain.analyserTime);
    }
    
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isSlotEmpty(6)) {
            return new ErrorState(GeneticsErrorCode.ANALYSER_NO_ITEM, 6);
        }
        final boolean analysed = ManagerGenetics.isAnalysed(this.getUtil().getStack(6));
        if (analysed) {
            return new ErrorState(GeneticsErrorCode.ANALYSER_ALREADY_ANALYSED, 6);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        if (this.getMachine().getOwner() == null) {
            return new ErrorState(GeneticsErrorCode.NO_OWNER, 6);
        }
        if (this.getUtil().getSlotCharge(13) == 0.0f) {
            return new ErrorState(GeneticsErrorCode.ANALYSER_INSUFFICIENT_DYE, new int[] { 13 });
        }
        return super.canProgress();
    }
    
    @Override
    protected void onFinishTask() {
        super.onFinishTask();
        ItemStack itemStack = this.getUtil().getStack(6);
        itemStack = ManagerGenetics.analyse(itemStack, this.getMachine().getWorld(), this.getMachine().getOwner());
        this.getInventory().func_70299_a(6, itemStack);
    }
    
    @Override
    protected void onTickTask() {
        this.getUtil().useCharge(13, 0.002f);
    }
}
