// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.item.Item;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;

public interface IAlchemicalCauldronCraftingManager
{
    void addRecipe(final IAlchemicalCauldronRecipe p0);
    
    IAlchemicalCauldronRecipe addRecipe(@Nonnull final Object p0, @Nonnull final Object p1, @Nullable final Object p2);
    
    IAlchemicalCauldronRecipe addRecipe(@Nonnull final Object p0, @Nonnull final Object p1, @Nullable final Object p2, final int p3, final int p4, final int p5, final ISkill... p6);
    
    @Nullable
    IAlchemicalCauldronRecipe findRecipe(@Nonnull final ItemStack p0, @Nonnull final ItemStack p1);
    
    @Nullable
    IAlchemicalCauldronRecipe findRecipe(final FluidStack p0, @Nonnull final ItemStack p1);
    
    int getLiquidColor(@Nonnull final ItemStack p0);
    
    void registerLiquidColor(@Nonnull final ItemStack p0, final int p1);
    
    void registerLiquidColor(final Item p0, final int p1);
}
