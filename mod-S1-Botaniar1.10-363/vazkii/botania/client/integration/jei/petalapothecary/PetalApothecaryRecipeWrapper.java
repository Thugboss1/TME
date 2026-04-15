// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.petalapothecary;

import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.recipe.RecipePetals;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class PetalApothecaryRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> input;
    private final ItemStack output;
    
    public PetalApothecaryRecipeWrapper(final RecipePetals recipe) {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        for (final Object o : recipe.getInputs()) {
            if (o instanceof ItemStack) {
                builder.add((Object)ImmutableList.of((Object)o));
            }
            if (o instanceof String) {
                builder.add((Object)OreDictionary.getOres((String)o));
            }
        }
        this.input = (List<List<ItemStack>>)builder.build();
        this.output = recipe.getOutput();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.input);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.output);
    }
}
