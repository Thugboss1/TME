// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import java.util.Arrays;
import net.minecraft.init.MobEffects;
import java.util.Iterator;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import java.util.List;
import forestry.api.apiculture.IAlleleBeeEffect;

public class AlleleEffects
{
    public static final IAlleleBeeEffect effectNone;
    public static final IAlleleBeeEffect effectAggressive;
    public static final IAlleleBeeEffect effectHeroic;
    public static final IAlleleBeeEffect effectBeatific;
    public static final IAlleleBeeEffect effectMiasmic;
    public static final IAlleleBeeEffect effectMisanthrope;
    public static final IAlleleBeeEffect effectGlacial;
    public static final IAlleleBeeEffect effectRadioactive;
    public static final IAlleleBeeEffect effectCreeper;
    public static final IAlleleBeeEffect effectIgnition;
    public static final IAlleleBeeEffect effectExploration;
    public static final IAlleleBeeEffect effectFestiveEaster;
    public static final IAlleleBeeEffect effectSnowing;
    public static final IAlleleBeeEffect effectDrunkard;
    public static final IAlleleBeeEffect effectReanimation;
    public static final IAlleleBeeEffect effectResurrection;
    public static final IAlleleBeeEffect effectRepulsion;
    public static final IAlleleBeeEffect effectFertile;
    public static final IAlleleBeeEffect effectMycophilic;
    private static final List<IAlleleBeeEffect> beeEffects;
    
    public static void registerAlleles() {
        for (final IAlleleBeeEffect beeEffect : AlleleEffects.beeEffects) {
            AlleleManager.alleleRegistry.registerAllele(beeEffect, EnumBeeChromosome.EFFECT);
        }
    }
    
    static {
        beeEffects = Arrays.asList(effectNone = new AlleleEffectNone("none", true), effectAggressive = new AlleleEffectAggressive(), effectHeroic = new AlleleEffectHeroic(), effectBeatific = new AlleleEffectPotion("beatific", false, MobEffects.field_76428_l, 100), effectMiasmic = new AlleleEffectPotion("miasmic", false, MobEffects.field_76436_u, 600, 100, 0.1f), effectMisanthrope = new AlleleEffectMisanthrope(), effectGlacial = new AlleleEffectGlacial(), effectRadioactive = new AlleleEffectRadioactive(), effectCreeper = new AlleleEffectCreeper(), effectIgnition = new AlleleEffectIgnition(), effectExploration = new AlleleEffectExploration(), effectFestiveEaster = new AlleleEffectNone("festiveEaster", true), effectSnowing = new AlleleEffectSnowing(), effectDrunkard = new AlleleEffectPotion("drunkard", false, MobEffects.field_76431_k, 100), effectReanimation = new AlleleEffectResurrection("reanimation", AlleleEffectResurrection.getReanimationList()), effectResurrection = new AlleleEffectResurrection("resurrection", AlleleEffectResurrection.getResurrectionList()), effectRepulsion = new AlleleEffectRepulsion(), effectFertile = new AlleleEffectFertile(), effectMycophilic = new AlleleEffectFungification());
    }
}
