// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;

public class ShapedHunterWeaponRecipe implements IHunterWeaponRecipe
{
    public final int recipeWidth;
    public final int recipeHeight;
    public final ItemStack[] recipeItems;
    private final int requiredHunterLevel;
    @Nonnull
    private final ISkill[] requiredHunterSkills;
    private final int requiredLavaUnits;
    @Nonnull
    private final ItemStack recipeOutput;
    
    public ShapedHunterWeaponRecipe(final int width, final int height, final ItemStack[] input, @Nonnull final ItemStack output, final int requiredHunterLevel, @Nonnull final ISkill[] requiredHunterSkills, final int requiredLavaUnits) {
        assert !output.func_190926_b();
        this.recipeWidth = width;
        this.recipeHeight = height;
        this.recipeItems = input;
        this.recipeOutput = output;
        this.requiredHunterLevel = requiredHunterLevel;
        this.requiredHunterSkills = requiredHunterSkills;
        this.requiredLavaUnits = requiredLavaUnits;
    }
    
    @Override
    public int getMinHunterLevel() {
        return this.requiredHunterLevel;
    }
    
    @Nonnull
    @Override
    public ItemStack getRecipeOutput() {
        return this.recipeOutput;
    }
    
    @Override
    public int getRequiredLavaUnits() {
        return this.requiredLavaUnits;
    }
    
    @Nonnull
    @Override
    public ISkill[] getRequiredSkills() {
        return this.requiredHunterSkills;
    }
    
    @Override
    public boolean matches(final InventoryCrafting inv, final World worldIn) {
        for (int x = 0; x <= 4 - this.recipeWidth; ++x) {
            for (int y = 0; y <= 4 - this.recipeHeight; ++y) {
                if (this.checkMatch(inv, x, y, true)) {
                    return true;
                }
                if (this.checkMatch(inv, x, y, false)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean checkMatch(final InventoryCrafting inv, final int startRow, final int startColumn, final boolean flip) {
        for (int x = 0; x < 4; ++x) {
            for (int y = 0; y < 4; ++y) {
                final int k = x - startRow;
                final int l = y - startColumn;
                ItemStack itemStack = ItemStack.field_190927_a;
                if (k >= 0 && l >= 0 && k < this.recipeWidth && l < this.recipeHeight) {
                    if (flip) {
                        itemStack = this.recipeItems[this.recipeWidth - k - 1 + l * this.recipeWidth];
                    }
                    else {
                        itemStack = this.recipeItems[k + l * this.recipeWidth];
                    }
                }
                final ItemStack itemstack1 = inv.func_70463_b(x, y);
                if (!itemStack.func_190926_b() || !itemstack1.func_190926_b()) {
                    if (itemStack.func_190926_b() || itemstack1.func_190926_b()) {
                        return false;
                    }
                    if (itemStack.func_77973_b() != itemstack1.func_77973_b()) {
                        return false;
                    }
                    if (itemStack.func_77960_j() != 32767 && itemStack.func_77960_j() != itemstack1.func_77960_j()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
