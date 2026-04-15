// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.acclimatiser;

import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import binnie.core.machines.MachineUtil;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.genetics.config.ConfigurationMain;
import binnie.core.machines.IMachine;
import binnie.core.machines.power.ComponentProcessIndefinate;

public class AcclimatiserLogic extends ComponentProcessIndefinate
{
    public AcclimatiserLogic(final IMachine machine) {
        super(machine, (float)ConfigurationMain.acclimatiserEnergy);
    }
    
    @Override
    public ErrorState canWork() {
        final MachineUtil machineUtil = this.getUtil();
        if (machineUtil.getStack(4).func_190926_b()) {
            return new ErrorState(GeneticsErrorCode.NO_INDIVIDUAL, 4);
        }
        if (machineUtil.getNonEmptyStacks(Acclimatiser.SLOT_ACCLIMATISER).isEmpty()) {
            return new ErrorState(GeneticsErrorCode.ACCLIMATISER_NO_ITEM, Acclimatiser.SLOT_ACCLIMATISER);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        final MachineUtil machineUtil = this.getUtil();
        if (!Acclimatiser.canAcclimatise(machineUtil.getStack(4), (List<ItemStack>)machineUtil.getNonEmptyStacks(Acclimatiser.SLOT_ACCLIMATISER))) {
            return new ErrorState(GeneticsErrorCode.ACCLIMATISER_CAN_NOT_WORK, 4);
        }
        return super.canProgress();
    }
    
    @Override
    protected boolean inProgress() {
        return this.canWork() == null;
    }
    
    @Override
    protected void onTickTask() {
        super.onTickTask();
        if (this.getUtil().getRandom().nextInt(100) == 0) {
            this.attemptAcclimatisation();
        }
    }
    
    protected void attemptAcclimatisation() {
        final List<ItemStack> acclms = new ArrayList<ItemStack>();
        final MachineUtil machineUtil = this.getUtil();
        final ItemStack target = machineUtil.getStack(4);
        if (target.func_190926_b()) {
            return;
        }
        for (final ItemStack s : machineUtil.getNonEmptyStacks(Acclimatiser.SLOT_ACCLIMATISER)) {
            if (Acclimatiser.canAcclimatise(target, s)) {
                acclms.add(s);
            }
        }
        final ItemStack acc = acclms.get(machineUtil.getRandom().nextInt(acclms.size()));
        final ItemStack acclimed = Acclimatiser.acclimatise(target, acc);
        machineUtil.setStack(4, acclimed);
        for (final int i : Acclimatiser.SLOT_ACCLIMATISER) {
            final ItemStack stack = machineUtil.getStack(i);
            if (!stack.func_190926_b() && stack.func_77969_a(acc)) {
                machineUtil.decreaseStack(i, 1);
                break;
            }
        }
    }
}
