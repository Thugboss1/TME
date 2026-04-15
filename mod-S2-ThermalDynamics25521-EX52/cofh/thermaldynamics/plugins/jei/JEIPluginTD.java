// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.plugins.jei;

import java.util.Iterator;
import net.minecraft.init.Blocks;
import cofh.thermaldynamics.duct.attachments.cover.CoverHelper;
import net.minecraft.item.ItemStack;
import cofh.thermaldynamics.item.ItemCover;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import net.minecraft.item.Item;
import cofh.thermaldynamics.init.TDItems;
import mezz.jei.api.ISubtypeRegistry;
import cofh.thermaldynamics.init.TDProps;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIPluginTD implements IModPlugin
{
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        CoverRecipeCategory.register(registry);
    }
    
    public void register(final IModRegistry registry) {
        CoverRecipeCategory.initialize(registry);
        if (!TDProps.showCoversInJEI) {
            blacklistCovers(registry.getJeiHelpers().getIngredientBlacklist());
        }
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        subtypeRegistry.registerSubtypeInterpreter((Item)TDItems.itemCover, itemStack -> {
            final ItemStack block = CoverHelper.getCoverItemStack(itemStack, false);
            return "thermaldynamics:cover|" + block.func_77973_b().getRegistryName() + "@" + block.func_77960_j();
        });
    }
    
    private static void blacklistCovers(final IIngredientBlacklist ingredientBlacklist) {
        for (final ItemStack stack : ItemCover.getCoverList()) {
            final ItemStack coverBlock = CoverHelper.getCoverItemStack(stack, false);
            if (coverBlock.func_77973_b() == Item.func_150898_a(Blocks.field_150348_b) && coverBlock.func_77960_j() == 0) {
                continue;
            }
            ingredientBlacklist.addIngredientToBlacklist((Object)stack);
        }
    }
}
