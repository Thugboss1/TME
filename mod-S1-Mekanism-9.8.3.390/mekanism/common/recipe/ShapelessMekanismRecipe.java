// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.common.crafting.IRecipeFactory;
import mekanism.common.util.RecipeUtils;
import net.minecraft.inventory.InventoryCrafting;
import java.util.Iterator;
import net.minecraft.item.crafting.ShapedRecipes;
import com.google.gson.JsonParseException;
import net.minecraftforge.common.crafting.CraftingHelper;
import com.google.gson.JsonElement;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraft.nbt.NBTTagList;
import mekanism.common.Mekanism;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;

public class ShapelessMekanismRecipe extends ShapelessOreRecipe
{
    public ShapelessMekanismRecipe(final ResourceLocation group, final Block result, final Object... recipe) {
        this(group, new ItemStack(result), recipe);
    }
    
    public ShapelessMekanismRecipe(final ResourceLocation group, final Item result, final Object... recipe) {
        this(group, new ItemStack(result), recipe);
    }
    
    public ShapelessMekanismRecipe(final ResourceLocation group, final NonNullList<Ingredient> input, @Nonnull final ItemStack result) {
        super(group, (NonNullList)input, result);
    }
    
    public ShapelessMekanismRecipe(final ResourceLocation group, @Nonnull final ItemStack result, final Object... recipe) {
        super(group, result, recipe);
    }
    
    public static ShapelessMekanismRecipe create(final NBTTagCompound nbtTags) {
        if (!nbtTags.func_74764_b("result") || !nbtTags.func_74764_b("input")) {
            Mekanism.logger.error("[Mekanism] Shapeless recipe parse error: missing input or result compound tag.");
            return null;
        }
        final ItemStack result = new ItemStack(nbtTags.func_74775_l("result"));
        final NBTTagList list = nbtTags.func_150295_c("input", 10);
        if (result.func_190926_b() || list.func_74745_c() == 0) {
            Mekanism.logger.error("[Mekanism] Shapeless recipe parse error: invalid result stack or input data list.");
            return null;
        }
        final Object[] ret = new Object[list.func_74745_c()];
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound compound = list.func_150305_b(i);
            if (compound.func_74764_b("oredict")) {
                ret[i] = compound.func_74779_i("oredict");
            }
            else {
                if (!compound.func_74764_b("itemstack")) {
                    Mekanism.logger.error("[Mekanism] Shapeless recipe parse error: invalid input tag data key.");
                    return null;
                }
                ret[i] = new ItemStack(compound.func_74775_l("itemstack"));
            }
        }
        return new ShapelessMekanismRecipe(null, result, ret);
    }
    
    public static ShapelessMekanismRecipe factory(final JsonContext context, final JsonObject json) {
        final String group = JsonUtils.func_151219_a(json, "group", "");
        final NonNullList<Ingredient> ings = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final JsonElement ele : JsonUtils.func_151214_t(json, "ingredients")) {
            ings.add((Object)CraftingHelper.getIngredient(ele, context));
        }
        if (ings.isEmpty()) {
            throw new JsonParseException("No ingredients for shapeless recipe");
        }
        final ItemStack itemstack = ShapedRecipes.func_192405_a(JsonUtils.func_152754_s(json, "result"), true);
        return new ShapelessMekanismRecipe(group.isEmpty() ? null : new ResourceLocation(group), ings, itemstack);
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
        return RecipeUtils.getCraftingResult(inv, this.output.func_77946_l());
    }
    
    public static class RecipeFactory implements IRecipeFactory
    {
        public IRecipe parse(final JsonContext context, final JsonObject json) {
            return (IRecipe)ShapelessMekanismRecipe.factory(context, json);
        }
    }
}
