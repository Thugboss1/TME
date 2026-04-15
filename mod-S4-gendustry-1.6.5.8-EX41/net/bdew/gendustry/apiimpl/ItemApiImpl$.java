// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import net.bdew.gendustry.forestry.GeneSampleInfo;
import scala.collection.Seq;
import scala.collection.JavaConversions$;
import net.bdew.gendustry.api.items.IGeneSample;
import java.util.List;
import forestry.api.genetics.IAllele;
import scala.collection.Iterable;
import forestry.api.genetics.ISpeciesRoot;
import scala.Function1;
import forestry.api.genetics.IGenome;
import net.bdew.gendustry.items.GeneTemplate$;
import net.bdew.gendustry.items.GeneSample$;
import net.bdew.lib.items.BaseItem;
import net.minecraft.item.Item;
import net.bdew.gendustry.config.Items$;
import net.minecraft.item.ItemStack;
import net.bdew.gendustry.api.items.IItemAPI;

public final class ItemApiImpl$ implements IItemAPI
{
    public static final ItemApiImpl$ MODULE$;
    
    static {
        new ItemApiImpl$();
    }
    
    @Override
    public boolean isEmptySample(final ItemStack stack) {
        final Item func_77973_b = stack.func_77973_b();
        final BaseItem geneSampleBlank = Items$.MODULE$.geneSampleBlank();
        if (func_77973_b == null) {
            if (geneSampleBlank != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(geneSampleBlank)) {
            return false;
        }
        return true;
        b = false;
        return b;
    }
    
    @Override
    public boolean isFullSample(final ItemStack stack) {
        final Item func_77973_b = stack.func_77973_b();
        final GeneSample$ module$ = GeneSample$.MODULE$;
        if (func_77973_b == null) {
            if (module$ != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(module$)) {
            return false;
        }
        return true;
        b = false;
        return b;
    }
    
    @Override
    public boolean isEmptyTemplate(final ItemStack stack) {
        final Item func_77973_b = stack.func_77973_b();
        final GeneTemplate$ module$ = GeneTemplate$.MODULE$;
        if (func_77973_b == null) {
            if (module$ != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(module$)) {
            return false;
        }
        if (GeneTemplate$.MODULE$.getSamples(stack).isEmpty()) {
            return true;
        }
        return false;
    }
    
    @Override
    public boolean isFullTemplate(final ItemStack stack) {
        final Item func_77973_b = stack.func_77973_b();
        final GeneTemplate$ module$ = GeneTemplate$.MODULE$;
        if (func_77973_b == null) {
            if (module$ != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(module$)) {
            return false;
        }
        if (GeneTemplate$.MODULE$.getSamples(stack).nonEmpty()) {
            return true;
        }
        return false;
    }
    
    @Override
    public boolean isCompleteTemplate(final ItemStack stack) {
        final Item func_77973_b = stack.func_77973_b();
        final GeneTemplate$ module$ = GeneTemplate$.MODULE$;
        if (func_77973_b == null) {
            if (module$ != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(module$)) {
            return false;
        }
        if (GeneTemplate$.MODULE$.isComplete(stack)) {
            return true;
        }
        return false;
    }
    
    @Override
    public IGenome getTemplateGenome(final ItemStack stack) {
        final ISpeciesRoot root = GeneTemplate$.MODULE$.getSpecies(stack);
        final Iterable samples = GeneTemplate$.MODULE$.getSamples(stack);
        final IAllele[] template = root.getDefaultTemplate();
        samples.foreach((Function1)new ItemApiImpl$$anonfun$getTemplateGenome.ItemApiImpl$$anonfun$getTemplateGenome$1(template));
        return root.templateAsGenome(template);
    }
    
    @Override
    public List<IGeneSample> getTemplateSamples(final ItemStack stack) {
        return JavaConversions$.MODULE$.seqAsJavaList((Seq)GeneTemplate$.MODULE$.getSamples(stack).toList());
    }
    
    @Override
    public GeneSampleInfo getSampleInfo(final ItemStack stack) {
        return GeneSample$.MODULE$.getInfo(stack);
    }
    
    private ItemApiImpl$() {
        MODULE$ = this;
    }
}
