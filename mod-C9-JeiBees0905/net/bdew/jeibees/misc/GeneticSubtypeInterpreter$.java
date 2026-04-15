// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.misc;

import forestry.api.genetics.IIndividual;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.jeibees.JEIBees$;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ISubtypeRegistry;

public final class GeneticSubtypeInterpreter$ implements ISubtypeRegistry.ISubtypeInterpreter
{
    public static final GeneticSubtypeInterpreter$ MODULE$;
    
    static {
        new GeneticSubtypeInterpreter$();
    }
    
    public String apply(final ItemStack itemStack) {
        while (true) {
            if (itemStack.func_77942_o()) {
                String s = null;
                try {
                    final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(itemStack);
                    if (individual == null) {
                        null;
                        return s;
                    }
                    individual.getGenome().getPrimary().getUID();
                    return s;
                    "";
                }
                finally {
                    final Throwable t;
                    JEIBees$.MODULE$.logWarnException("Error getting species UID for %s (%s)", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { itemStack.toString(), itemStack.func_77978_p().toString() }));
                    s = null;
                }
                return s;
            }
            continue;
        }
    }
    
    private GeneticSubtypeInterpreter$() {
        MODULE$ = this;
    }
}
