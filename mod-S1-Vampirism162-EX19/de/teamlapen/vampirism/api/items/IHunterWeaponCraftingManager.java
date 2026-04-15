// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.util.NonNullList;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IHunterWeaponCraftingManager
{
    IHunterWeaponRecipe addRecipe(@Nonnull final ItemStack p0, final int p1, @Nullable final ISkill p2, final int p3, final Object... p4);
    
    IHunterWeaponRecipe addRecipe(@Nonnull final ItemStack p0, final int p1, @Nonnull final ISkill[] p2, final int p3, final Object... p4);
    
    void addRecipe(final IHunterWeaponRecipe p0);
    
    IHunterWeaponRecipe addShapelessRecipe(@Nonnull final ItemStack p0, final int p1, @Nonnull final ISkill[] p2, final int p3, final Object... p4);
    
    IHunterWeaponRecipe addShapelessRecipe(@Nonnull final ItemStack p0, final int p1, @Nullable final ISkill p2, final int p3, final Object... p4);
    
    @Nullable
    IHunterWeaponRecipe findMatchingRecipe(final InventoryCrafting p0, final World p1, final int p2, final ISkillHandler<IHunterPlayer> p3, final int p4);
    
    @Nonnull
    ItemStack findMatchingRecipeResult(final InventoryCrafting p0, final World p1, final int p2, final ISkillHandler<IHunterPlayer> p3, final int p4);
    
    NonNullList<ItemStack> getRemainingItems(final InventoryCrafting p0, final World p1, final int p2, final ISkillHandler<IHunterPlayer> p3, final int p4);
}
