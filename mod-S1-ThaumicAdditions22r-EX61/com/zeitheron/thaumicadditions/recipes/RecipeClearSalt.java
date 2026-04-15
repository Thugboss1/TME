// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.recipes;

import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import com.zeitheron.thaumicadditions.api.EdibleAspect;
import com.zeitheron.thaumicadditions.utils.Foods;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeClearSalt extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean water = false;
        Item food = null;
        NBTTagCompound nbt = null;
        int foodq = 0;
        int dmg = 0;
        boolean hasAspects = false;
        for (int l = inv.func_70302_i_(), i = 0; i < l; ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (Foods.isFood(stack.func_77973_b())) {
                    if (food != null) {
                        if (stack.func_77973_b() != food || stack.func_77952_i() != dmg || !nbtEqual(nbt, stack.func_77978_p())) {
                            return false;
                        }
                        ++foodq;
                    }
                    food = stack.func_77973_b();
                    dmg = stack.func_77952_i();
                    nbt = stack.func_77978_p();
                    hasAspects = (EdibleAspect.getSalt(stack).visSize() > 0);
                    ++foodq;
                }
                else {
                    if (stack.func_77973_b() != Items.field_151131_as) {
                        return false;
                    }
                    if (water) {
                        return false;
                    }
                    water = true;
                }
            }
        }
        return food != null && foodq > 0 && hasAspects && water;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        boolean water = false;
        Item food = null;
        NBTTagCompound nbt = null;
        int foodq = 0;
        int dmg = 0;
        boolean hasAspects = false;
        for (int l = inv.func_70302_i_(), i = 0; i < l; ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (Foods.isFood(stack.func_77973_b())) {
                    if (food != null) {
                        if (stack.func_77973_b() != food || stack.func_77952_i() != dmg || !nbtEqual(nbt, stack.func_77978_p())) {
                            return ItemStack.field_190927_a;
                        }
                        ++foodq;
                    }
                    food = stack.func_77973_b();
                    dmg = stack.func_77952_i();
                    nbt = stack.func_77978_p();
                    hasAspects = (EdibleAspect.getSalt(stack).visSize() > 0);
                    ++foodq;
                }
                else {
                    if (stack.func_77973_b() != Items.field_151131_as) {
                        return ItemStack.field_190927_a;
                    }
                    if (water) {
                        return ItemStack.field_190927_a;
                    }
                    water = true;
                }
            }
        }
        if (food != null && foodq > 0 && hasAspects && water) {
            final ItemStack s = new ItemStack(food, foodq, dmg);
            if (nbt != null) {
                s.func_77982_d(nbt);
            }
            return EdibleAspect.withoutSalt(s);
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height > 1;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    private static boolean nbtEqual(final NBTTagCompound a, final NBTTagCompound b) {
        return Objects.equals(a, b);
    }
}
