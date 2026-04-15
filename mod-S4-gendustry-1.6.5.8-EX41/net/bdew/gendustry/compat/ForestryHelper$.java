// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.compat;

import scala.Function1;
import scala.collection.JavaConversions$;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import forestry.api.genetics.ISpeciesRoot;
import scala.collection.mutable.StringBuilder;
import forestry.api.genetics.AlleleManager;

public final class ForestryHelper$
{
    public static final ForestryHelper$ MODULE$;
    
    static {
        new ForestryHelper$();
    }
    
    public boolean haveRoot(final String root) {
        return AlleleManager.alleleRegistry.getSpeciesRoot(new StringBuilder().append((Object)"root").append((Object)root).toString()) != null;
    }
    
    public ISpeciesRoot getRoot(final String root) {
        return AlleleManager.alleleRegistry.getSpeciesRoot(new StringBuilder().append((Object)"root").append((Object)root).toString());
    }
    
    public void logAvailableRoots() {
        Gendustry$.MODULE$.logInfo("Available Forestry species roots:", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        JavaConversions$.MODULE$.mapAsScalaMap(AlleleManager.alleleRegistry.getSpeciesRoot()).withFilter((Function1)new ForestryHelper$$anonfun$logAvailableRoots.ForestryHelper$$anonfun$logAvailableRoots$1()).foreach((Function1)new ForestryHelper$$anonfun$logAvailableRoots.ForestryHelper$$anonfun$logAvailableRoots$2());
    }
    
    private ForestryHelper$() {
        MODULE$ = this;
    }
}
