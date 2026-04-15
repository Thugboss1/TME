// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.crafting;

import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Arrays;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.potion.PotionType;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;

public class TippedArrowRecipeWrapper implements IShapedCraftingRecipeWrapper
{
    private final List<ItemStack> inputs;
    private final ItemStack output;
    
    public TippedArrowRecipeWrapper(final PotionType type) {
        final ItemStack arrowStack = new ItemStack(Items.field_151032_g);
        final ItemStack lingeringPotion = PotionUtils.func_185188_a(new ItemStack((Item)Items.field_185156_bI), type);
        this.inputs = Arrays.asList(arrowStack, arrowStack, arrowStack, arrowStack, lingeringPotion, arrowStack, arrowStack, arrowStack, arrowStack);
        final ItemStack outputStack = new ItemStack(Items.field_185167_i, 8);
        this.output = PotionUtils.func_185188_a(outputStack, type);
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs(VanillaTypes.ITEM, this.inputs);
        ingredients.setOutput(VanillaTypes.ITEM, this.output);
    }
    
    @Override
    public int getWidth() {
        return 3;
    }
    
    @Override
    public int getHeight() {
        return 3;
    }
}
