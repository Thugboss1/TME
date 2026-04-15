// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.mutations;

import com.google.common.base.MoreObjects;
import java.util.Iterator;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.BiomeDictionary;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import java.util.Collection;
import java.util.ArrayList;
import forestry.api.genetics.IMutationCondition;
import java.util.List;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IMutationBuilder;
import forestry.api.genetics.IMutation;

public abstract class Mutation implements IMutation, IMutationBuilder
{
    private final int chance;
    private final IAlleleSpecies species0;
    private final IAlleleSpecies species1;
    private final IAllele[] template;
    private final List<IMutationCondition> mutationConditions;
    private final List<String> specialConditions;
    private boolean isSecret;
    
    protected Mutation(final IAlleleSpecies species0, final IAlleleSpecies species1, final IAllele[] template, final int chance) {
        this.mutationConditions = new ArrayList<IMutationCondition>();
        this.specialConditions = new ArrayList<String>();
        this.isSecret = false;
        this.species0 = species0;
        this.species1 = species1;
        this.template = template;
        this.chance = chance;
    }
    
    @Override
    public Collection<String> getSpecialConditions() {
        return this.specialConditions;
    }
    
    @Override
    public Mutation setIsSecret() {
        this.isSecret = true;
        return this;
    }
    
    @Override
    public Mutation restrictTemperature(final EnumTemperature temperature) {
        return this.restrictTemperature(temperature, temperature);
    }
    
    @Override
    public Mutation restrictTemperature(final EnumTemperature minTemperature, final EnumTemperature maxTemperature) {
        final IMutationCondition mutationCondition = new MutationConditionTemperature(minTemperature, maxTemperature);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation restrictHumidity(final EnumHumidity humidity) {
        return this.restrictHumidity(humidity, humidity);
    }
    
    @Override
    public Mutation restrictHumidity(final EnumHumidity minHumidity, final EnumHumidity maxHumidity) {
        final IMutationCondition mutationCondition = new MutationConditionHumidity(minHumidity, maxHumidity);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation restrictBiomeType(final BiomeDictionary.Type... types) {
        final IMutationCondition mutationCondition = new MutationConditionBiome(types);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation requireDay() {
        final IMutationCondition mutationCondition = new MutationConditionDaytime(true);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation requireNight() {
        final IMutationCondition mutationCondition = new MutationConditionDaytime(false);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation restrictDateRange(final int startMonth, final int startDay, final int endMonth, final int endDay) {
        final IMutationCondition mutationCondition = new MutationConditionTimeLimited(startMonth, startDay, endMonth, endDay);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation requireResource(final IBlockState... acceptedBlockStates) {
        final IMutationCondition mutationCondition = new MutationConditionRequiresResource(acceptedBlockStates);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation requireResource(final String oreName) {
        final IMutationCondition mutationCondition = new MutationConditionRequiresResource(oreName);
        return this.addMutationCondition(mutationCondition);
    }
    
    @Override
    public Mutation addMutationCondition(final IMutationCondition mutationCondition) {
        this.mutationConditions.add(mutationCondition);
        this.specialConditions.add(mutationCondition.getDescription());
        return this;
    }
    
    protected float getChance(final World world, final BlockPos pos, final IAllele allele0, final IAllele allele1, final IGenome genome0, final IGenome genome1, final IClimateProvider climate) {
        float mutationChance = (float)this.chance;
        for (final IMutationCondition mutationCondition : this.mutationConditions) {
            mutationChance *= mutationCondition.getChance(world, pos, allele0, allele1, genome0, genome1, climate);
            if (mutationChance == 0.0f) {
                return 0.0f;
            }
        }
        return mutationChance;
    }
    
    @Override
    public IAlleleSpecies getAllele0() {
        return this.species0;
    }
    
    @Override
    public IAlleleSpecies getAllele1() {
        return this.species1;
    }
    
    @Override
    public float getBaseChance() {
        return (float)this.chance;
    }
    
    @Override
    public IAllele[] getTemplate() {
        return this.template;
    }
    
    @Override
    public boolean isPartner(final IAllele allele) {
        return this.species0.getUID().equals(allele.getUID()) || this.species1.getUID().equals(allele.getUID());
    }
    
    @Override
    public IAllele getPartner(final IAllele allele) {
        if (this.species0.getUID().equals(allele.getUID())) {
            return this.species1;
        }
        if (this.species1.getUID().equals(allele.getUID())) {
            return this.species0;
        }
        throw new IllegalArgumentException("Tried to get partner for allele that is not part of this mutation.");
    }
    
    @Override
    public boolean isSecret() {
        return this.isSecret;
    }
    
    @Override
    public String toString() {
        final MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper((Object)this).add("first", (Object)this.species0).add("second", (Object)this.species1).add("result", (Object)this.template[0]);
        if (!this.specialConditions.isEmpty()) {
            stringHelper.add("conditions", (Object)this.getSpecialConditions());
        }
        return stringHelper.toString();
    }
}
