// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.apiculture.BeeManager;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IIndividual;
import net.minecraft.nbt.NBTTagCompound;
import forestry.apiculture.ModuleApiculture;
import forestry.api.apiculture.IApiaristTracker;
import forestry.core.genetics.BreedingTracker;

public class ApiaristTracker extends BreedingTracker implements IApiaristTracker
{
    private int queensTotal;
    private int dronesTotal;
    private int princessesTotal;
    
    public ApiaristTracker(final String s) {
        super(s, ModuleApiculture.beekeepingMode);
        this.queensTotal = 0;
        this.dronesTotal = 0;
        this.princessesTotal = 0;
    }
    
    @Override
    public void func_76184_a(final NBTTagCompound nbttagcompound) {
        this.queensTotal = nbttagcompound.func_74762_e("QueensTotal");
        this.princessesTotal = nbttagcompound.func_74762_e("PrincessesTotal");
        this.dronesTotal = nbttagcompound.func_74762_e("DronesTotal");
        super.func_76184_a(nbttagcompound);
    }
    
    @Override
    public NBTTagCompound func_189551_b(NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("QueensTotal", this.queensTotal);
        nbttagcompound.func_74768_a("PrincessesTotal", this.princessesTotal);
        nbttagcompound.func_74768_a("DronesTotal", this.dronesTotal);
        nbttagcompound = super.func_189551_b(nbttagcompound);
        return nbttagcompound;
    }
    
    public void registerPickup(final IIndividual individual) {
        final ISpeciesRoot speciesRoot = individual.getGenome().getPrimary().getRoot();
        if (!speciesRoot.getUID().equals(this.speciesRootUID())) {
            return;
        }
        if (!individual.isPureBred(EnumBeeChromosome.SPECIES)) {
            return;
        }
        if (!speciesRoot.getCombinations(individual.getGenome().getPrimary()).isEmpty()) {
            return;
        }
        this.registerSpecies(individual.getGenome().getPrimary());
    }
    
    @Override
    public void registerQueen(final IIndividual bee) {
        ++this.queensTotal;
    }
    
    @Override
    public int getQueenCount() {
        return this.queensTotal;
    }
    
    @Override
    public void registerPrincess(final IIndividual bee) {
        ++this.princessesTotal;
        this.registerBirth(bee);
    }
    
    @Override
    public int getPrincessCount() {
        return this.princessesTotal;
    }
    
    @Override
    public void registerDrone(final IIndividual bee) {
        ++this.dronesTotal;
        this.registerBirth(bee);
    }
    
    @Override
    public int getDroneCount() {
        return this.dronesTotal;
    }
    
    @Override
    protected IBreedingTracker getBreedingTracker(final EntityPlayer player) {
        return BeeManager.beeRoot.getBreedingTracker(player.field_70170_p, player.func_146103_bH());
    }
    
    @Override
    protected String speciesRootUID() {
        return "rootBees";
    }
}
