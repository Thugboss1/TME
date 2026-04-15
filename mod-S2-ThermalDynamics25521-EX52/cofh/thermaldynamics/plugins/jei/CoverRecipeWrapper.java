// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.plugins.jei;

import java.util.List;
import com.google.common.collect.ImmutableList;
import cofh.thermaldynamics.duct.TDDucts;
import mezz.jei.api.ingredients.IIngredients;
import cofh.thermaldynamics.duct.attachments.cover.CoverHelper;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public class CoverRecipeWrapper extends BlankRecipeWrapper
{
    protected final ItemStack coverStack;
    protected final ItemStack coverBlock;
    
    public CoverRecipeWrapper(final ItemStack cover) {
        this.coverStack = ItemHelper.cloneStack(cover, 6);
        this.coverBlock = CoverHelper.getCoverItemStack(this.coverStack, false);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)ImmutableList.of((Object)this.coverBlock, (Object)TDDucts.structure.itemStack));
        ingredients.setOutputs((Class)ItemStack.class, (List)ImmutableList.of((Object)this.coverStack));
    }
}
