// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.crafting;

import cofh.core.util.helpers.ItemHelper;
import cofh.api.item.IColorableItem;
import cofh.core.util.helpers.ColorHelper;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShapelessColorRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapelessOreRecipe recipe = ShapelessOreRecipe.factory(context, json);
        return (IRecipe)new ShapelessColorRecipe(new ResourceLocation("cofh", "color_shapeless"), recipe.func_77571_b(), recipe.func_192400_c().toArray());
    }
    
    public static class ShapelessColorRecipe extends ShapelessOreRecipe
    {
        public ShapelessColorRecipe(final ResourceLocation group, final ItemStack result, final Object... recipe) {
            super(group, result, recipe);
        }
        
        @Nonnull
        public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
            ItemStack dyeStack = ItemStack.field_190927_a;
            ItemStack dyeStack2 = ItemStack.field_190927_a;
            ItemStack inputStack = ItemStack.field_190927_a;
            ItemStack outputStack = this.output.func_77946_l();
            int dyeIndex = 0;
            int colorableIndex = 0;
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    if (ColorHelper.isDye(stack) && dyeStack.func_190926_b()) {
                        dyeStack = stack.func_77946_l();
                        dyeIndex = i;
                    }
                    else if (ColorHelper.isDye(stack)) {
                        dyeStack2 = stack.func_77946_l();
                    }
                    if (stack.func_77973_b() instanceof IColorableItem) {
                        inputStack = stack;
                        colorableIndex = i;
                    }
                }
            }
            if (dyeStack.func_190926_b() || inputStack.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            outputStack = ItemHelper.copyTag(outputStack, inputStack);
            final IColorableItem colorableItem = (IColorableItem)outputStack.func_77973_b();
            if (dyeStack2.func_190926_b()) {
                colorableItem.applyColor(outputStack, ColorHelper.getDyeColor(dyeStack), (dyeIndex >= colorableIndex) ? 1 : 0);
            }
            else {
                colorableItem.applyColor(outputStack, ColorHelper.getDyeColor(dyeStack), 0);
                colorableItem.applyColor(outputStack, ColorHelper.getDyeColor(dyeStack2), 1);
            }
            return outputStack;
        }
        
        public boolean func_192399_d() {
            return true;
        }
    }
}
