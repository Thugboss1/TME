// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import binnie.core.Mods;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import binnie.extratrees.liquid.Juice;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Locale;
import binnie.extratrees.modules.ModuleCore;
import binnie.core.util.I18N;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import java.util.List;
import binnie.core.item.IItemMiscProvider;

public enum Food implements IItemMiscProvider
{
    CRABAPPLE(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Apple").registerCrop("Crabapple").registerOre("listAllfruit");
        }
    }, 
    ORANGE(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("Orange").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    KUMQUAT(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Kumquat").registerOre("listAllfruit");
        }
    }, 
    LIME(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Lime").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    WILD_CHERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Cherry").registerCrop("WildCherry").registerOre("listAllfruit");
        }
    }, 
    SOUR_CHERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Cherry").registerCrop("SourCherry").registerOre("listAllfruit");
        }
    }, 
    BLACK_CHERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Cherry").registerCrop("BlackCherry").registerOre("listAllfruit");
        }
    }, 
    Blackthorn(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Blackthorn").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    CHERRY_PLUM(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Plum").registerCrop("CherryPlum").registerOre("listAllfruit");
        }
    }, 
    ALMOND(1) {
        protected void registerOreDictEntries() {
            this.registerCrop("Almond").registerOre("listAllnut");
        }
    }, 
    APRICOT(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("Apricot").registerOre("listAllfruit");
        }
    }, 
    GRAPEFRUIT(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("Grapefruit").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    PEACH(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("Peach").registerOre("listAllfruit");
        }
    }, 
    SATSUMA(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Satsuma").registerCrop("Orange").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    BUDDHA_HAND(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("BuddhaHand").registerCrop("Citron").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    CITRON(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Citron").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    FINGER_LIME(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Lime").registerCrop("FingerLime").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    KEY_LIME(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("KeyLime").registerCrop("Lime").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    MANDERIN(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Orange").registerCrop("Manderin").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    NECTARINE(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Peach").registerCrop("Nectarine").registerOre("listAllfruit");
        }
    }, 
    POMELO(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Pomelo").registerOre("listAllfruit");
        }
    }, 
    TANGERINE(3) {
        protected void registerOreDictEntries() {
            this.registerCrop("Tangerine").registerCrop("Orange").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    PEAR(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("Pear").registerOre("listAllfruit");
        }
    }, 
    SAND_PEAR(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("SandPear").registerOre("listAllfruit");
        }
    }, 
    HAZELNUT(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Hazelnut").registerOre("listAllnut");
        }
    }, 
    BUTTERNUT(1) {
        protected void registerOreDictEntries() {
            this.registerCrop("Butternut").registerCrop("Walnut").registerOre("listAllnut");
        }
    }, 
    BEECHNUT(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Beechnut").registerOre("listAllnut");
        }
    }, 
    PECAN(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Pecan").registerOre("listAllnut");
        }
    }, 
    BANANA(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("Banana").registerOre("listAllfruit");
        }
    }, 
    RED_BANANA(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("RedBanana").registerCrop("Banana").registerOre("listAllfruit");
        }
    }, 
    PLANTAIN(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Plantain").registerOre("listAllfruit");
        }
    }, 
    BRAZIL_NUT(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("BrazilNut").registerOre("listAllnut");
        }
    }, 
    FIG(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Fig").registerOre("listAllfruit");
        }
    }, 
    ACORN(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Acorn").registerOre("listAllnut");
        }
    }, 
    ELDERBERRY(1) {
        protected void registerOreDictEntries() {
            this.registerCrop("Elderberry").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    OLIVE(1) {
        protected void registerOreDictEntries() {
            this.registerCrop("Olive");
        }
    }, 
    GINGKO_NUT(1) {
        protected void registerOreDictEntries() {
            this.registerCrop("GingkoNut").registerOre("listAllspice");
        }
    }, 
    COFFEE(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Coffee");
        }
    }, 
    OSANGE_ORANGE(1) {
        protected void registerOreDictEntries() {
            this.registerCrop("OsangeOrange").registerOre("listAllfruit").registerOre("listAllcitrus");
        }
    }, 
    CLOVE(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Clove").registerOre("listAllspice");
        }
    }, 
    PAPAYIMAR(8) {
        protected void registerOreDictEntries() {
            this.registerCrop("Papayimar");
        }
    }, 
    BLACKCURRANT(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Blackcurrant").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    REDCURRANT(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Redcurrant").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    BLACKBERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Blackberry").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    RASPBERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Raspberry").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    BLUEBERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Blueberry").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    CRANBERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Cranberry").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    JUNIPER(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Juniper").registerOre("listAllfruit");
        }
    }, 
    GOOSEBERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Gooseberry").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    GOLDEN_RASPBERRY(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("GoldenRaspberry").registerCrop("Goldenraspberry").registerOre("listAllfruit").registerOre("listAllberry");
        }
    }, 
    COCONUT(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Coconut").registerOre("listAllnut");
        }
    }, 
    CASHEW(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Cashew").registerOre("listAllnut");
        }
    }, 
    AVOCADO(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Avocado").registerOre("listAllfruit");
        }
    }, 
    NUTMEG(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Nutmeg").registerOre("listAllspice");
        }
    }, 
    ALLSPICE(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Allspice").registerOre("listAllspice");
        }
    }, 
    CHILLI(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Chilli").registerCrop("Chilipepper").registerOre("listAllpepper");
        }
    }, 
    STAR_ANISE(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Staranise").registerCrop("StarAnise").registerOre("listAllspice");
        }
    }, 
    MANGO(4) {
        protected void registerOreDictEntries() {
            this.registerCrop("Mango").registerOre("listAllfruit");
        }
    }, 
    STARFRUIT(2) {
        protected void registerOreDictEntries() {
            this.registerCrop("Starfruit").registerOre("listAllfruit");
        }
    }, 
    CANDLENUT(0) {
        protected void registerOreDictEntries() {
            this.registerCrop("Candlenut").registerCrop("Candleberry").registerCrop("Candle").registerOre("listAllnut");
        }
    };
    
    private static final String HARVESTCRAFT_LIST_ALLFRUIT = "listAllfruit";
    private static final String HARVESTCRAFT_LIST_ALLNUT = "listAllnut";
    private static final String HARVESTCRAFT_LIST_ALLSPICE = "listAllspice";
    private static final String HARVESTCRAFT_LIST_ALLCITRUS = "listAllcitrus";
    private static final String HARVESTCRAFT_LIST_ALLBERRY = "listAllberry";
    private static final String HARVESTCRAFT_LIST_ALLPEPPER = "listAllpepper";
    public static final Food[] VALUES;
    private final int hunger;
    private final List<String> ores;
    
    private Food(final int hunger) {
        this.ores = new ArrayList<String>();
        this.hunger = hunger;
    }
    
    public static void registerOreDictionary() {
        for (final Food food : values()) {
            food.registerOreDictEntries();
        }
    }
    
    abstract void registerOreDictEntries();
    
    public int getHealth() {
        return this.hunger;
    }
    
    @Override
    public boolean isActive() {
        return true;
    }
    
    @Override
    public String getDisplayName(final ItemStack stack) {
        return I18N.localise("extratrees.item.food." + this.name().toLowerCase());
    }
    
    @Override
    public ItemStack get(final int i) {
        return new ItemStack(ModuleCore.itemFood, i, this.ordinal());
    }
    
    @Override
    public String getModelPath() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final List<String> tooltip) {
    }
    
    public void addJuice(final Juice juice, final int time, final int amount, final int mulch) {
        RecipeManagers.squeezerManager.addRecipe(time, this.get(1), Fluids.JUICE.getFluid(amount), Mods.Forestry.stack("mulch"), mulch);
    }
    
    public void addJuice(final int time, final int amount, final int mulch) {
        RecipeManagers.squeezerManager.addRecipe(time, this.get(1), Fluids.JUICE.getFluid(amount), Mods.Forestry.stack("mulch"), mulch);
    }
    
    public void addOil(final int time, final int amount, final int mulch) {
        RecipeManagers.squeezerManager.addRecipe(time, this.get(1), Fluids.SEED_OIL.getFluid(amount), Mods.Forestry.stack("mulch"), mulch);
    }
    
    protected Food registerCrop(final String string) {
        final String name = "crop" + string;
        this.ores.add(name);
        return this.registerOre(name);
    }
    
    protected Food registerOre(final String string) {
        OreDictionary.registerOre(string, this.get(1));
        return this;
    }
    
    public Collection<String> getOres() {
        return this.ores;
    }
    
    static {
        VALUES = values();
    }
}
