// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import jeresources.jei.villager.VillagerCategory;
import jeresources.jei.dungeon.DungeonCategory;
import jeresources.jei.enchantment.EnchantmentCategory;
import jeresources.jei.mob.MobCategory;
import jeresources.jei.worldgen.WorldGenCategory;
import jeresources.jei.plant.PlantCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import jeresources.config.Settings;
import net.minecraft.item.ItemStack;
import jeresources.jei.enchantment.EnchantmentMaker;
import mezz.jei.api.ingredients.VanillaTypes;
import jeresources.registry.VillagerRegistry;
import jeresources.registry.DungeonRegistry;
import jeresources.registry.MobRegistry;
import jeresources.registry.PlantRegistry;
import java.util.Collection;
import jeresources.registry.WorldGenRegistry;
import jeresources.JEResources;
import jeresources.jei.enchantment.EnchantmentWrapper;
import jeresources.jei.villager.VillagerWrapper;
import jeresources.entry.VillagerEntry;
import jeresources.jei.dungeon.DungeonWrapper;
import jeresources.entry.DungeonEntry;
import jeresources.jei.mob.MobWrapper;
import jeresources.entry.MobEntry;
import jeresources.jei.plant.PlantWrapper;
import jeresources.entry.PlantEntry;
import jeresources.jei.worldgen.WorldGenWrapper;
import jeresources.entry.WorldGenEntry;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIConfig implements IModPlugin
{
    public static final String MOB = "jeresources.mob";
    public static final String DUNGEON = "jeresources.dungeon";
    public static final String WORLD_GEN = "jeresources.worldgen";
    public static final String PLANT = "jeresources.plant";
    public static final String ENCHANTMENT = "jeresources.enchantment";
    public static final String VILLAGER = "jeresources.villager";
    public static final String[] CATEGORIES;
    private static IJeiHelpers jeiHelpers;
    private static IJeiRuntime jeiRuntime;
    
    public void register(@Nonnull final IModRegistry registry) {
        registry.handleRecipes((Class)WorldGenEntry.class, WorldGenWrapper::new, "jeresources.worldgen");
        registry.handleRecipes((Class)PlantEntry.class, PlantWrapper::new, "jeresources.plant");
        registry.handleRecipes((Class)MobEntry.class, MobWrapper::new, "jeresources.mob");
        registry.handleRecipes((Class)DungeonEntry.class, DungeonWrapper::new, "jeresources.dungeon");
        registry.handleRecipes((Class)VillagerEntry.class, VillagerWrapper::new, "jeresources.villager");
        registry.handleRecipes((Class)EnchantmentWrapper.class, recipe -> recipe, "jeresources.enchantment");
        JEResources.PROXY.initCompatibility();
        registry.addRecipes((Collection)WorldGenRegistry.getInstance().getWorldGen(), "jeresources.worldgen");
        registry.addRecipes((Collection)PlantRegistry.getInstance().getAllPlants(), "jeresources.plant");
        registry.addRecipes((Collection)MobRegistry.getInstance().getMobs(), "jeresources.mob");
        registry.addRecipes((Collection)DungeonRegistry.getInstance().getDungeons(), "jeresources.dungeon");
        registry.addRecipes((Collection)VillagerRegistry.getInstance().getVillagers(), "jeresources.villager");
        registry.addRecipes((Collection)EnchantmentMaker.createRecipes(registry.getIngredientRegistry().getAllIngredients(VanillaTypes.ITEM)), "jeresources.enchantment");
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        JEIConfig.jeiRuntime = jeiRuntime;
        hideCategories(Settings.hiddenCategories);
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        JEIConfig.jeiHelpers = registry.getJeiHelpers();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new PlantCategory(), (IRecipeCategory)new WorldGenCategory(), (IRecipeCategory)new MobCategory(), (IRecipeCategory)new EnchantmentCategory(), (IRecipeCategory)new DungeonCategory(), (IRecipeCategory)new VillagerCategory() });
    }
    
    public static void resetCategories() {
        if (JEIConfig.jeiRuntime != null) {
            for (final String category : JEIConfig.CATEGORIES) {
                JEIConfig.jeiRuntime.getRecipeRegistry().unhideRecipeCategory(category);
            }
        }
    }
    
    public static void hideCategories(final String[] categories) {
        if (JEIConfig.jeiRuntime != null) {
            for (final String category : categories) {
                JEIConfig.jeiRuntime.getRecipeRegistry().hideRecipeCategory("jeresources." + category);
            }
        }
    }
    
    public static IJeiHelpers getJeiHelpers() {
        return JEIConfig.jeiHelpers;
    }
    
    static {
        CATEGORIES = new String[] { "jeresources.mob", "jeresources.dungeon", "jeresources.worldgen", "jeresources.plant", "jeresources.enchantment", "jeresources.villager" };
    }
}
