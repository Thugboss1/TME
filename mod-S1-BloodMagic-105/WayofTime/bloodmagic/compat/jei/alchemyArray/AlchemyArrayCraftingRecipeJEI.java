// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.alchemyArray;

import com.google.common.collect.Lists;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.util.NonNullList;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyArray;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class AlchemyArrayCraftingRecipeJEI implements IRecipeWrapper
{
    @Nonnull
    private final List<ItemStack> inputs;
    @Nullable
    private final List<ItemStack> catalyst;
    @Nonnull
    private final ItemStack output;
    
    public AlchemyArrayCraftingRecipeJEI(final RecipeAlchemyArray array) {
        this.inputs = (List<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])array.getInput().func_193365_a());
        this.catalyst = (List<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])array.getCatalyst().func_193365_a());
        this.output = array.getOutput();
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)Lists.newArrayList((Object[])new List[] { this.inputs, this.catalyst }));
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
}
