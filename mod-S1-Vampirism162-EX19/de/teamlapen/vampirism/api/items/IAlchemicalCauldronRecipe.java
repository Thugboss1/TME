// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;

public interface IAlchemicalCauldronRecipe
{
    boolean areSameIngredients(final IAlchemicalCauldronRecipe p0);
    
    boolean canBeCooked(final int p0, final ISkillHandler<IHunterPlayer> p1);
    
    IAlchemicalCauldronRecipe configure(final int p0, final float p1, final int p2, @Nullable final ISkill... p3);
    
    int getCookingTime();
    
    IAlchemicalCauldronRecipe setCookingTime(final int p0);
    
    @Nonnull
    ItemStack getDescriptiveFluidStack();
    
    float getExperience();
    
    IAlchemicalCauldronRecipe setExperience(final float p0);
    
    @Nonnull
    ItemStack getIngredient();
    
    @Nonnull
    ItemStack getOutput();
    
    int getRequiredLevel();
    
    @Nonnull
    ISkill[] getRequiredSkills();
    
    @Nullable
    FluidStack isValidFluidItem(@Nonnull final ItemStack p0);
    
    @Nullable
    FluidStack isValidFluidStack(final FluidStack p0);
    
    boolean isValidLiquidItem(@Nonnull final ItemStack p0);
    
    IAlchemicalCauldronRecipe setRequirements(final int p0, @Nullable final ISkill... p1);
}
