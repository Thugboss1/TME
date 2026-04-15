// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import java.awt.Color;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public abstract class HunterWeaponRecipeWrapper extends BlankRecipeWrapper
{
    private static final ItemStack lavaStack;
    @Nonnull
    private final IHunterWeaponRecipe recipe;
    
    protected HunterWeaponRecipeWrapper(@Nonnull final IHunterWeaponRecipe recipe) {
        this.recipe = recipe;
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        if (this.recipe.getRequiredLavaUnits() > 0) {
            minecraft.func_175599_af().func_175042_a(HunterWeaponRecipeWrapper.lavaStack, 83, 13);
        }
        final int x = 2;
        int y = 80;
        if (this.recipe.getMinHunterLevel() > 1) {
            final String level = UtilLib.translateFormatted("gui.vampirism.hunter_weapon_table.level", this.recipe.getMinHunterLevel());
            minecraft.field_71466_p.func_78276_b(level, x, y, Color.gray.getRGB());
            y += minecraft.field_71466_p.field_78288_b + 2;
        }
        if (this.recipe.getRequiredSkills().length > 0) {
            final StringBuilder skills = new StringBuilder();
            for (final ISkill skill : this.recipe.getRequiredSkills()) {
                skills.append(UtilLib.translate(skill.getUnlocalizedName())).append(" ");
            }
            final String skillText = UtilLib.translateFormatted("gui.vampirism.hunter_weapon_table.skill", skills.toString());
            minecraft.field_71466_p.func_78279_b(skillText, x, y, 132, Color.gray.getRGB());
        }
    }
    
    public void getIngredients(final IIngredients ingredients) {
        if (this.recipe.getRequiredLavaUnits() > 0) {
            final FluidStack fluidInput = new FluidStack(FluidRegistry.LAVA, this.recipe.getRequiredLavaUnits() * 200);
            ingredients.setInput((Class)FluidStack.class, (Object)fluidInput);
        }
    }
    
    static {
        lavaStack = new ItemStack(Items.field_151129_at);
    }
}
