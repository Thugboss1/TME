// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.genetics;

import forestry.api.genetics.ISpeciesType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.api.core.ForestryEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.genetics.IBreedingTracker;
import java.util.TreeSet;
import javax.annotation.Nullable;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.IClassification;
import java.util.List;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IAlleleSpecies;
import java.util.Collection;
import forestry.api.genetics.ISpeciesRoot;

public interface IBreedingSystem
{
    ISpeciesRoot getSpeciesRoot();
    
    Collection<IAlleleSpecies> getAllSpecies();
    
    Collection<IAlleleSpecies> getDiscoveredSpecies(final World p0, final GameProfile p1);
    
    List<IClassification> getAllBranches();
    
    Collection<IClassification> getDiscoveredBranches(final World p0, final GameProfile p1);
    
    List<IMutation> getDiscoveredMutations(final World p0, final GameProfile p1);
    
    List<IMutation> getResultantMutations(final IAlleleSpecies p0);
    
    List<IMutation> getFurtherMutations(final IAlleleSpecies p0);
    
    boolean isMutationDiscovered(final IMutation p0, final World p1, final GameProfile p2);
    
    float getChance(final IMutation p0, final EntityPlayer p1, final IAlleleSpecies p2, final IAlleleSpecies p3);
    
    String getAlleleName(final IChromosomeType p0, final IAllele p1);
    
    String getChromosomeName(final IChromosomeType p0);
    
    String getChromosomeShortName(final IChromosomeType p0);
    
    @Nullable
    IIndividual getConversion(final ItemStack p0);
    
    ItemStack getConversionStack(final ItemStack p0);
    
    @Nullable
    IIndividual getIndividual(final String p0);
    
    void calculateArrays();
    
    void addExtraAlleles(final IChromosomeType p0, final TreeSet<IAllele> p1);
    
    String getDescriptor();
    
    String getIdent();
    
    ItemStack getItemStackRepresentitive();
    
    int getColour();
    
    int getDiscoveredSpeciesCount();
    
    int getTotalSpeciesCount();
    
    float getDiscoveredSpeciesPercentage();
    
    int getTotalSecretCount();
    
    int getDiscoveredSecretCount();
    
    float getDiscoveredBranchPercentage();
    
    int getTotalBranchCount();
    
    int getDiscoveredBranchCount();
    
    String getEpitome();
    
    String getEpitome(final float p0);
    
    Collection<IMutation> getAllMutations();
    
    void calculateAlleles(final ISpeciesRoot p0);
    
    void calculateBranches(final ISpeciesRoot p0);
    
    void calculateMutations(final ISpeciesRoot p0);
    
    boolean isBlacklisted(final IAllele p0);
    
    boolean isMutationDiscovered(final IMutation p0, final IBreedingTracker p1);
    
    boolean isSpeciesDiscovered(final IAlleleSpecies p0, final World p1, final GameProfile p2);
    
    boolean isSpeciesDiscovered(final IAlleleSpecies p0, final IBreedingTracker p1);
    
    boolean isSecret(final IAlleleSpecies p0);
    
    boolean isSecret(final IClassification p0);
    
    Collection<IClassification> getDiscoveredBranches(final IBreedingTracker p0);
    
    Collection<IAlleleSpecies> getDiscoveredSpecies(final IBreedingTracker p0);
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getUndiscoveredIcon();
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getDiscoveredIcon();
    
    Class<? extends IBreedingTracker> getTrackerClass();
    
    @SubscribeEvent
    void onSyncBreedingTracker(final ForestryEvent.SyncedBreedingTracker p0);
    
    void syncTracker(final IBreedingTracker p0);
    
    void onSyncBreedingTracker(final IBreedingTracker p0);
    
    String getName();
    
    boolean isDNAManipulable(final ItemStack p0);
    
    boolean isDNAManipulable(final ISpeciesType p0);
    
    IIndividual getDefaultIndividual();
    
    ISpeciesType getDefaultType();
    
    ISpeciesType[] getActiveTypes();
    
    Collection<IChromosomeType> getActiveKaryotype();
    
    ItemStack getDefaultMember(final String p0);
    
    IFieldKitPlugin getFieldKitPlugin();
}
