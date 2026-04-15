// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import de.teamlapen.vampirism.inventory.AlchemicalCauldronContainer;
import de.teamlapen.vampirism.client.gui.GuiAlchemicalCauldron;
import de.teamlapen.vampirism.inventory.AlchemicalCauldronCraftingManager;
import de.teamlapen.vampirism.inventory.HunterWeaponTableContainer;
import java.util.Collection;
import de.teamlapen.vampirism.inventory.HunterWeaponCraftingManager;
import de.teamlapen.vampirism.client.gui.GuiHunterWeaponTable;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModBlocks;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.BlankModPlugin;

@JEIPlugin
public class VampirismJEIPlugin extends BlankModPlugin
{
    public static final String HUNTER_WEAPON_RECIPE_UID = "vampirism.hunter_weapon";
    public static final String ALCHEMICAL_CAULDRON_RECIPE_UID = "vampirism.alchemical_cauldron";
    
    public void register(@Nonnull final IModRegistry registry) {
        final IJeiHelpers jeiHelpers = registry.getJeiHelpers();
        jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)ModBlocks.block_blood_fluid));
        jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Item)ModItems.blood_potion, 1, 32767));
        final IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        final IRecipeTransferRegistry recipeTransferRegistry = registry.getRecipeTransferRegistry();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new HunterWeaponRecipeCategory(guiHelper) });
        registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)new ShapedHunterWeaponRecipesHandler() });
        registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)new ShapelessHunterWeaponRecipeHandler() });
        registry.addRecipeClickArea((Class)GuiHunterWeaponTable.class, 113, 46, 28, 23, new String[] { "vampirism.hunter_weapon" });
        registry.addRecipeCategoryCraftingItem(new ItemStack((Block)ModBlocks.weapon_table), new String[] { "vampirism.hunter_weapon" });
        registry.addRecipes((Collection)HunterWeaponCraftingManager.getInstance().getRecipes());
        recipeTransferRegistry.addRecipeTransferHandler((Class)HunterWeaponTableContainer.class, "vampirism.hunter_weapon", 1, 16, 17, 36);
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new AlchemicalCauldronRecipeCategory(guiHelper) });
        registry.addRecipeHandlers(new IRecipeHandler[] { (IRecipeHandler)new AlchemicalCauldronRecipesHandler(jeiHelpers.getStackHelper()) });
        registry.addRecipes((Collection)AlchemicalCauldronCraftingManager.getInstance().getRecipes());
        registry.addRecipeCategoryCraftingItem(new ItemStack((Block)ModBlocks.alchemical_cauldron), new String[] { "vampirism.alchemical_cauldron" });
        registry.addRecipeClickArea((Class)GuiAlchemicalCauldron.class, 80, 35, 25, 16, new String[] { "vampirism.alchemical_cauldron" });
        recipeTransferRegistry.addRecipeTransferHandler((Class)AlchemicalCauldronContainer.class, "vampirism.alchemical_cauldron", 1, 2, 4, 36);
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry registry) {
        registry.useNbtForSubtypes(new Item[] { (Item)ModItems.armor_of_swiftness_feet, (Item)ModItems.armor_of_swiftness_chest, (Item)ModItems.armor_of_swiftness_head, (Item)ModItems.armor_of_swiftness_legs });
        registry.useNbtForSubtypes(new Item[] { ModItems.hunter_axe });
        registry.useNbtForSubtypes(new Item[] { (Item)ModItems.hunter_coat_feet, (Item)ModItems.hunter_coat_chest, (Item)ModItems.hunter_coat_head, (Item)ModItems.hunter_coat_legs });
        registry.useNbtForSubtypes(new Item[] { (Item)ModItems.obsidian_armor_feet, (Item)ModItems.obsidian_armor_chest, (Item)ModItems.obsidian_armor_legs, (Item)ModItems.obsidian_armor_head });
        registry.useNbtForSubtypes(new Item[] { ModItems.holy_water_bottle });
        registry.useNbtForSubtypes(new Item[] { ModItems.crossbow_arrow });
    }
}
