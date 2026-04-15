// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.crafting;

import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionType;
import java.util.ArrayList;
import java.util.List;

public final class TippedArrowRecipeMaker
{
    public static List<TippedArrowRecipeWrapper> getTippedArrowRecipes() {
        final List<TippedArrowRecipeWrapper> recipes = new ArrayList<TippedArrowRecipeWrapper>();
        for (final ResourceLocation potionTypeResourceLocation : PotionType.field_185176_a.func_148742_b()) {
            final PotionType potionType = (PotionType)PotionType.field_185176_a.func_82594_a((Object)potionTypeResourceLocation);
            final TippedArrowRecipeWrapper recipe = new TippedArrowRecipeWrapper(potionType);
            recipes.add(recipe);
        }
        return recipes;
    }
    
    private TippedArrowRecipeMaker() {
    }
}
