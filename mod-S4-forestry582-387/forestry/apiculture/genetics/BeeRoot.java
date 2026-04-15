// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IGenome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IDatabasePlugin;
import forestry.api.genetics.IAlyzerPlugin;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.apiculture.BeeHousingListener;
import forestry.api.apiculture.IBeeListener;
import forestry.apiculture.BeeHousingModifier;
import forestry.api.apiculture.IBeeModifier;
import forestry.apiculture.BeekeepingLogic;
import forestry.api.apiculture.IBeekeepingLogic;
import forestry.api.apiculture.IBeeHousing;
import net.minecraft.world.storage.WorldSavedData;
import java.util.Locale;
import forestry.api.apiculture.IApiaristTracker;
import forestry.core.utils.Log;
import com.mojang.authlib.GameProfile;
import forestry.api.genetics.IMutation;
import java.util.Collections;
import forestry.api.apiculture.BeeManager;
import forestry.api.genetics.IChromosome;
import net.minecraft.world.World;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.item.Item;
import forestry.apiculture.items.ItemRegistryApiculture;
import net.minecraft.nbt.NBTTagCompound;
import forestry.apiculture.ModuleApiculture;
import forestry.api.apiculture.EnumBeeType;
import com.google.common.base.Preconditions;
import forestry.api.genetics.ISpeciesType;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.genetics.IAllele;
import java.util.Map;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IIndividual;
import java.util.ArrayList;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBeekeepingMode;
import forestry.api.apiculture.IBeeMutation;
import forestry.api.apiculture.IBee;
import java.util.List;
import forestry.api.apiculture.IBeeRoot;
import forestry.core.genetics.SpeciesRoot;

public class BeeRoot extends SpeciesRoot implements IBeeRoot
{
    private static int beeSpeciesCount;
    private static final List<IBee> beeTemplates;
    private static final List<IBeeMutation> beeMutations;
    public static final String UID = "rootBees";
    private final List<IBeekeepingMode> beekeepingModes;
    @Nullable
    private static IBeekeepingMode activeBeekeepingMode;
    
    public BeeRoot() {
        this.beekeepingModes = new ArrayList<IBeekeepingMode>();
    }
    
    @Override
    public String getUID() {
        return "rootBees";
    }
    
    @Override
    public Class<? extends IIndividual> getMemberClass() {
        return IBee.class;
    }
    
    @Override
    public int getSpeciesCount() {
        if (BeeRoot.beeSpeciesCount < 0) {
            BeeRoot.beeSpeciesCount = 0;
            for (final Map.Entry<String, IAllele> entry : AlleleManager.alleleRegistry.getRegisteredAlleles().entrySet()) {
                if (entry.getValue() instanceof IAlleleBeeSpecies && entry.getValue().isCounted()) {
                    ++BeeRoot.beeSpeciesCount;
                }
            }
        }
        return BeeRoot.beeSpeciesCount;
    }
    
    @Override
    public boolean isMember(final ItemStack stack) {
        return this.getType(stack) != null;
    }
    
    @Override
    public boolean isMember(final ItemStack stack, final ISpeciesType type) {
        return this.getType(stack) == type;
    }
    
    @Override
    public boolean isMember(final IIndividual individual) {
        return individual instanceof IBee;
    }
    
    @Override
    public ItemStack getMemberStack(final IIndividual individual, final ISpeciesType type) {
        Preconditions.checkArgument(individual instanceof IBee, (Object)"individual is not a bee");
        Preconditions.checkArgument(type instanceof EnumBeeType, (Object)"type is not an EnumBeeType");
        final ItemRegistryApiculture apicultureItems = ModuleApiculture.getItems();
        final IBee bee = (IBee)individual;
        Item beeItem = null;
        switch ((EnumBeeType)type) {
            case QUEEN: {
                beeItem = apicultureItems.beeQueenGE;
                if (bee.getMate() == null) {
                    bee.mate(bee);
                    break;
                }
                break;
            }
            case PRINCESS: {
                beeItem = apicultureItems.beePrincessGE;
                break;
            }
            case DRONE: {
                beeItem = apicultureItems.beeDroneGE;
                break;
            }
            case LARVAE: {
                beeItem = apicultureItems.beeLarvaeGE;
                break;
            }
            default: {
                throw new RuntimeException("Cannot instantiate a bee of type " + type);
            }
        }
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        bee.writeToNBT(nbttagcompound);
        final ItemStack beeStack = new ItemStack(beeItem);
        beeStack.func_77982_d(nbttagcompound);
        return beeStack;
    }
    
    @Nullable
    @Override
    public EnumBeeType getType(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        final ItemRegistryApiculture apicultureItems = ModuleApiculture.getItems();
        if (apicultureItems.beeDroneGE == item) {
            return EnumBeeType.DRONE;
        }
        if (apicultureItems.beePrincessGE == item) {
            return EnumBeeType.PRINCESS;
        }
        if (apicultureItems.beeQueenGE == item) {
            return EnumBeeType.QUEEN;
        }
        if (apicultureItems.beeLarvaeGE == item) {
            return EnumBeeType.LARVAE;
        }
        return null;
    }
    
    @Override
    public EnumBeeType getIconType() {
        return EnumBeeType.DRONE;
    }
    
    @Override
    public ISpeciesType[] getTypes() {
        return EnumBeeType.values();
    }
    
    @Override
    public ISpeciesType getTypeForMutation(final int position) {
        switch (position) {
            case 0: {
                return EnumBeeType.PRINCESS;
            }
            case 1: {
                return EnumBeeType.DRONE;
            }
            case 2: {
                return EnumBeeType.QUEEN;
            }
            default: {
                return this.getIconType();
            }
        }
    }
    
    @Override
    public boolean isDrone(final ItemStack stack) {
        return this.getType(stack) == EnumBeeType.DRONE;
    }
    
    @Override
    public boolean isMated(final ItemStack stack) {
        if (this.getType(stack) != EnumBeeType.QUEEN) {
            return false;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        return nbt != null && nbt.func_74764_b("Mate");
    }
    
    @Nullable
    @Override
    public IBee getMember(final ItemStack stack) {
        if (!this.isMember(stack) || stack.func_77978_p() == null) {
            return null;
        }
        return new Bee(stack.func_77978_p());
    }
    
    @Override
    public IBee getMember(final NBTTagCompound compound) {
        return new Bee(compound);
    }
    
    @Override
    public IBee getBee(final IBeeGenome genome) {
        return new Bee(genome);
    }
    
    @Override
    public IBee getBee(final World world, final IBeeGenome genome, final IBee mate) {
        return new Bee(genome, mate);
    }
    
    @Override
    public IBeeGenome templateAsGenome(final IAllele[] template) {
        final IChromosome[] chromosomes = this.templateAsChromosomes(template);
        return new BeeGenome(chromosomes);
    }
    
    @Override
    public IBeeGenome templateAsGenome(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new BeeGenome(this.templateAsChromosomes(templateActive, templateInactive));
    }
    
    @Override
    public IBee templateAsIndividual(final IAllele[] template) {
        return new Bee(this.templateAsGenome(template));
    }
    
    @Override
    public IBee templateAsIndividual(final IAllele[] templateActive, final IAllele[] templateInactive) {
        return new Bee(this.templateAsGenome(templateActive, templateInactive));
    }
    
    @Override
    public List<IBee> getIndividualTemplates() {
        return BeeRoot.beeTemplates;
    }
    
    @Override
    public void registerTemplate(final String identifier, final IAllele[] template) {
        final IBeeGenome beeGenome = BeeManager.beeRoot.templateAsGenome(template);
        final IBee bee = new Bee(beeGenome);
        BeeRoot.beeTemplates.add(bee);
        this.speciesTemplates.put(identifier, template);
    }
    
    @Override
    public IAllele[] getDefaultTemplate() {
        return BeeDefinition.FOREST.getTemplate();
    }
    
    @Override
    public List<IBeeMutation> getMutations(final boolean shuffle) {
        if (shuffle) {
            Collections.shuffle(BeeRoot.beeMutations);
        }
        return BeeRoot.beeMutations;
    }
    
    @Override
    public void registerMutation(final IMutation mutation) {
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getTemplate()[0].getUID())) {
            return;
        }
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getAllele0().getUID())) {
            return;
        }
        if (AlleleManager.alleleRegistry.isBlacklisted(mutation.getAllele1().getUID())) {
            return;
        }
        BeeRoot.beeMutations.add((IBeeMutation)mutation);
    }
    
    @Override
    public void resetBeekeepingMode() {
        BeeRoot.activeBeekeepingMode = null;
    }
    
    @Override
    public List<IBeekeepingMode> getBeekeepingModes() {
        return this.beekeepingModes;
    }
    
    @Override
    public IBeekeepingMode getBeekeepingMode(final World world) {
        if (BeeRoot.activeBeekeepingMode != null) {
            return BeeRoot.activeBeekeepingMode;
        }
        final IApiaristTracker tracker = this.getBreedingTracker(world, null);
        final String modeName = tracker.getModeName();
        final IBeekeepingMode mode = this.getBeekeepingMode(modeName);
        Preconditions.checkNotNull((Object)mode);
        this.setBeekeepingMode(world, mode);
        Log.debug("Set beekeeping mode for a world to " + mode, new Object[0]);
        return BeeRoot.activeBeekeepingMode;
    }
    
    @Override
    public void registerBeekeepingMode(final IBeekeepingMode mode) {
        this.beekeepingModes.add(mode);
    }
    
    @Override
    public void setBeekeepingMode(final World world, final IBeekeepingMode mode) {
        Preconditions.checkNotNull((Object)world);
        Preconditions.checkNotNull((Object)mode);
        BeeRoot.activeBeekeepingMode = mode;
        this.getBreedingTracker(world, null).setModeName(mode.getName());
    }
    
    @Override
    public IBeekeepingMode getBeekeepingMode(final String name) {
        for (final IBeekeepingMode mode : this.beekeepingModes) {
            if (mode.getName().equals(name) || mode.getName().equals(name.toLowerCase(Locale.ENGLISH))) {
                return mode;
            }
        }
        Log.debug("Failed to find a beekeeping mode called '{}', reverting to fallback.", name);
        return this.beekeepingModes.get(0);
    }
    
    @Override
    public IApiaristTracker getBreedingTracker(final World world, @Nullable final GameProfile player) {
        final String filename = "ApiaristTracker." + ((player == null) ? "common" : player.getId());
        ApiaristTracker tracker = (ApiaristTracker)world.func_72943_a((Class)ApiaristTracker.class, filename);
        if (tracker == null) {
            tracker = new ApiaristTracker(filename);
            world.func_72823_a(filename, (WorldSavedData)tracker);
        }
        tracker.setUsername(player);
        tracker.setWorld(world);
        return tracker;
    }
    
    @Override
    public IBeekeepingLogic createBeekeepingLogic(final IBeeHousing housing) {
        return new BeekeepingLogic(housing);
    }
    
    @Override
    public IBeeModifier createBeeHousingModifier(final IBeeHousing housing) {
        return new BeeHousingModifier(housing);
    }
    
    @Override
    public IBeeListener createBeeHousingListener(final IBeeHousing housing) {
        return new BeeHousingListener(housing);
    }
    
    @Override
    public IChromosomeType[] getKaryotype() {
        return EnumBeeChromosome.values();
    }
    
    @Override
    public IChromosomeType getSpeciesChromosomeType() {
        return EnumBeeChromosome.SPECIES;
    }
    
    @Override
    public IAlyzerPlugin getAlyzerPlugin() {
        return BeeAlyzerPlugin.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IDatabasePlugin getSpeciesPlugin() {
        return BeePlugin.INSTANCE;
    }
    
    static {
        BeeRoot.beeSpeciesCount = -1;
        beeTemplates = new ArrayList<IBee>();
        beeMutations = new ArrayList<IBeeMutation>();
    }
}
