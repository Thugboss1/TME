// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.collection.immutable.List$;
import scala.Function1;
import net.bdew.gendustry.config.loader.TuningLoader$;
import scala.Function0;
import forestry.api.genetics.AlleleManager;
import scala.Option$;
import forestry.api.apiculture.IAlleleBeeSpecies;
import scala.runtime.BoxesRunTime;
import scala.PartialFunction;
import scala.collection.Iterable$;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.gendustry.config.Tuning$;
import scala.collection.TraversableOnce;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import scala.collection.immutable.List;
import forestry.api.genetics.IAlleleRegistry;

public final class CustomContent$
{
    public static final CustomContent$ MODULE$;
    private final IAlleleRegistry reg;
    private List<BeeSpecies> mySpecies;
    
    static {
        new CustomContent$();
    }
    
    public IAlleleRegistry reg() {
        return this.reg;
    }
    
    public List<BeeSpecies> mySpecies() {
        return this.mySpecies;
    }
    
    public void mySpecies_$eq(final List<BeeSpecies> x$1) {
        this.mySpecies = x$1;
    }
    
    public void registerBranches() {
        Gendustry$.MODULE$.logDebug("Registering branches", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        final int added = ((TraversableOnce)Tuning$.MODULE$.getOrAddSection("Branches").filterType((Class)ConfigSection.class).collect((PartialFunction)new CustomContent$$anonfun.CustomContent$$anonfun$1(), Iterable$.MODULE$.canBuildFrom())).size();
        Gendustry$.MODULE$.logInfo("Registered %d branches", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(added) }));
    }
    
    public void registerSpecies() {
        Gendustry$.MODULE$.logDebug("Registering bees", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        final int added = ((TraversableOnce)Tuning$.MODULE$.getOrAddSection("Bees").filterType((Class)ConfigSection.class).collect((PartialFunction)new CustomContent$$anonfun.CustomContent$$anonfun$2(), Iterable$.MODULE$.canBuildFrom())).size();
        Gendustry$.MODULE$.logInfo("Registered %d bees", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(added) }));
    }
    
    public IAlleleBeeSpecies lookupBeeSpecies(final String uid) {
        return (IAlleleBeeSpecies)Option$.MODULE$.apply((Object)AlleleManager.alleleRegistry.getAllele(uid)).getOrElse((Function0)new CustomContent$$anonfun$lookupBeeSpecies.CustomContent$$anonfun$lookupBeeSpecies$1(uid));
    }
    
    public void registerMutations() {
        Gendustry$.MODULE$.logDebug("Registering mutations", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        final int added = TuningLoader$.MODULE$.loader().mutations().count((Function1)new CustomContent$$anonfun.CustomContent$$anonfun$3());
        Gendustry$.MODULE$.logInfo("Registered %d mutations", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(added) }));
    }
    
    public void registerTemplates() {
        this.mySpecies().foreach((Function1)new CustomContent$$anonfun$registerTemplates.CustomContent$$anonfun$registerTemplates$1());
    }
    
    private CustomContent$() {
        MODULE$ = this;
        this.reg = AlleleManager.alleleRegistry;
        this.mySpecies = (List<BeeSpecies>)List$.MODULE$.empty();
    }
}
