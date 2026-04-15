// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.brewery;

import java.util.Arrays;
import vazkii.botania.common.item.ModItems;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.recipe.RecipeBrew;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class BreweryRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> input;
    private final List<ItemStack> output;
    private static final List<ItemStack> inputs;
    
    public BreweryRecipeWrapper(final RecipeBrew recipeBrew) {
        final ImmutableList.Builder<List<ItemStack>> inputBuilder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        final ImmutableList.Builder<ItemStack> outputBuilder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        final ImmutableList.Builder<ItemStack> containers = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        for (final ItemStack stack : BreweryRecipeWrapper.inputs) {
            final ItemStack brewed = recipeBrew.getOutput(stack);
            if (!brewed.func_190926_b()) {
                containers.add((Object)stack);
                outputBuilder.add((Object)brewed);
            }
        }
        inputBuilder.add((Object)containers.build());
        for (final Object o : recipeBrew.getInputs()) {
            if (o instanceof ItemStack) {
                inputBuilder.add((Object)ImmutableList.of((Object)o));
            }
            if (o instanceof String) {
                inputBuilder.add((Object)OreDictionary.getOres((String)o));
            }
        }
        this.input = (List<List<ItemStack>>)inputBuilder.build();
        this.output = (List<ItemStack>)outputBuilder.build();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.input);
        ingredients.setOutputLists(VanillaTypes.ITEM, (List)ImmutableList.of((Object)this.output));
    }
    
    static {
        inputs = Arrays.asList(new ItemStack(ModItems.vial), new ItemStack(ModItems.vial, 1, 1), new ItemStack(ModItems.incenseStick), new ItemStack(ModItems.bloodPendant));
    }
}
