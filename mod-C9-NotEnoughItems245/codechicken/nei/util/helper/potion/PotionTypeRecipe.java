// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util.helper.potion;

import net.minecraft.potion.PotionUtils;
import net.minecraft.potion.PotionType;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;

public class PotionTypeRecipe implements IPotionRecipe
{
    private ItemStack input;
    private Ingredient ingredient;
    private ItemStack output;
    
    public PotionTypeRecipe(final ItemStack input, final Ingredient ingredient, final PotionType outputType) {
        this.ingredient = ingredient;
        this.input = input.func_77946_l();
        this.output = PotionUtils.func_185188_a(input, outputType);
    }
    
    @Override
    public ItemStack getRecipeOutput() {
        return this.output;
    }
    
    @Override
    public ItemStack getRecipeInput() {
        return this.input;
    }
    
    @Override
    public Ingredient getRecipeIngredient() {
        return this.ingredient;
    }
}
