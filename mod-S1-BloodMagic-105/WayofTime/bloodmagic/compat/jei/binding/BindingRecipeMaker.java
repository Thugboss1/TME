// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.binding;

import javax.annotation.Nonnull;
import com.google.common.collect.BiMap;
import java.util.Iterator;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffectBinding;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffect;
import WayofTime.bloodmagic.util.ItemStackWrapper;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.ArrayList;
import WayofTime.bloodmagic.core.registry.AlchemyArrayRecipeRegistry;
import java.util.List;

public class BindingRecipeMaker
{
    @Nonnull
    public static List<BindingRecipeJEI> getRecipes() {
        final Map<List<ItemStack>, AlchemyArrayRecipeRegistry.AlchemyArrayRecipe> alchemyArrayRecipeMap = (Map<List<ItemStack>, AlchemyArrayRecipeRegistry.AlchemyArrayRecipe>)AlchemyArrayRecipeRegistry.getRecipes();
        final ArrayList<BindingRecipeJEI> recipes = new ArrayList<BindingRecipeJEI>();
        for (final Map.Entry<List<ItemStack>, AlchemyArrayRecipeRegistry.AlchemyArrayRecipe> itemStackAlchemyArrayRecipeEntry : alchemyArrayRecipeMap.entrySet()) {
            final List<ItemStack> input = itemStackAlchemyArrayRecipeEntry.getValue().getInput();
            final BiMap<ItemStackWrapper, AlchemyArrayEffect> catalystMap = itemStackAlchemyArrayRecipeEntry.getValue().catalystMap;
            for (final Map.Entry<ItemStackWrapper, AlchemyArrayEffect> entry : catalystMap.entrySet()) {
                final ItemStack catalyst = entry.getKey().toStack();
                if (AlchemyArrayRecipeRegistry.getAlchemyArrayEffect(input, catalyst) instanceof AlchemyArrayEffectBinding) {
                    final ItemStack output = ((AlchemyArrayEffectBinding)itemStackAlchemyArrayRecipeEntry.getValue().getAlchemyArrayEffectForCatalyst(catalyst)).outputStack;
                    final BindingRecipeJEI recipe = new BindingRecipeJEI(input, catalyst, output);
                    recipes.add(recipe);
                }
            }
        }
        return recipes;
    }
}
