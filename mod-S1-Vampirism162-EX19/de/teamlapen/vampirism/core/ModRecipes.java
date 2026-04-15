// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.recipes.RecipeVampireSword;

public class ModRecipes
{
    private static final RecipeVampireSword recipeHeartSeeker;
    private static final RecipeVampireSword recipeHeartStriker;
    
    static void registerRecipes(final IForgeRegistry<IRecipe> registry) {
        registry.register((IForgeRegistryEntry)ModRecipes.recipeHeartSeeker);
        registry.register((IForgeRegistryEntry)ModRecipes.recipeHeartStriker);
    }
    
    static {
        recipeHeartSeeker = new RecipeVampireSword("heartseeker", ModItems.heart_seeker) {};
        recipeHeartStriker = new RecipeVampireSword("heartstriker", ModItems.heart_striker) {
            @Override
            protected boolean check(final InventoryCrafting inv, final Item item, final int i, final int j) {
                if (inv.func_70463_b(i, j - 1).func_77973_b() == item && inv.func_70463_b(i - 1, j).func_77973_b() == item && inv.func_70463_b(i + 1, j).func_77973_b() == item && inv.func_70463_b(i - 1, j - 1).func_77973_b() == item && inv.func_70463_b(i + 1, j - 1).func_77973_b() == item) {
                    this.resultItem = this.func_77572_b(inv);
                    return true;
                }
                return false;
            }
        };
    }
}
