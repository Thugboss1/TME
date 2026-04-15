// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.IBreedingTracker;
import java.util.List;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IMutation;
import java.util.ArrayList;
import forestry.api.genetics.IAllele;
import net.minecraft.util.NonNullList;
import forestry.api.genetics.IIndividual;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.core.utils.GeneticsUtil;
import java.util.Iterator;
import net.minecraft.item.Item;
import forestry.apiculture.items.ItemRegistryApiculture;
import forestry.core.utils.ItemStackUtil;
import java.util.Map;
import forestry.apiculture.ModuleApiculture;
import forestry.modules.ModuleHelper;
import net.minecraft.item.ItemStack;
import forestry.core.utils.Translator;
import javax.annotation.Nullable;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.IClassification;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAlleleSpeciesBuilder;

public abstract class AlleleSpecies extends Allele implements IAlleleSpeciesBuilder, IAlleleSpecies
{
    private final String binomial;
    private final String authority;
    private final String description;
    private final IClassification branch;
    private boolean hasEffect;
    private boolean isSecret;
    private boolean isCounted;
    private EnumTemperature climate;
    private EnumHumidity humidity;
    @Nullable
    private Integer complexityOverride;
    
    protected AlleleSpecies(final String modId, final String uid, final String unlocalizedName, final String authority, final String unlocalizedDescription, final boolean isDominant, final IClassification branch, final String binomial) {
        super(modId, uid, unlocalizedName, isDominant);
        this.hasEffect = false;
        this.isSecret = false;
        this.isCounted = true;
        this.climate = EnumTemperature.NORMAL;
        this.humidity = EnumHumidity.NORMAL;
        this.complexityOverride = null;
        this.branch = branch;
        this.binomial = binomial;
        this.description = Translator.translateToLocal(unlocalizedDescription);
        this.authority = authority;
    }
    
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public float getResearchSuitability(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return 0.0f;
        }
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
            final Item item = itemstack.func_77973_b();
            if (beeItems.honeyDrop == item) {
                return 0.5f;
            }
            if (beeItems.honeydew == item) {
                return 0.7f;
            }
            if (beeItems.beeComb == item) {
                return 0.4f;
            }
        }
        if (this.getRoot().isMember(itemstack)) {
            return 1.0f;
        }
        for (final Map.Entry<ItemStack, Float> entry : this.getRoot().getResearchCatalysts().entrySet()) {
            if (ItemStackUtil.isIdenticalItem(entry.getKey(), itemstack)) {
                return entry.getValue();
            }
        }
        return 0.0f;
    }
    
    @Override
    public int getComplexity() {
        if (this.complexityOverride != null) {
            return this.complexityOverride;
        }
        return GeneticsUtil.getResearchComplexity(this, this.getRoot().getSpeciesChromosomeType());
    }
    
    @Override
    public void setComplexity(final int complexity) {
        this.complexityOverride = complexity;
    }
    
    @Override
    public NonNullList<ItemStack> getResearchBounty(final World world, final GameProfile researcher, final IIndividual individual, final int bountyLevel) {
        if (world.field_73012_v.nextFloat() < bountyLevel / 16.0f) {
            final List<? extends IMutation> allMutations = this.getRoot().getCombinations(this);
            if (!allMutations.isEmpty()) {
                final List<IMutation> unresearchedMutations = new ArrayList<IMutation>();
                final IBreedingTracker tracker = individual.getGenome().getSpeciesRoot().getBreedingTracker(world, researcher);
                for (final IMutation mutation : allMutations) {
                    if (!tracker.isResearched(mutation)) {
                        unresearchedMutations.add(mutation);
                    }
                }
                IMutation chosenMutation;
                if (!unresearchedMutations.isEmpty()) {
                    chosenMutation = unresearchedMutations.get(world.field_73012_v.nextInt(unresearchedMutations.size()));
                }
                else {
                    chosenMutation = (IMutation)allMutations.get(world.field_73012_v.nextInt(allMutations.size()));
                }
                final ItemStack researchNote = AlleleManager.alleleRegistry.getMutationNoteStack(researcher, chosenMutation);
                final NonNullList<ItemStack> bounty = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                bounty.add((Object)researchNote);
                return bounty;
            }
        }
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return this.climate;
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return this.humidity;
    }
    
    @Override
    public boolean hasEffect() {
        return this.hasEffect;
    }
    
    @Override
    public boolean isSecret() {
        return this.isSecret;
    }
    
    @Override
    public boolean isCounted() {
        return this.isCounted;
    }
    
    @Override
    public String getBinomial() {
        return this.binomial;
    }
    
    @Override
    public String getAuthority() {
        return this.authority;
    }
    
    @Override
    public IClassification getBranch() {
        return this.branch;
    }
    
    @Override
    public IAlleleSpeciesBuilder setTemperature(final EnumTemperature temperature) {
        this.climate = temperature;
        return this;
    }
    
    @Override
    public IAlleleSpeciesBuilder setHumidity(final EnumHumidity humidity) {
        this.humidity = humidity;
        return this;
    }
    
    @Override
    public IAlleleSpeciesBuilder setHasEffect() {
        this.hasEffect = true;
        return this;
    }
    
    @Override
    public IAlleleSpeciesBuilder setIsSecret() {
        this.isSecret = true;
        return this;
    }
    
    @Override
    public IAlleleSpeciesBuilder setIsNotCounted() {
        this.isCounted = false;
        return this;
    }
}
