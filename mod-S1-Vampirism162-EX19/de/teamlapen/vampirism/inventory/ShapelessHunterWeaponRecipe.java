// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import java.util.Iterator;
import com.google.common.collect.Lists;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraft.item.ItemStack;
import java.util.List;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;

public class ShapelessHunterWeaponRecipe implements IHunterWeaponRecipe
{
    public final List<ItemStack> recipeItems;
    private final int requiredHunterLevel;
    private final ISkill[] requiredHunterSkills;
    private final int requiredLavaUnits;
    @Nonnull
    private final ItemStack recipeOutput;
    
    public ShapelessHunterWeaponRecipe(final List<ItemStack> recipeItems, @Nonnull final ItemStack recipeOutput, final int requiredHunterLevel, final ISkill[] requiredHunterSkills, final int requiredLavaUnits) {
        assert !recipeOutput.func_190926_b();
        this.recipeItems = recipeItems;
        this.requiredHunterLevel = requiredHunterLevel;
        this.requiredHunterSkills = requiredHunterSkills;
        this.requiredLavaUnits = requiredLavaUnits;
        this.recipeOutput = recipeOutput;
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
        final List<ItemStack> list = Lists.newArrayList((Iterable)this.recipeItems);
        for (int i = 0; i < inv.func_174923_h(); ++i) {
            for (int j = 0; j < inv.func_174922_i(); ++j) {
                final ItemStack itemstack = inv.func_70463_b(j, i);
                if (!itemstack.func_190926_b()) {
                    boolean flag = false;
                    for (final ItemStack itemstack2 : list) {
                        if (itemstack.func_77973_b() == itemstack2.func_77973_b() && (itemstack2.func_77960_j() == 32767 || itemstack.func_77960_j() == itemstack2.func_77960_j())) {
                            flag = true;
                            list.remove(itemstack2);
                            break;
                        }
                    }
                    if (!flag) {
                        return false;
                    }
                }
            }
        }
        return list.isEmpty();
    }
}
