// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.world.World;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.InventoryCrafting;

public interface IHunterWeaponRecipe
{
    default ItemStack getCraftingResult(final InventoryCrafting inv) {
        return this.getRecipeOutput().func_77946_l();
    }
    
    default NonNullList<Ingredient> getIngredients() {
        return (NonNullList<Ingredient>)NonNullList.func_191196_a();
    }
    
    int getMinHunterLevel();
    
    ItemStack getRecipeOutput();
    
    default NonNullList<ItemStack> getRemainingItems(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
    
    int getRequiredLavaUnits();
    
    @Nonnull
    ISkill[] getRequiredSkills();
    
    default boolean isHidden() {
        return false;
    }
    
    boolean matches(final InventoryCrafting p0, final World p1);
}
