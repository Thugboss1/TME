// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.recipes;

import java.util.Objects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.api.EdibleAspect;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.utils.Foods;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeApplySalt extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        Item food = null;
        NBTTagCompound nbt = null;
        int foodq = 0;
        int dmg = 0;
        final AspectList aspects = new AspectList();
        for (int l = inv.func_70302_i_(), i = 0; i < l; ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() != ItemsTAR.SALT_ESSENCE && Foods.isFood(stack.func_77973_b())) {
                    if (food != null) {
                        if (stack.func_77973_b() != food || stack.func_77952_i() != dmg || !nbtEqual(nbt, stack.func_77978_p())) {
                            return false;
                        }
                        ++foodq;
                    }
                    else {
                        food = stack.func_77973_b();
                        dmg = stack.func_77952_i();
                        nbt = stack.func_77978_p();
                        ++foodq;
                    }
                }
                final AspectList al = ItemsTAR.SALT_ESSENCE.getAspects(stack);
                if (al != null) {
                    aspects.add(al);
                }
            }
        }
        if (aspects.size() > 0 && food != null && foodq > 0) {
            final ItemStack s = new ItemStack(food, foodq, dmg);
            if (nbt != null) {
                s.func_77982_d(nbt);
            }
            final ItemStack res = EdibleAspect.applyToFoodStack(s, aspects);
            return EdibleAspect.getSalt(res).visSize() <= 32;
        }
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        Item food = null;
        NBTTagCompound nbt = null;
        int foodq = 0;
        int dmg = 0;
        final AspectList aspects = new AspectList();
        for (int l = inv.func_70302_i_(), i = 0; i < l; ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() != ItemsTAR.SALT_ESSENCE && Foods.isFood(stack.func_77973_b())) {
                    if (food != null) {
                        if (stack.func_77973_b() != food || stack.func_77952_i() != dmg || !nbtEqual(nbt, stack.func_77978_p())) {
                            return ItemStack.field_190927_a;
                        }
                        ++foodq;
                    }
                    else {
                        food = stack.func_77973_b();
                        dmg = stack.func_77952_i();
                        nbt = stack.func_77978_p();
                        ++foodq;
                    }
                }
                final AspectList al = ItemsTAR.SALT_ESSENCE.getAspects(stack);
                if (al != null) {
                    aspects.add(al);
                }
            }
        }
        if (aspects.size() > 0 && food != null && foodq > 0) {
            final ItemStack s = new ItemStack(food, foodq, dmg);
            if (nbt != null) {
                s.func_77982_d(nbt);
            }
            final ItemStack res = EdibleAspect.applyToFoodStack(s, aspects);
            return (EdibleAspect.getSalt(res).visSize() <= 32) ? res : ItemStack.field_190927_a;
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
