// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.jei;

import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.block.ModBlocks;
import java.util.Collection;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.client.integration.jei.pedestal.HammerRecipeWrapper;
import com.meteor.extrabotany.common.crafting.recipe.RecipePedestal;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.oredict.OreDictionary;
import com.meteor.extrabotany.client.integration.jei.pedestal.HammerRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIExtraBotanyPlugin implements IModPlugin
{
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new HammerRecipeCategory(registry.getJeiHelpers().getGuiHelper()) });
    }
    
    public static boolean doesOreExist(final String key) {
        return OreDictionary.doesOreNameExist(key) && OreDictionary.getOres(key).stream().anyMatch(s -> s.func_77973_b() instanceof ItemBlock);
    }
    
    public void register(@Nonnull final IModRegistry registry) {
        registry.handleRecipes((Class)RecipePedestal.class, HammerRecipeWrapper::new, "extrabotany.pedestal");
        registry.addRecipes((Collection)ExtraBotanyAPI.pedestalRecipes, "extrabotany.pedestal");
        registry.addRecipeCatalyst((Object)new ItemStack(ModBlocks.pedestal), new String[] { "extrabotany.pedestal" });
        registry.addRecipeCatalyst((Object)new ItemStack(ModItems.hammerelementium), new String[] { "extrabotany.pedestal" });
        registry.addRecipeCatalyst((Object)new ItemStack(ModItems.hammermanasteel), new String[] { "extrabotany.pedestal" });
        registry.addRecipeCatalyst((Object)new ItemStack(ModItems.hammerterrasteel), new String[] { "extrabotany.pedestal" });
        registry.addRecipeCatalyst((Object)new ItemStack(ModItems.hammerultimate), new String[] { "extrabotany.pedestal" });
    }
}
