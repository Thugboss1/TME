// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.genetics;

import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.IGenome;
import java.util.Comparator;
import java.util.TreeSet;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;
import com.google.common.collect.Iterables;
import java.util.Collection;
import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.IAlleleSpecies;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.nbt.NBTTagCompound;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IIndividual;
import binnie.core.Binnie;
import binnie.core.api.genetics.IItemAnalysable;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import java.util.List;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Map;
import binnie.core.ManagerBase;

public class ManagerGenetics extends ManagerBase
{
    private final Map<ISpeciesRoot, IBreedingSystem> BREEDING_SYSTEMS;
    private final List<IChromosomeType> invalidChromosomeTypes;
    private final Map<ISpeciesRoot, Map<IChromosomeType, List<IAllele>>> chromosomeArray;
    
    public ManagerGenetics() {
        this.BREEDING_SYSTEMS = new LinkedHashMap<ISpeciesRoot, IBreedingSystem>();
        this.invalidChromosomeTypes = new ArrayList<IChromosomeType>();
        this.chromosomeArray = new LinkedHashMap<ISpeciesRoot, Map<IChromosomeType, List<IAllele>>>();
    }
    
    public static boolean isAnalysable(final ItemStack stack) {
        final IIndividual ind = AlleleManager.alleleRegistry.getIndividual(stack);
        return ind != null || stack.func_77973_b() instanceof IItemAnalysable || Binnie.GENETICS.getConversion(stack) != null;
    }
    
    public static boolean isAnalysed(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final IIndividual ind = AlleleManager.alleleRegistry.getIndividual(stack);
        if (ind != null) {
            return ind.isAnalyzed();
        }
        return stack.func_77973_b() instanceof IItemAnalysable && ((IItemAnalysable)stack.func_77973_b()).isAnalysed(stack);
    }
    
    public static ItemStack analyse(ItemStack stack, final World world, final GameProfile username) {
        if (!stack.func_190926_b()) {
            final ItemStack conv = Binnie.GENETICS.getConversionStack(stack).func_77946_l();
            if (!conv.func_190926_b()) {
                conv.func_190920_e(stack.func_190916_E());
                stack = conv;
            }
            final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(stack);
            if (root != null) {
                final IIndividual ind = root.getMember(stack);
                ind.analyze();
                final IBreedingTracker breedingTracker = ind.getGenome().getSpeciesRoot().getBreedingTracker(world, username);
                breedingTracker.registerBirth(ind);
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                ind.writeToNBT(nbttagcompound);
                stack.func_77982_d(nbttagcompound);
                return stack;
            }
            if (stack.func_77973_b() instanceof IItemAnalysable) {
                return ((IItemAnalysable)stack.func_77973_b()).analyse(stack);
            }
        }
        return stack;
    }
    
    @Override
    public void postInit() {
        this.refreshData();
    }
    
    @Nullable
    public IBreedingSystem getSystem(final String string) {
        for (final IBreedingSystem system : this.BREEDING_SYSTEMS.values()) {
            if (system.getIdent().equals(string)) {
                return system;
            }
        }
        return null;
    }
    
    public IBreedingSystem getSystem(final ISpeciesRoot root) {
        final String rootUID = root.getUID();
        final IBreedingSystem system = this.getSystem(rootUID);
        Preconditions.checkState(system != null, "Could not find system for species root %s", (Object)rootUID);
        return system;
    }
    
    public ISpeciesRoot getSpeciesRoot(final IAlleleSpecies species) {
        return species.getRoot();
    }
    
    public int[] getTolerance(final EnumTolerance tol) {
        return Tolerance.values()[tol.ordinal()].getBounds();
    }
    
    public Collection<IBreedingSystem> getActiveSystems() {
        return this.BREEDING_SYSTEMS.values();
    }
    
    public IBreedingSystem getFirstActiveSystem() {
        final Collection<IBreedingSystem> activeSystems = this.getActiveSystems();
        final IBreedingSystem first = (IBreedingSystem)Iterables.getFirst((Iterable)activeSystems, (Object)null);
        if (first == null) {
            throw new IllegalStateException("There are no breeding systems");
        }
        return first;
    }
    
    public void registerBreedingSystem(final IBreedingSystem system) {
        this.BREEDING_SYSTEMS.put(system.getSpeciesRoot(), system);
    }
    
    @Nullable
    public IBreedingSystem getConversionSystem(final ItemStack stack) {
        if (!stack.func_190926_b()) {
            for (final IBreedingSystem system : this.getActiveSystems()) {
                if (system.getConversion(stack) != null) {
                    return system;
                }
            }
        }
        return null;
    }
    
    public ItemStack getConversionStack(final ItemStack stack) {
        if (!stack.func_190926_b()) {
            final IBreedingSystem system = this.getConversionSystem(stack);
            if (system != null) {
                return system.getConversionStack(stack);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Nullable
    public IIndividual getConversion(final ItemStack stack) {
        final IBreedingSystem system = this.getConversionSystem(stack);
        return (system == null) ? null : system.getConversion(stack);
    }
    
    @SubscribeEvent
    public void onWorldLoad(final WorldEvent.Load event) {
        this.refreshData();
    }
    
    private void refreshData() {
        this.loadAlleles();
        for (final IBreedingSystem system : Binnie.GENETICS.getActiveSystems()) {
            system.calculateArrays();
        }
    }
    
    private void loadAlleles() {
        this.invalidChromosomeTypes.clear();
        for (final IBreedingSystem system : this.BREEDING_SYSTEMS.values()) {
            final ISpeciesRoot root = system.getSpeciesRoot();
            final Map<IChromosomeType, List<IAllele>> chromosomeMap = new LinkedHashMap<IChromosomeType, List<IAllele>>();
            for (final IChromosomeType chromosome : root.getKaryotype()) {
                final TreeSet<IAllele> alleles = new TreeSet<IAllele>(new ComparatorAllele());
                for (final IIndividual individual : root.getIndividualTemplates()) {
                    final IGenome genome = individual.getGenome();
                    final IAllele activeAllele = genome.getActiveAllele(chromosome);
                    final IAllele inactiveAllele = genome.getInactiveAllele(chromosome);
                    if (chromosome.getAlleleClass().isInstance(activeAllele)) {
                        alleles.add(activeAllele);
                    }
                    if (!chromosome.getAlleleClass().isInstance(inactiveAllele)) {
                        continue;
                    }
                    alleles.add(inactiveAllele);
                }
                system.addExtraAlleles(chromosome, alleles);
                if (alleles.size() == 0) {
                    this.invalidChromosomeTypes.add(chromosome);
                }
                else {
                    final List<IAllele> alleleList = new ArrayList<IAllele>(alleles);
                    chromosomeMap.put(chromosome, alleleList);
                }
            }
            this.chromosomeArray.put(root, chromosomeMap);
        }
    }
    
    public Map<IChromosomeType, List<IAllele>> getChromosomeMap(final ISpeciesRoot root) {
        return this.chromosomeArray.get(root);
    }
    
    public Collection<IChromosomeType> getActiveChromosomes(final ISpeciesRoot root) {
        return this.getChromosomeMap(root).keySet();
    }
    
    public boolean isInvalidChromosome(final IChromosomeType type) {
        return this.invalidChromosomeTypes.contains(type);
    }
    
    static class ComparatorAllele implements Comparator<IAllele>
    {
        @Override
        public int compare(final IAllele o1, final IAllele o2) {
            if (o1 == null || o2 == null) {
                throw new NullPointerException("Allele is null!");
            }
            if (o1 instanceof IAlleleFloat && o2 instanceof IAlleleFloat) {
                return Float.compare(((IAlleleFloat)o1).getValue(), ((IAlleleFloat)o2).getValue());
            }
            if (o1.getClass().equals(IAlleleInteger.class) && o2.getClass().equals(IAlleleInteger.class)) {
                return Integer.compare(((IAlleleInteger)o1).getValue(), ((IAlleleInteger)o2).getValue());
            }
            if (o1.getAlleleName() != null && o2.getAlleleName() != null) {
                return o1.getAlleleName().compareTo(o2.getAlleleName());
            }
            return o1.getUID().compareTo(o2.getUID());
        }
    }
}
