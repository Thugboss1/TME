// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.inoculator;

import binnie.genetics.config.ConfigurationMain;
import binnie.core.machines.MachineUtil;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.core.util.I18N;
import binnie.core.api.genetics.IGene;
import binnie.genetics.machine.splicer.Splicer;
import binnie.genetics.api.IItemSerum;
import binnie.genetics.genetics.Engineering;
import net.minecraft.item.ItemStack;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcess;

public class InoculatorLogic extends ComponentProcess implements IProcess
{
    public static final int PROCESS_BASE_LENGTH;
    public static final int PROCESS_BASE_ENERGY;
    public static final int BACTERIA_PER_PROCESS = 15;
    private float bacteriaDrain;
    
    public InoculatorLogic(final Machine machine) {
        super(machine);
        this.bacteriaDrain = 0.0f;
    }
    
    public static int getProcessLength(final ItemStack itemStack) {
        return InoculatorLogic.PROCESS_BASE_LENGTH * getNumberOfGenes(itemStack);
    }
    
    public static int getProcessBaseEnergy(final ItemStack itemStack) {
        return InoculatorLogic.PROCESS_BASE_ENERGY * getNumberOfGenes(itemStack);
    }
    
    private static int getNumberOfGenes(final ItemStack serum) {
        if (serum.func_190926_b()) {
            return 1;
        }
        return Engineering.getGenes(serum).length;
    }
    
    public static ItemStack applySerum(final ItemStack target, final ItemStack serum) {
        final ItemStack applied = target.func_77946_l();
        final IGene[] genes2;
        final IGene[] genes = genes2 = ((IItemSerum)serum.func_77973_b()).getGenes(serum);
        for (final IGene gene : genes2) {
            Splicer.setGene(gene, applied, true, true);
        }
        return applied;
    }
    
    @Override
    public int getProcessLength() {
        final ItemStack stack = this.getUtil().getStack(0);
        return getProcessLength(stack);
    }
    
    @Override
    public int getProcessEnergy() {
        final ItemStack stack = this.getUtil().getStack(0);
        return getProcessBaseEnergy(stack);
    }
    
    @Override
    public String getTooltip() {
        final ItemStack stack = this.getUtil().getStack(0);
        final int n = getNumberOfGenes(stack);
        if (n > 1) {
            return String.format(I18N.localise("genetics.machine.inoculator.tooltips.logic.genes"), Integer.valueOf(n).toString());
        }
        return I18N.localise("genetics.machine.inoculator.tooltips.logic.gene");
    }
    
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isSlotEmpty(9)) {
            return new ErrorState(GeneticsErrorCode.NO_INDIVIDUAL, 9);
        }
        if (this.getUtil().isSlotEmpty(0)) {
            return new ErrorState(GeneticsErrorCode.NO_SERUM, 0);
        }
        final ErrorState state = this.isValidSerum();
        if (state != null) {
            return state;
        }
        final ItemStack serum = this.getUtil().getStack(0);
        if (!serum.func_190926_b() && Engineering.getCharges(serum) == 0) {
            return new ErrorState(GeneticsErrorCode.EMPTY_SERUM, 0);
        }
        if (this.getUtil().isTankEmpty(0)) {
            return new ErrorState(GeneticsErrorCode.INOCULATOR_INSUFFICIENT_VECTOR, 0);
        }
        return super.canWork();
    }
    
    @Nullable
    public ErrorState isValidSerum() {
        final ItemStack serum = this.getUtil().getStack(0);
        final ItemStack target = this.getUtil().getStack(9);
        final IGene[] genes = Engineering.getGenes(serum);
        if (genes.length == 0) {
            return new ErrorState(GeneticsErrorCode.INVALID_SERUM_NO);
        }
        if (!genes[0].getSpeciesRoot().isMember(target)) {
            return new ErrorState(GeneticsErrorCode.INVALID_SERUM_MISMATCH);
        }
        final IIndividual individual = genes[0].getSpeciesRoot().getMember(target);
        if (individual != null) {
            final IGenome genome = individual.getGenome();
            for (final IGene gene : genes) {
                final IAllele a = genome.getActiveAllele(gene.getChromosome());
                final IAllele b = genome.getInactiveAllele(gene.getChromosome());
                if (!a.getUID().equals(gene.getAllele().getUID()) || !b.getUID().equals(gene.getAllele().getUID())) {
                    return null;
                }
            }
        }
        return new ErrorState(GeneticsErrorCode.DEFUNCT_SERUM);
    }
    
    @Override
    protected void onFinishTask() {
        super.onFinishTask();
        final MachineUtil util = this.getUtil();
        final ItemStack serum = util.getStack(0);
        final ItemStack target = util.getStack(9);
        final ItemStack applied = applySerum(target, serum);
        util.setStack(9, applied);
        util.damageItem(serum, 0, 1);
    }
    
    @Override
    protected void onTickTask() {
        this.bacteriaDrain += 15.0f / this.getProcessLength();
        if (this.bacteriaDrain >= 1.0f) {
            this.getUtil().drainTank(0, 1);
            --this.bacteriaDrain;
        }
    }
    
    static {
        PROCESS_BASE_LENGTH = ConfigurationMain.inoculatorTime;
        PROCESS_BASE_ENERGY = ConfigurationMain.inoculatorEnergy;
    }
}
