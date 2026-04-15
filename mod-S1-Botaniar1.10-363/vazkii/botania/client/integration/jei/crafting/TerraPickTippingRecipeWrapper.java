// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.crafting;

import javax.annotation.Nullable;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import vazkii.botania.common.item.equipment.tool.terrasteel.ItemTerraPick;
import com.google.common.collect.ImmutableList;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.crafting.recipe.TerraPickTippingRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;

public class TerraPickTippingRecipeWrapper implements ICraftingRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private final ItemStack output;
    private final ResourceLocation name;
    
    public TerraPickTippingRecipeWrapper(final TerraPickTippingRecipe recipe) {
        this.inputs = (List<List<ItemStack>>)ImmutableList.of((Object)ImmutableList.of((Object)new ItemStack(ModItems.terraPick)), (Object)ImmutableList.of((Object)new ItemStack(ModItems.elementiumPick)));
        ItemTerraPick.setTipped(this.output = new ItemStack(ModItems.terraPick));
        this.name = recipe.getRegistryName();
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
