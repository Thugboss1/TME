// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;

class FacadeRecipeWrapper implements IShapedCraftingRecipeWrapper
{
    private final ItemStack textureItem;
    private final ItemStack cableAnchor;
    private final ItemStack facade;
    
    FacadeRecipeWrapper(final ItemStack textureItem, final ItemStack cableAnchor, final ItemStack facade) {
        this.textureItem = textureItem;
        this.cableAnchor = cableAnchor;
        this.facade = facade;
    }
    
    public int getWidth() {
        return 3;
    }
    
    public int getHeight() {
        return 3;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> input = new ArrayList<ItemStack>(9);
        input.add(ItemStack.field_190927_a);
        input.add(this.cableAnchor);
        input.add(ItemStack.field_190927_a);
        input.add(this.cableAnchor);
        input.add(this.textureItem);
        input.add(this.cableAnchor);
        input.add(ItemStack.field_190927_a);
        input.add(this.cableAnchor);
        input.add(ItemStack.field_190927_a);
        ingredients.setInputs((Class)ItemStack.class, (List)input);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.facade);
    }
}
