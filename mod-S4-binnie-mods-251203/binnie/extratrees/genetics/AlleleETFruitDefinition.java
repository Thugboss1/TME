// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

import net.minecraft.init.Items;
import binnie.extratrees.items.Food;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.arboriculture.EnumFruitFamily;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.arboriculture.genetics.alleles.AlleleTreeSpecies;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.arboriculture.TreeManager;
import binnie.core.Binnie;
import java.lang.reflect.Field;
import forestry.arboriculture.FruitProviderNone;
import binnie.extratrees.config.ConfigurationMain;
import binnie.extratrees.genetics.fruits.ETFruitFamily;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.AlleleManager;
import binnie.extratrees.genetics.fruits.ETFruitProviderPod;
import binnie.extratrees.genetics.fruits.FruitPod;
import forestry.api.arboriculture.IFruitProvider;
import java.awt.Color;
import binnie.extratrees.genetics.fruits.ETFruitProviderRipening;
import forestry.api.genetics.IFruitFamily;
import binnie.extratrees.genetics.fruits.FruitSprite;
import binnie.extratrees.genetics.fruits.ETFruitProviderNone;
import forestry.api.arboriculture.IAlleleFruit;

public enum AlleleETFruitDefinition
{
    Blackthorn("blackthorn", 10, 7180062, 14561129, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.Blackthorn.get(1), 1.0f);
        }
    }, 
    CherryPlum("cherry_plum", 10, 7180062, 15211595, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CHERRY_PLUM.get(1), 1.0f);
        }
    }, 
    Peach("peach", 10, 7180062, 16424995, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.PEACH.get(1), 1.0f);
        }
    }, 
    Nectarine("nectarine", 10, 7180062, 16405795, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.NECTARINE.get(1), 1.0f);
        }
    }, 
    Apricot("apricot", 10, 7180062, 16437027, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.APRICOT.get(1), 1.0f);
        }
    }, 
    Almond("almond", 10, 7180062, 9364342, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.ALMOND.get(1), 1.0f);
        }
    }, 
    WildCherry("wild_cherry", 10, 7180062, 16711680, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.WILD_CHERRY.get(1), 1.0f);
        }
    }, 
    SourCherry("sour_cherry", 10, 7180062, 10225963, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.SOUR_CHERRY.get(1), 1.0f);
        }
    }, 
    BlackCherry("black_cherry", 10, 7180062, 4852249, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BLACK_CHERRY.get(1), 1.0f);
        }
    }, 
    Fig("fig", 9, 14201186, 7094086, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.FIG.get(1), 1.0f);
        }
    }, 
    Elderberry("elderberry", 9, 7444317, 5331779, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.ELDERBERRY.get(1), 1.0f);
        }
    }, 
    Olive("olive", 9, 8887861, 6444842, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.PRUNES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.OLIVE.get(1), 1.0f);
        }
    }, 
    Orange("orange", 10, 3665987, 16749578, FruitSprite.AVERAGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.ORANGE.get(1), 1.0f);
        }
    }, 
    Manderin("manderin", 10, 3665987, 16749578, FruitSprite.AVERAGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.MANDERIN.get(1), 1.0f);
        }
    }, 
    Tangerine("tangerine", 10, 3665987, 16749578, FruitSprite.AVERAGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.TANGERINE.get(1), 1.0f);
        }
    }, 
    Satsuma("satsuma", 10, 3665987, 16749578, FruitSprite.AVERAGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.SATSUMA.get(1), 1.0f);
        }
    }, 
    KeyLime("key_lime", 10, 3665987, 10223428, FruitSprite.SMALL, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.KEY_LIME.get(1), 1.0f);
        }
    }, 
    Lime("lime", 10, 3665987, 10223428, FruitSprite.AVERAGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.LIME.get(1), 1.0f);
        }
    }, 
    FingerLime("finger_lime", 10, 3665987, 11156280, FruitSprite.SMALL, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.FINGER_LIME.get(1), 1.0f);
        }
    }, 
    Pomelo("pomelo", 10, 3665987, 6083402, FruitSprite.LARGER, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.POMELO.get(1), 1.0f);
        }
    }, 
    Grapefruit("grapefruit", 10, 3665987, 16749578, FruitSprite.LARGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.GRAPEFRUIT.get(1), 1.0f);
        }
    }, 
    Kumquat("kumquat", 10, 3665987, 16749578, FruitSprite.SMALL, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.KUMQUAT.get(1), 1.0f);
        }
    }, 
    Citron("citron", 10, 3665987, 16772192, FruitSprite.LARGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CITRON.get(1), 1.0f);
        }
    }, 
    BuddhaHand("buddha_hand", 10, 3665987, 16772192, FruitSprite.LARGE, (IFruitFamily)ETFruitFamily.CITRUS) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BUDDHA_HAND.get(1), 1.0f);
        }
    }, 
    Apple("apple", 10, 7915859, 16193046, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.POMES) {
        @Override
        protected void addProducts() {
            this.addProduct(new ItemStack(Items.field_151034_e), 1.0f);
        }
    }, 
    Crabapple("crabapple", 10, 7915859, 16760140, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.POMES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CRABAPPLE.get(1), 1.0f);
        }
    }, 
    Mango("mango", 10, 6654997, 15902262, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.POMES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.MANGO.get(1), 1.0f);
        }
    }, 
    Pear("pear", 10, 10456913, 10474833, FruitSprite.PEAR, (IFruitFamily)EnumFruitFamily.POMES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.PEAR.get(1), 1.0f);
        }
    }, 
    OsangeOrange("osange_orange", 10, 9934674, 10665767, FruitSprite.LARGER, (IFruitFamily)EnumFruitFamily.POMES) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.OSANGE_ORANGE.get(1), 1.0f);
        }
    }, 
    Banana("banana", FruitPod.BANANA, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BANANA.get(2), 1.0f);
        }
    }, 
    RedBanana("red_banana", FruitPod.RED_BANANA, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.RED_BANANA.get(2), 1.0f);
        }
    }, 
    Plantain("platain", FruitPod.PLANTAIN, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.PLANTAIN.get(2), 1.0f);
        }
    }, 
    Coffee("coffee", 8, 7433501, 16273254, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.COFFEE.get(1), 1.0f);
        }
    }, 
    Coconut("coconut", FruitPod.COCONUT, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.COCONUT.get(1), 1.0f);
        }
    }, 
    Cashew("cashew", 8, 12879132, 15289111, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CASHEW.get(1), 1.0f);
        }
    }, 
    Avocado("avocado", 10, 10272370, 2170640, FruitSprite.PEAR, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.AVOCADO.get(1), 1.0f);
        }
    }, 
    Nutmeg("nutmeg", 9, 14861101, 11305813, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.NUTMEG.get(1), 1.0f);
        }
    }, 
    Allspice("allspice", 9, 15180922, 7423542, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.ALLSPICE.get(1), 1.0f);
        }
    }, 
    Chilli("chilli", 10, 7430757, 15145010, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CHILLI.get(1), 1.0f);
        }
    }, 
    StarAnise("star_anise", 8, 8733742, 13917189, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.STAR_ANISE.get(1), 1.0f);
        }
    }, 
    Starfruit("starfruit", 10, 9814541, 15061550, FruitSprite.AVERAGE, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.STARFRUIT.get(1), 1.0f);
        }
    }, 
    Candlenut("candlenut", 8, 8235123, 14600882, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.JUNGLE) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CANDLENUT.get(1), 1.0f);
        }
    }, 
    Hazelnut("hazelnut", 7, 8223006, 14463606, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.HAZELNUT.get(1), 1.0f);
        }
    }, 
    Butternut("butternut", 7, 11712336, 16102498, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BUTTERNUT.get(1), 1.0f);
        }
    }, 
    Beechnut("beechnut", 8, 14401148, 6241845, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BEECHNUT.get(1), 1.0f);
        }
    }, 
    Pecan("pecan", 8, 10660940, 15781769, FruitSprite.SMALL, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.PECAN.get(1), 1.0f);
        }
    }, 
    BrazilNut("brazil_nut", 10, 5875561, 9852208, FruitSprite.LARGE, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BRAZIL_NUT.get(4), 1.0f);
        }
    }, 
    Acorn("acorn", 6, 7516710, 11364893, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.ACORN.get(1), 1.0f);
        }
    }, 
    GingkoNut("gingko_nut", 7, 9213787, 15063725, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.GINGKO_NUT.get(1), 1.0f);
        }
    }, 
    Clove("clove", 9, 6847532, 11224133, FruitSprite.TINY, (IFruitFamily)EnumFruitFamily.NUX) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CLOVE.get(1), 1.0f);
        }
    }, 
    Blackcurrant("blackcurrant", 8, 9407571, 4935251, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BLACKCURRANT.get(2), 1.0f);
        }
    }, 
    Redcurrant("redcurrant", 8, 13008910, 15080974, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.REDCURRANT.get(2), 1.0f);
        }
    }, 
    Blackberry("blackberry", 8, 9399665, 4801393, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BLACKBERRY.get(2), 1.0f);
        }
    }, 
    Raspberry("raspberry", 8, 15520197, 14510449, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.RASPBERRY.get(2), 1.0f);
        }
    }, 
    Blueberry("blueberry", 8, 10203799, 6329278, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.BLUEBERRY.get(2), 1.0f);
        }
    }, 
    Cranberry("cranberry", 8, 12232496, 14555696, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.CRANBERRY.get(2), 1.0f);
        }
    }, 
    Juniper("juniper", 8, 10194034, 6316914, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.JUNIPER.get(2), 1.0f);
        }
    }, 
    Gooseberry("gooseberry", 8, 12164944, 12177232, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.GOOSEBERRY.get(2), 1.0f);
        }
    }, 
    GoldenRaspberry("golden_raspberry", 8, 12496955, 15970363, FruitSprite.TINY, (IFruitFamily)ETFruitFamily.BERRY) {
        @Override
        protected void addProducts() {
            this.addProduct(Food.GOLDEN_RASPBERRY.get(2), 1.0f);
        }
    };
    
    private final IAlleleFruit alleleFruit;
    private final ETFruitProviderNone fruitProvider;
    
    private AlleleETFruitDefinition(final String name, final int time, final int unripe, final int color, final FruitSprite sprite, final IFruitFamily family) {
        this.alleleFruit = (IAlleleFruit)new AlleleETFruit(name, (IFruitProvider)(this.fruitProvider = new ETFruitProviderRipening(name, family, sprite).setColours(new Color(color), new Color(unripe)).setRipeningPeriod(time)));
    }
    
    private AlleleETFruitDefinition(final String name, final FruitPod fruitPod, final IFruitFamily family) {
        this.alleleFruit = (IAlleleFruit)new AlleleETFruit(name, (IFruitProvider)(this.fruitProvider = new ETFruitProviderPod(name, family, fruitPod)));
    }
    
    public static void preInit() {
        for (final AlleleETFruitDefinition definition : values()) {
            AlleleManager.alleleRegistry.registerAllele((IAllele)definition.alleleFruit, new IChromosomeType[] { (IChromosomeType)EnumTreeChromosome.FRUITS });
        }
    }
    
    public static void init() {
        for (final AlleleETFruitDefinition definition : values()) {
            definition.addProducts();
        }
        AlleleManager.alleleRegistry.registerFruitFamily((IFruitFamily)ETFruitFamily.BERRY);
        AlleleManager.alleleRegistry.registerFruitFamily((IFruitFamily)ETFruitFamily.CITRUS);
        if (ConfigurationMain.alterLemon) {
            try {
                final IAlleleFruit lemon = (IAlleleFruit)AlleleManager.alleleRegistry.getAllele("forestry.fruitLemon");
                final FruitProviderNone prov = (FruitProviderNone)lemon.getProvider();
                final Field familyField = FruitProviderNone.class.getDeclaredField("family");
                final Field modifiersField = Field.class.getDeclaredField("modifiers");
                familyField.setAccessible(true);
                modifiersField.setAccessible(true);
                modifiersField.setInt(familyField, familyField.getModifiers() & 0xFFFFFFEF);
                familyField.set(prov, ETFruitFamily.CITRUS);
            }
            catch (final IllegalAccessException | NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        }
        final IBreedingSystem treeSystem = Binnie.GENETICS.getSystem((ISpeciesRoot)TreeManager.treeRoot);
        for (final IAlleleSpecies tree : treeSystem.getAllSpecies()) {
            if (tree instanceof AlleleTreeSpecies && ((IAlleleTreeSpecies)tree).getSuitableFruit().contains(EnumFruitFamily.PRUNES)) {
                ((AlleleTreeSpecies)tree).addFruitFamily((IFruitFamily)ETFruitFamily.CITRUS);
            }
        }
    }
    
    protected void addProducts() {
    }
    
    protected void addProduct(final ItemStack product, final float chance) {
        this.fruitProvider.addDrop(product, chance);
    }
    
    public IAlleleFruit getAllele() {
        return this.alleleFruit;
    }
}
