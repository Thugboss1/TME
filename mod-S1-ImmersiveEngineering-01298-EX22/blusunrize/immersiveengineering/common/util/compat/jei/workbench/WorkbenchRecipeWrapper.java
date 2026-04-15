// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.workbench;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.api.crafting.MultiblockRecipe;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.MultiblockRecipeWrapper;

public class WorkbenchRecipeWrapper extends MultiblockRecipeWrapper
{
    String blueprintCategory;
    
    public WorkbenchRecipeWrapper(final BlueprintCraftingRecipe recipe) {
        super(recipe);
        this.blueprintCategory = recipe.blueprintCategory;
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
    
    public boolean handleClick(@Nonnull final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
}
