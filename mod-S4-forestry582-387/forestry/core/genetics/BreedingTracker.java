// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Collections;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import forestry.api.core.ForestryEvent;
import forestry.api.genetics.IMutation;
import java.util.Iterator;
import forestry.api.genetics.AlleleManager;
import forestry.core.advancements.SpeciesDiscoveredTrigger;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGenomeTrackerSync;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashSet;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import java.util.Set;
import java.util.Collection;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.world.storage.WorldSavedData;

public abstract class BreedingTracker extends WorldSavedData implements IBreedingTracker
{
    private static final String SPECIES_COUNT_KEY = "SpeciesCount";
    private static final String MUTATIONS_COUNT_KEY = "MutationsCount";
    private static final String RESEARCHED_COUNT_KEY = "ResearchedCount";
    private static final String SPECIES_KEY = "SD";
    private static final String MUTATIONS_KEY = "MD";
    private static final String RESEARCHED_KEY = "RD";
    private static final String MODE_NAME_KEY = "BMS";
    private static final String MUTATION_FORMAT = "%s-%s=%s";
    private static final Collection<String> emptyStringCollection;
    public static final String TYPE_KEY = "TYPE";
    private final Set<String> discoveredSpecies;
    private final Set<String> discoveredMutations;
    private final Set<String> researchedMutations;
    private String modeName;
    @Nullable
    private GameProfile username;
    @Nullable
    private World world;
    
    protected BreedingTracker(final String s, final String defaultModeName) {
        super(s);
        this.discoveredSpecies = new HashSet<String>();
        this.discoveredMutations = new HashSet<String>();
        this.researchedMutations = new HashSet<String>();
        this.modeName = defaultModeName;
    }
    
    public void setUsername(@Nullable final GameProfile username) {
        this.username = username;
    }
    
    public void setWorld(@Nullable final World world) {
        this.world = world;
    }
    
    public String getModeName() {
        return this.modeName;
    }
    
    public void setModeName(final String name) {
        this.modeName = name;
        this.func_76185_a();
    }
    
    protected abstract IBreedingTracker getBreedingTracker(final EntityPlayer p0);
    
    protected abstract String speciesRootUID();
    
    public void synchToPlayer(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP && !(player instanceof FakePlayer)) {
            final IBreedingTracker breedingTracker = this.getBreedingTracker(player);
            final String modeName = breedingTracker.getModeName();
            this.setModeName(modeName);
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            this.encodeToNBT(nbttagcompound);
            final PacketGenomeTrackerSync packet = new PacketGenomeTrackerSync(nbttagcompound);
            NetworkUtil.sendToPlayer(packet, player);
        }
    }
    
    private void syncToPlayer(final Collection<String> discoveredSpecies, final Collection<String> discoveredMutations, final Collection<String> researchedMutations) {
        if (this.world != null && this.username != null && this.username.getName() != null) {
            final EntityPlayer player = this.world.func_72924_a(this.username.getName());
            if (player instanceof EntityPlayerMP && !(player instanceof FakePlayer)) {
                final IBreedingTracker breedingTracker = this.getBreedingTracker(player);
                final String modeName = breedingTracker.getModeName();
                this.setModeName(modeName);
                final NBTTagCompound nbtTagCompound = new NBTTagCompound();
                this.writeToNBT(nbtTagCompound, discoveredSpecies, discoveredMutations, researchedMutations);
                final PacketGenomeTrackerSync packet = new PacketGenomeTrackerSync(nbtTagCompound);
                NetworkUtil.sendToPlayer(packet, player);
                for (final String species : discoveredSpecies) {
                    SpeciesDiscoveredTrigger.INSTANCE.trigger((EntityPlayerMP)player, AlleleManager.alleleRegistry.getAllele(species));
                }
            }
        }
    }
    
    public void decodeFromNBT(final NBTTagCompound nbttagcompound) {
        this.func_76184_a(nbttagcompound);
    }
    
    public void encodeToNBT(final NBTTagCompound nbttagcompound) {
        this.func_189551_b(nbttagcompound);
    }
    
    public void func_76184_a(final NBTTagCompound nbttagcompound) {
        if (nbttagcompound.func_74764_b("BMS")) {
            this.modeName = nbttagcompound.func_74779_i("BMS");
        }
        readValuesFromNBT(nbttagcompound, this.discoveredSpecies, "SpeciesCount", "SD");
        readValuesFromNBT(nbttagcompound, this.discoveredMutations, "MutationsCount", "MD");
        readValuesFromNBT(nbttagcompound, this.researchedMutations, "ResearchedCount", "RD");
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbttagcompound) {
        this.writeToNBT(nbttagcompound, this.discoveredSpecies, this.discoveredMutations, this.researchedMutations);
        return nbttagcompound;
    }
    
    private void writeToNBT(final NBTTagCompound nbtTagCompound, final Collection<String> discoveredSpecies, final Collection<String> discoveredMutations, final Collection<String> researchedMutations) {
        if (this.modeName != null && !this.modeName.isEmpty()) {
            nbtTagCompound.func_74778_a("BMS", this.modeName);
        }
        nbtTagCompound.func_74778_a("TYPE", this.speciesRootUID());
        writeValuesToNBT(nbtTagCompound, discoveredSpecies, "SpeciesCount", "SD");
        writeValuesToNBT(nbtTagCompound, discoveredMutations, "MutationsCount", "MD");
        writeValuesToNBT(nbtTagCompound, researchedMutations, "ResearchedCount", "RD");
    }
    
    private static void readValuesFromNBT(final NBTTagCompound nbttagcompound, final Set<String> values, final String countKey, final String key) {
        if (nbttagcompound.func_74764_b(countKey)) {
            for (int count = nbttagcompound.func_74762_e(countKey), i = 0; i < count; ++i) {
                if (nbttagcompound.func_74764_b(key + i)) {
                    final String value = nbttagcompound.func_74779_i(key + i);
                    if (!value.isEmpty()) {
                        values.add(value);
                    }
                }
            }
        }
    }
    
    private static void writeValuesToNBT(final NBTTagCompound nbttagcompound, final Collection<String> values, final String countKey, final String key) {
        final int count = values.size();
        nbttagcompound.func_74768_a(countKey, count);
        final Iterator<String> iterator = values.iterator();
        for (int i = 0; i < count; ++i) {
            final String value = iterator.next();
            if (value != null && !value.isEmpty()) {
                nbttagcompound.func_74778_a(key + i, value);
            }
        }
    }
    
    private static String getMutationString(final IMutation mutation) {
        final String species0 = mutation.getAllele0().getUID();
        final String species2 = mutation.getAllele1().getUID();
        final String resultSpecies = mutation.getTemplate()[0].getUID();
        return String.format("%s-%s=%s", species0, species2, resultSpecies);
    }
    
    public void registerMutation(final IMutation mutation) {
        final String mutationString = getMutationString(mutation);
        if (!this.discoveredMutations.contains(mutationString)) {
            this.discoveredMutations.add(mutationString);
            this.func_76185_a();
            final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(this.speciesRootUID());
            final ForestryEvent event = new ForestryEvent.MutationDiscovered(speciesRoot, this.username, mutation, this);
            MinecraftForge.EVENT_BUS.post((Event)event);
            this.syncToPlayer(BreedingTracker.emptyStringCollection, Collections.singleton(mutationString), BreedingTracker.emptyStringCollection);
        }
    }
    
    public boolean isDiscovered(final IMutation mutation) {
        final String mutationString = getMutationString(mutation);
        return this.discoveredMutations.contains(mutationString) || this.researchedMutations.contains(mutationString);
    }
    
    public boolean isDiscovered(final IAlleleSpecies species) {
        return this.discoveredSpecies.contains(species.getUID());
    }
    
    public Set<String> getDiscoveredSpecies() {
        return this.discoveredSpecies;
    }
    
    public int getSpeciesBred() {
        return this.discoveredSpecies.size();
    }
    
    public void registerBirth(final IIndividual individual) {
        this.registerSpecies(individual.getGenome().getPrimary());
        this.registerSpecies(individual.getGenome().getSecondary());
    }
    
    public void registerSpecies(final IAlleleSpecies species) {
        if (!this.discoveredSpecies.contains(species.getUID())) {
            this.discoveredSpecies.add(species.getUID());
            final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(this.speciesRootUID());
            final ForestryEvent event = new ForestryEvent.SpeciesDiscovered(speciesRoot, this.username, species, this);
            MinecraftForge.EVENT_BUS.post((Event)event);
            this.syncToPlayer(Collections.singleton(species.getUID()), BreedingTracker.emptyStringCollection, BreedingTracker.emptyStringCollection);
        }
    }
    
    public void researchMutation(final IMutation mutation) {
        final String mutationString = getMutationString(mutation);
        if (!this.researchedMutations.contains(mutationString)) {
            this.researchedMutations.add(mutationString);
            this.func_76185_a();
            this.registerMutation(mutation);
            this.syncToPlayer(BreedingTracker.emptyStringCollection, BreedingTracker.emptyStringCollection, Collections.singleton(mutationString));
        }
    }
    
    public boolean isResearched(final IMutation mutation) {
        final String mutationString = getMutationString(mutation);
        return this.researchedMutations.contains(mutationString);
    }
    
    static {
        emptyStringCollection = Collections.emptyList();
    }
}
