// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics.alleles;

import java.util.Arrays;
import forestry.core.items.ItemRegistryCore;
import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.Iterator;
import forestry.api.genetics.IAllele;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import forestry.api.lepidopterology.IAlleleButterflyEffect;
import java.util.List;
import forestry.api.lepidopterology.IAlleleButterflyCocoon;

public class ButterflyAlleles
{
    public static final IAlleleButterflyCocoon cocoonDefault;
    public static final IAlleleButterflyCocoon cocoonSilk;
    public static final List<IAlleleButterflyCocoon> cocoonAlleles;
    public static final IAlleleButterflyEffect butterflyNone;
    
    public static void registerCocoonAlleles() {
        for (final IAlleleButterflyCocoon cocoonAllele : ButterflyAlleles.cocoonAlleles) {
            AlleleManager.alleleRegistry.registerAllele(cocoonAllele, EnumButterflyChromosome.COCOON);
        }
    }
    
    public static void registerEffectAlleles() {
        AlleleManager.alleleRegistry.registerAllele(ButterflyAlleles.butterflyNone, EnumButterflyChromosome.EFFECT);
    }
    
    public static void createLoot() {
        ButterflyAlleles.cocoonDefault.addLoot(new ItemStack(Items.field_151007_F, 2), 1.0f);
        ButterflyAlleles.cocoonDefault.addLoot(new ItemStack(Items.field_151007_F), 0.75f);
        ButterflyAlleles.cocoonDefault.addLoot(new ItemStack(Items.field_151007_F, 3), 0.25f);
        final ItemRegistryCore itemRegistry = ModuleCore.getItems();
        ButterflyAlleles.cocoonSilk.addLoot(new ItemStack((Item)itemRegistry.craftingMaterial, 3, 2), 0.75f);
        ButterflyAlleles.cocoonSilk.addLoot(new ItemStack((Item)itemRegistry.craftingMaterial, 2, 2), 0.25f);
    }
    
    static {
        butterflyNone = new AlleleButterflyEffectNone();
        cocoonAlleles = Arrays.asList(cocoonDefault = new AlleleButterflyCocoon("default", false), cocoonSilk = new AlleleButterflyCocoon("silk", false));
    }
}
