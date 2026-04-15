// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;

public class RecipeTransferErrorInternal implements IRecipeTransferError
{
    public static final RecipeTransferErrorInternal INSTANCE;
    
    private RecipeTransferErrorInternal() {
    }
    
    @Override
    public Type getType() {
        return Type.INTERNAL;
    }
    
    @Override
    public void showError(final Minecraft minecraft, final int mouseX, final int mouseY, final IRecipeLayout recipeLayout, final int recipeX, final int recipeY) {
    }
    
    static {
        INSTANCE = new RecipeTransferErrorInternal();
    }
}
