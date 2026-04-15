// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import net.bdew.gendustry.config.Items$;
import scala.collection.Seq;
import scala.Predef$;
import scala.collection.mutable.StringBuilder;
import net.bdew.lib.Misc$;
import net.bdew.gendustry.forestry.GeneSampleInfo$;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.gendustry.forestry.GeneSampleInfo;
import net.bdew.lib.CreativeTabContainer;
import java.util.Collection;
import scala.Function1;
import scala.collection.immutable.Set$;
import net.bdew.gendustry.misc.GeneticsCache$;
import scala.collection.Set;
import scala.collection.JavaConversions$;
import scala.runtime.BoxedUnit;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.bdew.gendustry.misc.GendustryCreativeTabs$;
import net.minecraft.creativetab.CreativeTabs;
import net.bdew.lib.items.BaseItem;

public final class GeneSample$ extends BaseItem
{
    public static final GeneSample$ MODULE$;
    
    static {
        new GeneSample$();
    }
    
    public CreativeTabs[] getCreativeTabs() {
        return new CreativeTabs[] { (CreativeTabs)GendustryCreativeTabs$.MODULE$.main(), (CreativeTabs)GendustryCreativeTabs$.MODULE$.samples() };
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
        final CreativeTabContainer.Tab samples = GendustryCreativeTabs$.MODULE$.samples();
        Label_0129: {
            if (samples == null) {
                if (tab != null) {
                    break Label_0129;
                }
            }
            else if (!samples.equals(tab)) {
                break Label_0129;
            }
            subItems.addAll((Collection)JavaConversions$.MODULE$.setAsJavaSet((Set)GeneticsCache$.MODULE$.geneSamples().map((Function1)new GeneSample$$anonfun$getSubItems.GeneSample$$anonfun$getSubItems$1(), Set$.MODULE$.canBuildFrom())));
            final BoxedUnit unit2 = BoxedUnit.UNIT;
            return;
        }
        final BoxedUnit unit3 = BoxedUnit.UNIT;
    }
    
    public ItemStack newStack(final GeneSampleInfo info) {
        final ItemStack stack = new ItemStack((Item)this);
        final NBTTagCompound tag = new NBTTagCompound();
        info.writeToNBT(tag);
        stack.func_77982_d(tag);
        return stack;
    }
    
    public GeneSampleInfo getInfo(final ItemStack stack) {
        return GeneSampleInfo$.MODULE$.fromNBT(stack.func_77978_p());
    }
    
    public String func_77653_i(final ItemStack stack) {
        String s;
        if (stack.func_77942_o()) {
            final GeneSampleInfo info = this.getInfo(stack);
            s = Misc$.MODULE$.toLocalF(new StringBuilder().append((Object)this.func_77667_c(stack)).append((Object)".name").toString(), (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.label.sample.").append((Object)info.root().getUID()).toString()), info.getLocalizedName() }));
        }
        else {
            s = Misc$.MODULE$.toLocalF(new StringBuilder().append((Object)this.func_77667_c(stack)).append((Object)".name").toString(), (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { "INVALID", "ERROR" }));
        }
        return s;
    }
    
    private GeneSample$() {
        super("gene_sample");
        (MODULE$ = this).func_77625_d(1);
        this.func_77642_a((Item)Items$.MODULE$.geneSampleBlank());
    }
}
