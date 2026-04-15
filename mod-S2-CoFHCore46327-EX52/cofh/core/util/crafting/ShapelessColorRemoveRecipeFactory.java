// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.crafting;

import cofh.core.util.helpers.ItemHelper;
import cofh.api.item.IColorableItem;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShapelessColorRemoveRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapelessOreRecipe recipe = ShapelessOreRecipe.factory(context, json);
        return (IRecipe)new ShapelessColorRemoveRecipe(new ResourceLocation("cofh", "color_remove_shapeless"), recipe.func_77571_b(), recipe.func_192400_c().toArray());
    }
    
    public static class ShapelessColorRemoveRecipe extends ShapelessOreRecipe
    {
        public ShapelessColorRemoveRecipe(final ResourceLocation group, final ItemStack result, final Object... recipe) {
            super(group, result, recipe);
        }
        
        @Nonnull
        public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
            ItemStack inputStack = ItemStack.field_190927_a;
            ItemStack outputStack = this.output.func_77946_l();
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof IColorableItem) {
                    inputStack = stack;
                }
            }
            if (inputStack.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            outputStack = ItemHelper.copyTag(outputStack, inputStack);
            ((IColorableItem)outputStack.func_77973_b()).removeColor(outputStack);
            return outputStack;
        }
        
        public boolean func_192399_d() {
            return true;
        }
    }
}
