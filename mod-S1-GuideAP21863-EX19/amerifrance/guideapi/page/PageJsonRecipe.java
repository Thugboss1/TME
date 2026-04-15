// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import net.minecraftforge.fml.common.registry.ForgeRegistries;
import amerifrance.guideapi.api.IRecipeRenderer;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;

public class PageJsonRecipe extends PageIRecipe
{
    private final ResourceLocation recipeId;
    
    public PageJsonRecipe(final ResourceLocation recipeId) {
        super(null, null);
        this.recipeId = recipeId;
    }
    
    public void init() {
        this.recipe = (IRecipe)ForgeRegistries.RECIPES.getValue(this.recipeId);
        this.iRecipeRenderer = PageIRecipe.getRenderer(this.recipe);
        this.isValid = (this.recipe != null && this.iRecipeRenderer != null);
    }
}
