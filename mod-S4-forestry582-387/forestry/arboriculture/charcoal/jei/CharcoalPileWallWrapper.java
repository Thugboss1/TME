// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.charcoal.jei;

import com.google.common.collect.ImmutableList;
import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import forestry.api.arboriculture.ICharcoalPileWall;
import mezz.jei.api.recipe.IRecipeWrapper;

public class CharcoalPileWallWrapper implements IRecipeWrapper
{
    private final ICharcoalPileWall pileWall;
    
    public CharcoalPileWallWrapper(final ICharcoalPileWall pileWall) {
        this.pileWall = pileWall;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs(VanillaTypes.ITEM, (List)this.pileWall.getDisplayItems());
        final int amount = 9 + this.pileWall.getCharcoalAmount();
        final ItemStack charcoal = new ItemStack(Items.field_151044_h, amount, 1);
        final ItemStack ash = new ItemStack((Item)ModuleCore.getItems().ash, amount / 4);
        final ImmutableList<ItemStack> outputs = (ImmutableList<ItemStack>)ImmutableList.of((Object)charcoal, (Object)ash);
        ingredients.setOutputs(VanillaTypes.ITEM, (List)outputs);
    }
}
