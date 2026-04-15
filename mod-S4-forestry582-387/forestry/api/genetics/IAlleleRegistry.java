// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import com.mojang.authlib.GameProfile;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.Map;

public interface IAlleleRegistry
{
    void registerSpeciesRoot(final ISpeciesRoot p0);
    
    Map<String, ISpeciesRoot> getSpeciesRoot();
    
    @Nullable
    ISpeciesRoot getSpeciesRoot(final String p0);
    
    @Nullable
    ISpeciesRoot getSpeciesRoot(final ItemStack p0);
    
    @Nullable
    ISpeciesRoot getSpeciesRoot(final Class<? extends IIndividual> p0);
    
    ISpeciesRoot getSpeciesRoot(final IIndividual p0);
    
    boolean isIndividual(final ItemStack p0);
    
    @Nullable
    IIndividual getIndividual(final ItemStack p0);
    
    Map<String, IAllele> getRegisteredAlleles();
    
    Collection<IAllele> getRegisteredAlleles(final IChromosomeType p0);
    
    void registerAllele(final IAllele p0, final IChromosomeType... p1);
    
    void addValidAlleleTypes(final IAllele p0, final IChromosomeType... p1);
    
    Map<String, IAllele> getDeprecatedAlleleReplacements();
    
    void registerDeprecatedAlleleReplacement(final String p0, final IAllele p1);
    
    @Nullable
    IAllele getAllele(final String p0);
    
    Collection<IChromosomeType> getChromosomeTypes(final IAllele p0);
    
    Map<String, IClassification> getRegisteredClassifications();
    
    void registerClassification(final IClassification p0);
    
    IClassification createAndRegisterClassification(final IClassification.EnumClassLevel p0, final String p1, final String p2);
    
    IClassification createAndRegisterClassification(final IClassification.EnumClassLevel p0, final String p1, final String p2, final IClassification... p3);
    
    IClassification getClassification(final String p0);
    
    Map<String, IFruitFamily> getRegisteredFruitFamilies();
    
    void registerFruitFamily(final IFruitFamily p0);
    
    IFruitFamily getFruitFamily(final String p0);
    
    void registerAlleleHandler(final IAlleleHandler p0);
    
    void blacklistAllele(final String p0);
    
    Collection<String> getAlleleBlacklist();
    
    boolean isBlacklisted(final String p0);
    
    ItemStack getSpeciesNoteStack(final GameProfile p0, final IAlleleSpecies p1);
    
    ItemStack getMutationNoteStack(final GameProfile p0, final IMutation p1);
}
