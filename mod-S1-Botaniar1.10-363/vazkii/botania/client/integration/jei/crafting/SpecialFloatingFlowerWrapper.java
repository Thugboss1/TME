// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.crafting;

import javax.annotation.Nullable;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.item.EnumDyeColor;
import com.google.common.collect.ImmutableList;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import java.util.ArrayList;
import vazkii.botania.common.crafting.recipe.SpecialFloatingFlowerRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;

public class SpecialFloatingFlowerWrapper implements ICraftingRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private final ItemStack output;
    private final ResourceLocation name;
    
    public SpecialFloatingFlowerWrapper(final SpecialFloatingFlowerRecipe recipe) {
        this.inputs = new ArrayList<List<ItemStack>>();
        this.name = recipe.getRegistryName();
        this.inputs.add((List<ItemStack>)ImmutableList.of((Object)ItemBlockSpecialFlower.ofType(recipe.type)));
        final List<ItemStack> normalFloaters = new ArrayList<ItemStack>();
        for (final EnumDyeColor color : EnumDyeColor.values()) {
            normalFloaters.add(new ItemStack(ModBlocks.floatingFlower, 1, color.func_176765_a()));
        }
        this.inputs.add(normalFloaters);
        this.output = ItemBlockSpecialFlower.ofType(new ItemStack(ModBlocks.floatingSpecialFlower), recipe.type);
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.inputs);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.output);
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return this.name;
    }
}
