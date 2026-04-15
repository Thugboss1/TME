// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.crafting;

import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.AugmentHelper;
import cofh.api.item.INBTCopyIngredient;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShapedUpgradeRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapedOreRecipe recipe = ShapedOreRecipe.factory(context, json);
        final CraftingHelper.ShapedPrimer primer = new CraftingHelper.ShapedPrimer();
        primer.width = recipe.getRecipeWidth();
        primer.height = recipe.getRecipeHeight();
        primer.mirrored = JsonUtils.func_151209_a(json, "mirrored", true);
        primer.input = recipe.func_192400_c();
        return (IRecipe)new ShapedUpgradeRecipe(new ResourceLocation("cofhcore", "upgrade_shaped"), recipe.func_77571_b(), primer);
    }
    
    public static class ShapedUpgradeRecipe extends ShapedOreRecipe
    {
        public ShapedUpgradeRecipe(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
            super(group, result, primer);
        }
        
        @Nonnull
        public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
            ItemStack inputStack = ItemStack.field_190927_a;
            ItemStack outputStack = this.output.func_77946_l();
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof INBTCopyIngredient) {
                    inputStack = stack;
                }
            }
            if (inputStack.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            final int outputLevel = AugmentHelper.getLevel(outputStack);
            outputStack = ItemHelper.copyTag(outputStack, inputStack);
            if (outputLevel != -1) {
                AugmentHelper.setLevel(outputStack, outputLevel);
            }
            return outputStack;
        }
        
        public boolean func_192399_d() {
            return true;
        }
    }
}
