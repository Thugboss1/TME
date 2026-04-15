// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics.alleles;

import java.util.Arrays;
import forestry.core.items.ItemFruit;
import forestry.arboriculture.FruitProviderPod;
import java.awt.Color;
import forestry.arboriculture.FruitProviderRipening;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.genetics.IFruitFamily;
import forestry.arboriculture.FruitProviderNone;
import forestry.api.arboriculture.EnumFruitFamily;
import net.minecraft.item.ItemStack;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.init.Items;
import java.util.ArrayList;
import java.util.Iterator;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import javax.annotation.Nullable;
import java.util.List;
import forestry.api.arboriculture.IAlleleFruit;

public class AlleleFruits
{
    public static final IAlleleFruit fruitNone;
    public static final IAlleleFruit fruitApple;
    public static final IAlleleFruit fruitCocoa;
    public static final IAlleleFruit fruitChestnut;
    public static final IAlleleFruit fruitWalnut;
    public static final IAlleleFruit fruitCherry;
    public static final IAlleleFruit fruitDates;
    public static final IAlleleFruit fruitPapaya;
    public static final IAlleleFruit fruitLemon;
    public static final IAlleleFruit fruitPlum;
    private static final List<IAlleleFruit> fruitAlleles;
    @Nullable
    private static List<IAlleleFruit> fruitAllelesWithModels;
    
    public static void registerAlleles() {
        for (final IAlleleFruit fruitAllele : AlleleFruits.fruitAlleles) {
            AlleleManager.alleleRegistry.registerAllele(fruitAllele, EnumTreeChromosome.FRUITS);
        }
    }
    
    public static List<IAlleleFruit> getFruitAlleles() {
        return AlleleFruits.fruitAlleles;
    }
    
    public static List<IAlleleFruit> getFruitAllelesWithModels() {
        if (AlleleFruits.fruitAllelesWithModels == null) {
            AlleleFruits.fruitAllelesWithModels = new ArrayList<IAlleleFruit>();
            for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles(EnumTreeChromosome.FRUITS)) {
                if (allele instanceof IAlleleFruit) {
                    final IAlleleFruit alleleFruit = (IAlleleFruit)allele;
                    if (alleleFruit.getModelName() == null) {
                        continue;
                    }
                    AlleleFruits.fruitAllelesWithModels.add(alleleFruit);
                }
            }
        }
        return AlleleFruits.fruitAllelesWithModels;
    }
    
    static {
        final ItemStack cocoaBean = new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.BROWN.func_176767_b());
        fruitAlleles = Arrays.asList(fruitNone = new AlleleFruit("none", new FruitProviderNone("for.fruits.none", EnumFruitFamily.NONE)), fruitApple = new AlleleFruit("apple", new FruitProviderRipening("for.fruits.apple", EnumFruitFamily.POMES, new ItemStack(Items.field_151034_e), 1.0f).setColours(new Color(16723502), new Color(14939292)).setOverlay("pomes")), fruitCocoa = new AlleleFruit("cocoa", new FruitProviderPod("for.fruits.cocoa", EnumFruitFamily.JUNGLE, FruitProviderPod.EnumPodType.COCOA, new ItemStack[] { cocoaBean })), fruitChestnut = new AlleleFruit("chestnut", new FruitProviderRipening("for.fruits.chestnut", EnumFruitFamily.NUX, ItemFruit.EnumFruit.CHESTNUT.getStack(), 1.0f).setRipeningPeriod(6).setColours(new Color(8336189), new Color(12898890)).setOverlay("nuts"), true), fruitWalnut = new AlleleFruit("walnut", new FruitProviderRipening("for.fruits.walnut", EnumFruitFamily.NUX, ItemFruit.EnumFruit.WALNUT.getStack(), 1.0f).setRipeningPeriod(8).setColours(new Color(16491080), new Color(12898890)).setOverlay("nuts"), true), fruitCherry = new AlleleFruit("cherry", new FruitProviderRipening("for.fruits.cherry", EnumFruitFamily.PRUNES, ItemFruit.EnumFruit.CHERRY.getStack(), 1.0f).setColours(new Color(16723502), new Color(12898890)).setOverlay("berries"), true), fruitDates = new AlleleFruit("dates", new FruitProviderPod("for.fruits.dates", EnumFruitFamily.JUNGLE, FruitProviderPod.EnumPodType.DATES, new ItemStack[] { ItemFruit.EnumFruit.DATES.getStack(4) })), fruitPapaya = new AlleleFruit("papaya", new FruitProviderPod("for.fruits.papaya", EnumFruitFamily.JUNGLE, FruitProviderPod.EnumPodType.PAPAYA, new ItemStack[] { ItemFruit.EnumFruit.PAPAYA.getStack() })), fruitLemon = new AlleleFruit("lemon", new FruitProviderRipening("for.fruits.lemon", EnumFruitFamily.PRUNES, ItemFruit.EnumFruit.LEMON.getStack(), 1.0f).setColours(new Color(15658496), new Color(10092288)).setOverlay("citrus"), true), fruitPlum = new AlleleFruit("plum", new FruitProviderRipening("for.fruits.plum", EnumFruitFamily.PRUNES, ItemFruit.EnumFruit.PLUM.getStack(), 1.0f).setColours(new Color(6698054), new Color(15662874)).setOverlay("plums"), true));
    }
}
