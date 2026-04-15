// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.liquid;

import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.alcohol.ICocktailIngredient;
import binnie.core.liquid.FluidContainerType;
import net.minecraft.util.ResourceLocation;
import binnie.extratrees.ExtraTrees;
import java.util.ArrayList;
import binnie.extratrees.alcohol.CocktailLiquid;
import binnie.core.liquid.FluidType;
import java.util.List;
import binnie.extratrees.alcohol.ICocktailIngredientProvider;
import binnie.core.liquid.IFluidDefinition;

public enum Alcohol implements IFluidDefinition, ICocktailIngredientProvider
{
    Apple("cider.apple", 16432700, 0.3, 0.05f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Apple);
        }
    }, 
    Apricot("wine.apricot", 15781686, 0.3, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Apricot);
        }
    }, 
    Banana("wine.banana", 14993485, 0.3, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Banana);
        }
    }, 
    Cherry("wine.cherry", 11207702, 0.3, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Cherry);
        }
    }, 
    Elderberry("wine.elderberry", 9764865, 0.3, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Elderberry);
        }
    }, 
    Peach("cider.peach", 15361563, 0.3, 0.05f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Peach);
        }
    }, 
    Pear("ciderpear", 15061095, 0.3, 0.05f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Pear);
        }
    }, 
    Plum("wine.plum", 12063752, 0.3, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Plum);
        }
    }, 
    Carrot("wine.carrot", 16219394, 0.3, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Carrot);
        }
    }, 
    WhiteWine("wine.white", 15587989, 0.1, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.WhiteGrape);
        }
    }, 
    RedWine("wine.red", 7670539, 0.2, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.RedGrape);
        }
    }, 
    SparklingWine("wine.sparkling", 16709566, 0.1, 0.1f), 
    Agave("wine.agave", 13938276, 0.2, 0.1f), 
    Potato("fermented.potatoes", 12028240, 0.8, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation("cropPotato");
        }
    }, 
    Citrus("wine.citrus", 16776960, 0.2, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Lemon);
            this.addFermentation(Juice.Lime);
            this.addFermentation(Juice.Orange);
            this.addFermentation(Juice.Grapefruit);
        }
    }, 
    Cranberry("wine.cranberry", 11599874, 0.2, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Cranberry);
        }
    }, 
    Pineapple("wine.pineapple", 14724150, 0.2, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Pineapple);
        }
    }, 
    Tomato("wine.tomato", 12458521, 0.2, 0.1f) {
        @Override
        protected void init() {
            this.addFermentation(Juice.Tomato);
        }
    }, 
    Fruit("juice", 16432700, 0.2, 0.1f), 
    Ale("beer.ale", 12991009, 0.7, 0.05f), 
    Lager("beer.lager", 15301637, 0.7, 0.05f), 
    WheatBeer("beer.wheat", 14380552, 0.7, 0.05f), 
    RyeBeer("beer.rye", 10836007, 0.7, 0.05f), 
    CornBeer("beer.corn", 13411364, 0.7, 0.05f), 
    Stout("beer.stout", 5843201, 0.8, 0.05f), 
    Barley("mash.grain", 12991009, 0.9, 0.05f), 
    Wheat("mash.wheat", 12991009, 0.9, 0.05f), 
    Rye("mash.rye", 10836007, 0.9, 0.05f), 
    Corn("mash.corn", 13411364, 0.9, 0.05f);
    
    private final List<String> fermentationLiquid;
    private final FluidType type;
    private String fermentationSolid;
    private final CocktailLiquid cocktailLiquid;
    
    private Alcohol(final String ident, final int color, final double transparency, final float abv) {
        this.fermentationLiquid = new ArrayList<String>();
        this.fermentationSolid = "";
        this.init();
        this.type = new FluidType(ident, String.format("%s.fluid.%s.%s", ExtraTrees.instance.getModId(), "Alcohol", this.name()), color).setTransparency(transparency).setTextures(new ResourceLocation("extratrees", "blocks/liquids/liquid")).setPlaceHandler(type -> type == FluidContainerType.GLASS);
        this.cocktailLiquid = new CocktailLiquid(this.type, abv);
    }
    
    protected void init() {
    }
    
    @Override
    public FluidType getType() {
        return this.type;
    }
    
    @Override
    public ICocktailIngredient getIngredient() {
        return this.cocktailLiquid;
    }
    
    public List<String> getFermentationLiquid() {
        return this.fermentationLiquid;
    }
    
    protected void addFermentation(final Juice juice) {
        this.fermentationLiquid.add(juice.getType().getIdentifier());
    }
    
    protected void addFermentation(final String oreDict) {
        this.fermentationSolid = oreDict;
    }
    
    @Override
    public String toString() {
        return this.type.getDisplayName();
    }
    
    @Override
    public FluidStack get(final int amount) {
        return this.type.get(amount);
    }
}
