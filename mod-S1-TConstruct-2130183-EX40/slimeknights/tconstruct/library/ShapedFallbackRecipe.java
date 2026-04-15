// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library;

import java.util.Iterator;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class ShapedFallbackRecipe extends ShapedOreRecipe
{
    private Ingredient[] ignore;
    private int need;
    
    public ShapedFallbackRecipe(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer, final Ingredient[] ignore, final int need) {
        super(group, result, primer);
        this.ignore = ignore;
        this.need = need;
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, @Nonnull final World world) {
        if (!super.func_77569_a(inv, world)) {
            return false;
        }
        final int[] matches = new int[this.ignore.length];
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                for (int s = 0; s < this.ignore.length; ++s) {
                    if (this.ignore[s].apply(stack)) {
                        final int[] array = matches;
                        final int n = s;
                        ++array[n];
                        if (matches[s] >= this.need) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public static class Factory implements IRecipeFactory
    {
        public IRecipe parse(final JsonContext context, final JsonObject json) {
            final ShapedOreRecipe recipe = ShapedOreRecipe.factory(context, json);
            final CraftingHelper.ShapedPrimer primer = new CraftingHelper.ShapedPrimer();
            primer.width = recipe.getRecipeWidth();
            primer.height = recipe.getRecipeHeight();
            primer.mirrored = JsonUtils.func_151209_a(json, "mirrored", true);
            primer.input = recipe.func_192400_c();
            final ResourceLocation group = recipe.func_193358_e().isEmpty() ? null : new ResourceLocation(recipe.func_193358_e());
            final JsonArray elements = JsonUtils.func_151214_t(json, "ignore");
            final Ingredient[] ignore = new Ingredient[elements.size()];
            int i = 0;
            for (final JsonElement ele : elements) {
                ignore[i++] = CraftingHelper.getIngredient(ele, context);
            }
            final int need = JsonUtils.func_151208_a(json, "need", 1);
            return (IRecipe)new ShapedFallbackRecipe(group, recipe.func_77571_b(), primer, ignore, need);
        }
    }
}
