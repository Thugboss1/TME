// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.forestry;

import scala.Some;
import scala.None$;
import scala.Tuple3;
import scala.Option;
import scala.Function0;
import scala.Function1;
import scala.runtime.BoxesRunTime;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import net.minecraft.nbt.NBTTagCompound;
import scala.Serializable;

public final class GeneSampleInfo$ implements Serializable
{
    public static final GeneSampleInfo$ MODULE$;
    
    static {
        new GeneSampleInfo$();
    }
    
    public GeneSampleInfo fromNBT(final NBTTagCompound t) {
        if (t == null) {
            return null;
        }
        final ISpeciesRoot species = AlleleManager.alleleRegistry.getSpeciesRoot(t.func_74779_i("species"));
        final IAllele allele = AlleleManager.alleleRegistry.getAllele(t.func_74779_i("allele"));
        return new GeneSampleInfo(species, t.func_74762_e("chromosome"), allele);
    }
    
    public String getChromosomeName(final ISpeciesRoot root, final int chromosome) {
        return (String)GeneticsHelper$.MODULE$.getCleanKaryotype(root).get((Object)BoxesRunTime.boxToInteger(chromosome)).map((Function1)new GeneSampleInfo$$anonfun$getChromosomeName.GeneSampleInfo$$anonfun$getChromosomeName$1()).getOrElse((Function0)new GeneSampleInfo$$anonfun$getChromosomeName.GeneSampleInfo$$anonfun$getChromosomeName$2());
    }
    
    public GeneSampleInfo apply(final ISpeciesRoot root, final int chromosome, final IAllele allele) {
        return new GeneSampleInfo(root, chromosome, allele);
    }
    
    public Option<Tuple3<ISpeciesRoot, Object, IAllele>> unapply(final GeneSampleInfo x$0) {
        return (Option<Tuple3<ISpeciesRoot, Object, IAllele>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple3((Object)x$0.root(), (Object)BoxesRunTime.boxToInteger(x$0.chromosome()), (Object)x$0.allele())));
    }
    
    private Object readResolve() {
        return GeneSampleInfo$.MODULE$;
    }
    
    private GeneSampleInfo$() {
        MODULE$ = this;
    }
}
