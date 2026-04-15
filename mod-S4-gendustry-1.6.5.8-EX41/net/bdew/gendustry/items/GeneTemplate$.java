// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import scala.collection.immutable.Map;
import net.bdew.gendustry.Gendustry$;
import scala.runtime.BoxesRunTime;
import net.minecraft.util.text.TextFormatting;
import scala.Predef;
import scala.Predef$;
import scala.collection.mutable.StringBuilder;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import scala.collection.Seq$;
import net.bdew.gendustry.forestry.GeneSampleInfo;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable$;
import scala.collection.SetLike;
import net.bdew.gendustry.forestry.GeneticsHelper$;
import scala.collection.Iterable;
import forestry.api.genetics.ISpeciesRoot;
import net.bdew.lib.CreativeTabContainer;
import scala.collection.immutable.List$;
import scala.math.Ordering;
import scala.Function1;
import forestry.api.genetics.IAlleleSpecies;
import java.util.Collection;
import forestry.api.genetics.AlleleManager;
import net.bdew.lib.Misc$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.collection.Seq;
import scala.collection.JavaConversions$;
import scala.runtime.BoxedUnit;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.bdew.gendustry.misc.GendustryCreativeTabs$;
import net.minecraft.creativetab.CreativeTabs;
import net.bdew.lib.items.BaseItem;

public final class GeneTemplate$ extends BaseItem
{
    public static final GeneTemplate$ MODULE$;
    
    static {
        new GeneTemplate$();
    }
    
    public CreativeTabs[] getCreativeTabs() {
        return new CreativeTabs[] { (CreativeTabs)GendustryCreativeTabs$.MODULE$.main(), (CreativeTabs)GendustryCreativeTabs$.MODULE$.templates() };
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        final CreativeTabContainer.Tab main = GendustryCreativeTabs$.MODULE$.main();
        Label_0053: {
            if (main == null) {
                if (tab != null) {
                    break Label_0053;
                }
            }
            else if (!main.equals(tab)) {
                break Label_0053;
            }
            subItems.add((Object)new ItemStack((Item)this));
            final BoxedUnit unit = BoxedUnit.UNIT;
            return;
        }
        final CreativeTabContainer.Tab templates = GendustryCreativeTabs$.MODULE$.templates();
        Label_0184: {
            if (templates == null) {
                if (tab != null) {
                    break Label_0184;
                }
            }
            else if (!templates.equals(tab)) {
                break Label_0184;
            }
            subItems.addAll((Collection)JavaConversions$.MODULE$.seqAsJavaList((Seq)((List)((TraversableOnce)Misc$.MODULE$.filterType(JavaConversions$.MODULE$.collectionAsScalaIterable((Collection)AlleleManager.alleleRegistry.getRegisteredAlleles().values()), (Class)IAlleleSpecies.class).filter((Function1)new GeneTemplate$$anonfun$getSubItems.GeneTemplate$$anonfun$getSubItems$1())).toList().sortBy((Function1)new GeneTemplate$$anonfun$getSubItems.GeneTemplate$$anonfun$getSubItems$2(), (Ordering)Ordering.Ordering$String$.MODULE$)).map((Function1)new GeneTemplate$$anonfun$getSubItems.GeneTemplate$$anonfun$getSubItems$3(), List$.MODULE$.canBuildFrom())));
            final BoxedUnit unit2 = BoxedUnit.UNIT;
            return;
        }
        final BoxedUnit unit3 = BoxedUnit.UNIT;
    }
    
    public Iterable<Object> getRequiredChromosomes(final ISpeciesRoot sp) {
        return (Iterable<Object>)GeneticsHelper$.MODULE$.getCleanKaryotype(sp).keys();
    }
    
    public boolean isComplete(final ItemStack stack) {
        final ISpeciesRoot sp = this.getSpecies(stack);
        return sp != null && ((SetLike)this.getRequiredChromosomes(sp).toSet().$minus$minus((GenTraversableOnce)((TraversableOnce)this.getSamples(stack).map((Function1)new GeneTemplate$$anonfun$isComplete.GeneTemplate$$anonfun$isComplete$1(), Iterable$.MODULE$.canBuildFrom())).toSet())).isEmpty();
    }
    
    public ISpeciesRoot getSpecies(final ItemStack stack) {
        return stack.func_77942_o() ? AlleleManager.alleleRegistry.getSpeciesRoot(stack.func_77978_p().func_74779_i("species")) : null;
    }
    
    public Iterable<GeneSampleInfo> getSamples(final ItemStack stack) {
        final NBTTagCompound tag = stack.func_77978_p();
        if (tag == null) {
            return (Iterable<GeneSampleInfo>)Seq$.MODULE$.empty();
        }
        return (Iterable<GeneSampleInfo>)RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(tag), "samples", Type$.MODULE$.TCompound()).map((Function1)new GeneTemplate$$anonfun$getSamples.GeneTemplate$$anonfun$getSamples$1(), Iterable$.MODULE$.canBuildFrom());
    }
    
    public boolean addSample(final ItemStack stack, final GeneSampleInfo sample) {
        NBTTagCompound func_77978_p;
        if (stack.func_77942_o()) {
            func_77978_p = stack.func_77978_p();
        }
        else {
            final NBTTagCompound newTag = new NBTTagCompound();
            newTag.func_74778_a("species", sample.root().getUID());
            newTag.func_74782_a("samples", (NBTBase)new NBTTagList());
            stack.func_77982_d(newTag);
            func_77978_p = newTag;
        }
        final NBTTagCompound tag = func_77978_p;
        final String func_74779_i = tag.func_74779_i("species");
        final String uid = sample.root().getUID();
        if (func_74779_i == null) {
            if (uid != null) {
                return false;
            }
        }
        else if (!func_74779_i.equals(uid)) {
            return false;
        }
        final NBTTagList samples = new NBTTagList();
        this.getSamples(stack).withFilter((Function1)new GeneTemplate$$anonfun$addSample.GeneTemplate$$anonfun$addSample$1(sample)).foreach((Function1)new GeneTemplate$$anonfun$addSample.GeneTemplate$$anonfun$addSample$2(samples));
        final NBTTagCompound stag = new NBTTagCompound();
        sample.writeToNBT(stag);
        samples.func_74742_a((NBTBase)stag);
        tag.func_74782_a("samples", (NBTBase)samples);
        return true;
    }
    
    public void func_77624_a(final ItemStack stack, final World world, final java.util.List<String> tooltip, final ITooltipFlag flags) {
        final NBTTagCompound tag = stack.func_77978_p();
        while (true) {
            if (tag != null && tag.func_74764_b("species")) {
                try {
                    JavaConversions$.MODULE$.asScalaBuffer((java.util.List)tooltip).$plus$eq((Object)Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.label.template.").append((Object)tag.func_74779_i("species")).toString()));
                    final ISpeciesRoot root = this.getSpecies(stack);
                    final Map samples = ((TraversableOnce)this.getSamples(stack).map((Function1)new GeneTemplate$$anonfun.GeneTemplate$$anonfun$1(), Iterable$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
                    final Iterable required = this.getRequiredChromosomes(root);
                    JavaConversions$.MODULE$.asScalaBuffer((java.util.List)tooltip).$plus$eq((Object)new StringBuilder().append((Object)Predef.Predef$any2stringadd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd((Object)(this.isComplete(stack) ? TextFormatting.GREEN : TextFormatting.RED)), Misc$.MODULE$.toLocalF("gendustry.label.template.chromosomes", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(samples.size()), BoxesRunTime.boxToInteger(required.size()) })))).append((Object)TextFormatting.RESET).toString());
                    required.foreach((Function1)new GeneTemplate$$anonfun$addInformation.GeneTemplate$$anonfun$addInformation$1((java.util.List)tooltip, root, samples));
                    return;
                    JavaConversions$.MODULE$.asScalaBuffer((java.util.List)tooltip).$plus$eq((Object)Misc$.MODULE$.toLocal("gendustry.label.template.blank"));
                }
                finally {
                    final Throwable t;
                    Gendustry$.MODULE$.logWarnException("Exception while generating template tooltip", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                    JavaConversions$.MODULE$.asScalaBuffer((java.util.List)tooltip).$plus$eq((Object)"Error");
                }
                return;
            }
            continue;
        }
    }
    
    private GeneTemplate$() {
        super("gene_template");
        (MODULE$ = this).func_77625_d(1);
    }
}
