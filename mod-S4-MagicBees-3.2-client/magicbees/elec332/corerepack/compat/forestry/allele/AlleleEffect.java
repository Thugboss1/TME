// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.elec332.corerepack.compat.forestry.allele;

import java.util.function.Predicate;
import net.minecraft.util.EntitySelectors;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import magicbees.elec332.corerepack.compat.forestry.bee.ForestryBeeEffects;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IChromosomeType;
import net.minecraft.util.ResourceLocation;
import forestry.api.apiculture.IAlleleBeeEffect;

public abstract class AlleleEffect extends AbstractAllele implements IAlleleBeeEffect
{
    private boolean combinable;
    
    public AlleleEffect(final ResourceLocation rl) {
        super(rl, new IChromosomeType[] { (IChromosomeType)EnumBeeChromosome.EFFECT });
    }
    
    public AlleleEffect(final String s) {
        super(s, new IChromosomeType[] { (IChromosomeType)EnumBeeChromosome.EFFECT });
    }
    
    public AlleleEffect(final String uid, final String unlocalizedName) {
        super(uid, unlocalizedName, new IChromosomeType[] { (IChromosomeType)EnumBeeChromosome.EFFECT });
    }
    
    public AlleleEffect setCombinable() {
        this.combinable = true;
        return this;
    }
    
    public abstract IEffectData validateStorage(final IEffectData p0);
    
    public abstract IEffectData doEffect(final IBeeGenome p0, final IEffectData p1, final IBeeHousing p2);
    
    public IEffectData doFX(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        ForestryBeeEffects.effectNone.doFX(genome, storedData, housing);
        return storedData;
    }
    
    public boolean isCombinable() {
        return this.combinable;
    }
    
    public static AxisAlignedBB getBounding(final IBeeGenome genome, final IBeeHousing housing) {
        return forestry.apiculture.genetics.alleles.AlleleEffect.getBounding(genome, housing);
    }
    
    public static <T extends Entity> List<T> getEntitiesInRange(final IBeeGenome genome, final IBeeHousing housing, final Class<T> entityClass) {
        return getEntitiesInRange(genome, housing, entityClass, (Predicate<? super T>)EntitySelectors.field_180132_d);
    }
    
    public static <T extends Entity> List<T> getEntitiesInRange(final IBeeGenome genome, final IBeeHousing housing, final Class<T> entityClass, final Predicate<? super T> predicate) {
        final AxisAlignedBB boundingBox = getBounding(genome, housing);
        return housing.getWorldObj().func_175647_a((Class)entityClass, boundingBox, predicate::test);
    }
}
