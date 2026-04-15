// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.binding;

import com.google.common.collect.Lists;
import mezz.jei.api.ingredients.IIngredients;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public class BindingRecipeJEI extends BlankRecipeWrapper
{
    @Nonnull
    private final List<ItemStack> inputs;
    @Nonnull
    private final ItemStack catalyst;
    @Nonnull
    private final ItemStack output;
    
    public BindingRecipeJEI(@Nonnull final List<ItemStack> input, @Nonnull final ItemStack catalyst, @Nonnull final ItemStack output) {
        this.inputs = input;
        this.catalyst = catalyst;
        this.output = output;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)Lists.newArrayList((Object[])new List[] { this.inputs, Lists.newArrayList((Object[])new ItemStack[] { this.catalyst }) }));
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
}
