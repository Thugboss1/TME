// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.sequencer;

import binnie.genetics.item.GeneticsItems;
import binnie.genetics.genetics.GeneTracker;
import com.google.common.base.Preconditions;
import binnie.genetics.genetics.SequencerItem;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.genetics.config.ConfigurationMain;
import net.minecraft.item.ItemStack;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcess;

public class SequencerLogic extends ComponentProcess implements IProcess
{
    public SequencerLogic(final Machine machine) {
        super(machine);
    }
    
    public static float getSequenceStrength(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 1.0f;
        }
        final float mult = 1.0f - stack.func_77952_i() % 6 / 5.0f;
        return 1.0f - mult * mult * 0.75f;
    }
    
    @Override
    public int getProcessLength() {
        final ItemStack stack = this.getUtil().getStack(5);
        return (int)(ConfigurationMain.sequencerTimeMultiplier * getSequenceStrength(stack));
    }
    
    @Override
    public int getProcessEnergy() {
        return this.getProcessLength() * ConfigurationMain.sequencerEnergyMultiplier;
    }
    
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isSlotEmpty(5)) {
            return new ErrorState(GeneticsErrorCode.SEQUENCER_NO_DNA, 5);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        if (this.getMachine().getOwner() == null) {
            return new ErrorState(GeneticsErrorCode.NO_OWNER);
        }
        if (this.getUtil().getSlotCharge(0) == 0.0f) {
            return new ErrorState(GeneticsErrorCode.SEQUENCER_INSUFFICIENT_DYE, 0);
        }
        final ItemStack stackDone = this.getUtil().getStack(6);
        if (!stackDone.func_190926_b() && stackDone.func_190916_E() >= 64) {
            return new ErrorState(GeneticsErrorCode.SEQUENCER_NO_SPACE, new int[] { 6 });
        }
        return super.canProgress();
    }
    
    @Override
    protected void onStartTask() {
        super.onStartTask();
        final ItemStack item = this.getUtil().getStack(5);
        if (!item.func_190926_b()) {
            final SequencerItem seqItem = SequencerItem.create(item);
            if (seqItem != null) {
                final int seq = seqItem.getSequenced();
                if (seq != 0) {
                    this.setProgress((float)seq);
                }
            }
        }
    }
    
    @Override
    protected void onFinishTask() {
        super.onFinishTask();
        this.updateSequence();
        final ItemStack stack = this.getUtil().getStack(5);
        Preconditions.checkState(!stack.func_190926_b());
        final SequencerItem seqItem = SequencerItem.create(stack);
        Preconditions.checkState(seqItem != null);
        GeneTracker.getTracker(this.getMachine().getWorld(), this.getMachine().getOwner()).registerGene(seqItem.getGene());
        this.getUtil().decreaseStack(5, 1);
        if (this.getUtil().getStack(6).func_190926_b()) {
            this.getUtil().setStack(6, GeneticsItems.EmptySequencer.get(1));
        }
        else {
            this.getUtil().decreaseStack(6, -1);
        }
    }
    
    @Override
    protected void onTickTask() {
        this.updateSequence();
        this.getUtil().useCharge(0, 0.4f * this.getProgressPerTick() / 100.0f);
    }
    
    private void updateSequence() {
        final int prog = (int)this.getProgress();
        final ItemStack item = this.getUtil().getStack(5);
        Preconditions.checkState(!item.func_190926_b());
        final SequencerItem seqItem = SequencerItem.create(item);
        Preconditions.checkState(seqItem != null);
        final int seq = seqItem.getSequenced();
        if (prog != seq) {
            seqItem.setSequenced(prog);
            seqItem.writeToItem(item);
        }
    }
}
