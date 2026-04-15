// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.recipe;

import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.ResourceLocation;

public class RecipeTypeProcessingOrdered extends RecipeTypeProcessing
{
    public static final RecipeTypeProcessingOrdered INSTANCE;
    public static final ResourceLocation NAME;
    
    @Override
    public ResourceLocation getName() {
        return RecipeTypeProcessingOrdered.NAME;
    }
    
    @Override
    public String getLocalizedName() {
        return I18n.func_74838_a("recipe.packagedauto.processing_ordered");
    }
    
    @Override
    public String getLocalizedNameShort() {
        return I18n.func_74838_a("recipe.packagedauto.processing_ordered.short");
    }
    
    @Override
    public IRecipeInfo getNewRecipeInfo() {
        return new RecipeInfoProcessingOrdered();
    }
    
    @Override
    public boolean isOrdered() {
        return true;
    }
    
    static {
        INSTANCE = new RecipeTypeProcessingOrdered();
        NAME = new ResourceLocation("packagedauto:processing_ordered");
    }
}
