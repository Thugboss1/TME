// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.alcohol;

import net.minecraft.item.Item;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.modules.ModuleAlcohol;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import javax.annotation.Nullable;
import java.util.Locale;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public enum GlasswareType
{
    BEER_MUG(480, 10, 14, new String[] { " # ", "   ", "   " }), 
    PINT(600, 6, 20, new String[] { " # ", " # ", "# #" }), 
    SNIFTER(510, 14, 11, new String[] { " # ", "   ", "# #" }), 
    FLUTE(180, 13, 15, new String[] { "# #", "# #", "# #" }), 
    COCKTAIL(240, 20, 8, new String[] { " # ", "# #", "# #" }), 
    CORDIAL(60, 15, 7, new String[] { "###", " # ", "# #" }), 
    COLLINS(360, 8, 18, new String[] { " # ", " # ", "   " }), 
    HIGHBALL(240, 10, 14, new String[] { " # ", " # ", "###" }), 
    HURRICANE(450, 10, 18, new String[] { "   ", "# #", " # " }), 
    MARGARITA(360, 18, 9, new String[] { "###", "   ", "# #" }), 
    OLD_FASHIONED(240, 13, 8, new String[] { " # ", "   ", "###" }), 
    WINE(240, 17, 10, new String[] { " # ", "# #", "   " }), 
    SHOT(30, 13, 7, new String[] { "###", " # ", " # " }), 
    SHERRY(60, 17, 7, new String[] { " # ", "# #", "###" }), 
    COUPE(180, 19, 8, new String[] { " # ", "# #", " # " });
    
    public static final float SPRITE_PIXELS = 32.0f;
    public static final int MB_PER_GLASS = 100;
    private final String name;
    private final float contentBottom;
    private final float contentHeight;
    private final int capacity;
    private final ModelResourceLocation modelLocation;
    private final String[] recipe;
    private final int recipeGlassCost;
    
    private GlasswareType(final int capacity, final int contentBottom, final int contentHeight, final String[] recipe) {
        this.capacity = capacity;
        this.contentBottom = contentBottom / 32.0f;
        this.contentHeight = contentHeight / 32.0f;
        this.recipe = recipe;
        final StringBuilder builder = new StringBuilder();
        for (final String s : recipe) {
            builder.append(s);
        }
        final String recipeString = builder.toString();
        final String recipeGlass = recipeString.replaceAll("#", "");
        this.recipeGlassCost = recipeGlass.length() * 100;
        this.name = this.name().toLowerCase(Locale.ENGLISH).replaceAll("_", "");
        this.modelLocation = new ModelResourceLocation("extratrees:glassware/" + this.name, "inventory");
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getName(@Nullable final String liquid) {
        if (liquid == null) {
            return I18N.localise("extratrees.item.glassware." + this.name);
        }
        return I18N.localise("extratrees.item.glassware." + this.name + ".usage", liquid);
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    public ModelResourceLocation getModelLocation() {
        return this.modelLocation;
    }
    
    public ItemStack get(final int i) {
        return ModuleAlcohol.drink.getStack(this, null);
    }
    
    public float getContentBottom() {
        return this.contentBottom;
    }
    
    public float getContentHeight() {
        return this.contentHeight;
    }
    
    public int getVolume() {
        return this.getCapacity();
    }
    
    public Object[] getRecipePattern(final Item castingItem) {
        return new Object[] { this.recipe, '#', castingItem };
    }
    
    public int getRecipeGlassCost() {
        return this.recipeGlassCost;
    }
}
