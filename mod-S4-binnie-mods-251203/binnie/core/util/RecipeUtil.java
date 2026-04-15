// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class RecipeUtil
{
    private final String modId;
    
    public RecipeUtil(final String modId) {
        this.modId = modId;
    }
    
    public void addRecipe(final String recipeName, final Block block, final Object... obj) {
        this.addRecipe(recipeName, new ItemStack(block), obj);
    }
    
    public void addRecipe(final String recipeName, final Item item, final Object... obj) {
        this.addRecipe(recipeName, new ItemStack(item), obj);
    }
    
    public void addRecipe(final String recipeName, final ItemStack itemstack, final Object... obj) {
        final ShapedOreRecipe recipe = new ShapedOreRecipe((ResourceLocation)null, itemstack, obj);
        recipe.setRegistryName(this.modId, recipeName);
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)recipe);
    }
    
    public void addShapelessRecipe(final String recipeName, final ItemStack itemstack, final Object... obj) {
        final ShapelessOreRecipe recipe = new ShapelessOreRecipe((ResourceLocation)null, itemstack, obj);
        recipe.setRegistryName(this.modId, recipeName);
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)recipe);
    }
    
    public void addRecipe(final String recipeName, final IRecipe recipe) {
        recipe.setRegistryName(new ResourceLocation(this.modId, recipeName));
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)recipe);
    }
}
