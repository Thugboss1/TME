// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.liquid;

import binnie.extratrees.alcohol.ICocktailIngredient;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.liquid.FluidContainerType;
import net.minecraft.util.ResourceLocation;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.alcohol.CocktailLiquid;
import binnie.core.liquid.FluidType;
import binnie.extratrees.alcohol.ICocktailIngredientProvider;
import binnie.core.liquid.IFluidDefinition;

public enum Liqueur implements IFluidDefinition, ICocktailIngredientProvider
{
    Almond("liqueur.almond", 14966063, 0.3, 0.2f), 
    Orange("liqueur.orange", 16353536, 0.4, 0.2f), 
    Banana("liqueur.banana", 16302592, 0.5, 0.2f), 
    Chocolate("liqueur.chocolate", 12667680, 0.3, 0.2f), 
    Mint("liqueur.mint", 2737788, 0.4, 0.2f), 
    Hazelnut("liqueur.hazelnut", 15570987, 0.3, 0.2f), 
    Cinnamon("liqueur.cinnamon", 15028224, 0.3, 0.2f), 
    Coffee("liqueur.coffee", 9847577, 0.4, 0.2f), 
    Melon("liqueur.melon", 11584049, 0.4, 0.2f), 
    Anise("liqueur.anise", 14344681, 0.3, 0.2f), 
    Peach("liqueur.peach", 16684384, 0.4, 0.2f), 
    Lemon("liqueur.lemon", 16311405, 0.4, 0.2f), 
    Herbal("liqueur.herbal", 16700673, 0.3, 0.2f), 
    Cherry("liqueur.cherry", 14096641, 0.5, 0.2f), 
    Blackcurrant("liqueur.blackcurrant", 6962541, 0.5, 0.2f), 
    Blackberry("liqueur.blackberry", 6837581, 0.5, 0.2f), 
    Raspberry("liqueur.raspberry", 10158848, 0.5, 0.2f);
    
    private final float abv;
    private final FluidType type;
    private final CocktailLiquid cocktailLiquid;
    
    private Liqueur(final String ident, final int color, final double transparency, final float abv) {
        this.abv = abv;
        this.type = new FluidType(ident, String.format("%s.fluid.%s.%s", ExtraTrees.instance.getModId(), "Liqueur", this.name()), color).setTransparency(transparency).setTextures(new ResourceLocation("extratrees", "blocks/liquids/liquid")).setShowHandler(type -> type == FluidContainerType.GLASS);
        this.cocktailLiquid = new CocktailLiquid(this.type, abv);
    }
    
    private void addFlavour(final String oreDict) {
    }
    
    @Override
    public String toString() {
        return this.type.toString();
    }
    
    @Override
    public FluidStack get(final int amount) {
        return this.type.get(amount);
    }
    
    @Override
    public FluidType getType() {
        return this.type;
    }
    
    @Override
    public ICocktailIngredient getIngredient() {
        return this.cocktailLiquid;
    }
    
    static {
        Liqueur.Almond.addFlavour("cropAlmond");
        Liqueur.Orange.addFlavour("cropOrange");
        Liqueur.Banana.addFlavour("cropBanana");
        Liqueur.Chocolate.addFlavour("cropCocoa");
        Liqueur.Mint.addFlavour("cropMint");
        Liqueur.Hazelnut.addFlavour("cropHazelnut");
        Liqueur.Cinnamon.addFlavour("cropCinnamon");
        Liqueur.Coffee.addFlavour("cropCoffee");
        Liqueur.Melon.addFlavour("cropMelon");
        Liqueur.Anise.addFlavour("cropAnise");
        Liqueur.Peach.addFlavour("cropPeach");
        Liqueur.Lemon.addFlavour("cropLemon");
        Liqueur.Herbal.addFlavour("cropHerbal");
        Liqueur.Cherry.addFlavour("cropCherry");
        Liqueur.Blackcurrant.addFlavour("cropBlackcurrant");
        Liqueur.Blackberry.addFlavour("cropBlackberry");
        Liqueur.Raspberry.addFlavour("cropRaspberry");
    }
}
