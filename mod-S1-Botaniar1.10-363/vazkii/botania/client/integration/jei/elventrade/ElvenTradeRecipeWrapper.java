// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.elventrade;

import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.recipe.RecipeElvenTrade;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class ElvenTradeRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> input;
    private final List<ItemStack> outputs;
    
    public ElvenTradeRecipeWrapper(final RecipeElvenTrade recipe) {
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
        this.outputs = (List<ItemStack>)ImmutableList.copyOf((Collection)recipe.getOutputs());
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.input);
        ingredients.setOutputs(VanillaTypes.ITEM, (List)this.outputs);
    }
}
