// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.recipes;

import net.minecraft.item.Item;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeMixSalts extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        final AspectList aspects = new AspectList();
        int salts = 0;
        for (int l = inv.func_70302_i_(), i = 0; i < l; ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() != ItemsTAR.SALT_ESSENCE) {
                    return false;
                }
                ++salts;
                final AspectList al = ItemsTAR.SALT_ESSENCE.getAspects(stack);
                if (al != null) {
                    aspects.add(al);
                }
            }
        }
        return aspects.visSize() > 1 && aspects.visSize() <= 32 && salts > 1;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        final AspectList aspects = new AspectList();
        int salts = 0;
        for (int l = inv.func_70302_i_(), i = 0; i < l; ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() != ItemsTAR.SALT_ESSENCE) {
                    return ItemStack.field_190927_a;
                }
                ++salts;
                final AspectList al = ItemsTAR.SALT_ESSENCE.getAspects(stack);
                if (al != null) {
                    aspects.add(al);
                }
            }
        }
        return (aspects.visSize() > 1 && aspects.visSize() <= 32 && salts > 1) ? AspectUtil.salt(aspects) : ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height > 1;
    }
    
    public ItemStack func_77571_b() {
        return new ItemStack((Item)ItemsTAR.SALT_ESSENCE);
    }
    
    public boolean func_192399_d() {
        return true;
    }
}
