// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import scala.math.Ordering;
import scala.collection.SortedSet$;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.collection.mutable.Map$;
import scala.collection.GenTraversableOnce;
import java.util.Collection;
import net.bdew.lib.Misc$;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import forestry.api.genetics.AlleleManager;
import scala.collection.JavaConversions$;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.bdew.gendustry.forestry.GeneSampleInfo;
import forestry.api.genetics.IMutation;
import scala.collection.SortedSet;
import forestry.api.genetics.IAlleleSpecies;
import scala.collection.mutable.Map;

public final class GeneticsCache$
{
    public static final GeneticsCache$ MODULE$;
    private final Map<IAlleleSpecies, SortedSet<IMutation>> speciesResultMutations;
    private final Map<IAlleleSpecies, SortedSet<IMutation>> speciesUsedMutations;
    private final Map<GeneSampleInfo, SortedSet<IAlleleSpecies>> speciesChromosomes;
    private scala.collection.immutable.SortedSet<GeneSampleInfo> geneSamples;
    
    static {
        new GeneticsCache$();
    }
    
    public Map<IAlleleSpecies, SortedSet<IMutation>> speciesResultMutations() {
        return this.speciesResultMutations;
    }
    
    public Map<IAlleleSpecies, SortedSet<IMutation>> speciesUsedMutations() {
        return this.speciesUsedMutations;
    }
    
    public Map<GeneSampleInfo, SortedSet<IAlleleSpecies>> speciesChromosomes() {
        return this.speciesChromosomes;
    }
    
    public scala.collection.immutable.SortedSet<GeneSampleInfo> geneSamples() {
        return this.geneSamples;
    }
    
    public void geneSamples_$eq(final scala.collection.immutable.SortedSet<GeneSampleInfo> x$1) {
        this.geneSamples = x$1;
    }
    
    public void load() {
        Gendustry$.MODULE$.logInfo("Preparing genetics cache ...", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        JavaConversions$.MODULE$.mapAsScalaMap(AlleleManager.alleleRegistry.getSpeciesRoot()).withFilter((Function1)new GeneticsCache$$anonfun$load.GeneticsCache$$anonfun$load$1()).foreach((Function1)new GeneticsCache$$anonfun$load.GeneticsCache$$anonfun$load$2());
        Gendustry$.MODULE$.logDebug("Mutations with multiple results from a single combination:", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        Gendustry$.MODULE$.logDebug("(This is not an error, no need to report it to anybody)", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        this.speciesUsedMutations().foreach((Function1)new GeneticsCache$$anonfun$load.GeneticsCache$$anonfun$load$3());
        Gendustry$.MODULE$.logInfo("Cached %d mutation outputs", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(this.speciesResultMutations().size()) }));
        Gendustry$.MODULE$.logInfo("Cached %d mutation inputs", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(this.speciesUsedMutations().size()) }));
        Misc$.MODULE$.filterType(JavaConversions$.MODULE$.collectionAsScalaIterable((Collection)AlleleManager.alleleRegistry.getRegisteredAlleles().values()), (Class)IAlleleSpecies.class).foreach((Function1)new GeneticsCache$$anonfun$load.GeneticsCache$$anonfun$load$4());
        this.geneSamples_$eq((scala.collection.immutable.SortedSet<GeneSampleInfo>)this.geneSamples().$plus$plus((GenTraversableOnce)this.speciesChromosomes().keys()));
        Gendustry$.MODULE$.logInfo("Cached %d chromosomes", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(this.speciesChromosomes().size()) }));
    }
    
    private GeneticsCache$() {
        MODULE$ = this;
        this.speciesResultMutations = (Map<IAlleleSpecies, SortedSet<IMutation>>)Map$.MODULE$.empty().withDefault((Function1)new Serializable() {
            public final scala.collection.immutable.SortedSet<IMutation> apply(final IAlleleSpecies x) {
                return (scala.collection.immutable.SortedSet<IMutation>)SortedSet$.MODULE$.empty((Ordering)GeneticsCache$MutationOrdering$.MODULE$);
            }
        });
        this.speciesUsedMutations = (Map<IAlleleSpecies, SortedSet<IMutation>>)Map$.MODULE$.empty().withDefault((Function1)new Serializable() {
            public final scala.collection.immutable.SortedSet<IMutation> apply(final IAlleleSpecies x) {
                return (scala.collection.immutable.SortedSet<IMutation>)SortedSet$.MODULE$.empty((Ordering)GeneticsCache$MutationOrdering$.MODULE$);
            }
        });
        this.speciesChromosomes = (Map<GeneSampleInfo, SortedSet<IAlleleSpecies>>)Map$.MODULE$.empty().withDefault((Function1)new Serializable() {
            public final scala.collection.immutable.SortedSet<IAlleleSpecies> apply(final GeneSampleInfo x) {
                return (scala.collection.immutable.SortedSet<IAlleleSpecies>)SortedSet$.MODULE$.empty((Ordering)GeneticsCache$SpeciesOrdering$.MODULE$);
            }
        });
        this.geneSamples = (scala.collection.immutable.SortedSet<GeneSampleInfo>)SortedSet$.MODULE$.empty((Ordering)GeneticsCache.GeneticsCache$SampleOrdering$.MODULE$);
    }
}
