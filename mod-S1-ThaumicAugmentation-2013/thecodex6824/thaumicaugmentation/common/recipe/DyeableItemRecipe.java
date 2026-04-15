// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import java.util.Iterator;
import net.minecraft.item.EnumDyeColor;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.DyeUtils;
import thecodex6824.thaumicaugmentation.api.item.IDyeableItem;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.RecipesArmorDyes;

public class DyeableItemRecipe extends RecipesArmorDyes
{
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean hasDyedItem = false;
        boolean hasDye = false;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof IDyeableItem) {
                    if (hasDyedItem) {
                        return false;
                    }
                    hasDyedItem = true;
                }
                else {
                    if (!DyeUtils.isDye(stack)) {
                        return false;
                    }
                    hasDye = true;
                }
            }
        }
        return hasDyedItem && hasDye;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack toDye = ItemStack.field_190927_a;
        final ArrayList<ItemStack> dyes = new ArrayList<ItemStack>();
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (stack.func_77973_b() instanceof IDyeableItem) {
                    if (!toDye.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    toDye = stack;
                }
                else {
                    if (!DyeUtils.isDye(stack)) {
                        return ItemStack.field_190927_a;
                    }
                    dyes.add(stack);
                }
            }
        }
        if (!toDye.func_190926_b() && dyes.size() > 0) {
            final ItemStack toOutput = toDye.func_77946_l();
            toOutput.func_190920_e(1);
            final int oldColor = ((IDyeableItem)toOutput.func_77973_b()).getDyedColor(toOutput);
            final float[] totalComponents = { (oldColor >> 16 & 0xFF) / 255.0f, (oldColor >> 8 & 0xFF) / 255.0f, (oldColor & 0xFF) / 255.0f };
            float totalMaximum = Math.max(totalComponents[0], Math.max(totalComponents[1], totalComponents[2]));
            for (final ItemStack d : dyes) {
                final float[] dyeColor = DyeUtils.colorFromStack(d).get().func_193349_f();
                final float[] array = totalComponents;
                final int n = 0;
                array[n] += dyeColor[0];
                final float[] array2 = totalComponents;
                final int n2 = 1;
                array2[n2] += dyeColor[1];
                final float[] array3 = totalComponents;
                final int n3 = 2;
                array3[n3] += dyeColor[2];
                totalMaximum += Math.max(dyeColor[0], Math.max(dyeColor[1], dyeColor[2]));
            }
            final float[] array4 = totalComponents;
            final int n4 = 0;
            array4[n4] /= dyes.size() + 1;
            final float[] array5 = totalComponents;
            final int n5 = 1;
            array5[n5] /= dyes.size() + 1;
            final float[] array6 = totalComponents;
            final int n6 = 2;
            array6[n6] /= dyes.size() + 1;
            totalMaximum /= dyes.size() + 1;
            final float gainFactor = totalMaximum / Math.max(totalComponents[0], Math.max(totalComponents[1], totalComponents[2]));
            final float[] array7 = totalComponents;
            final int n7 = 0;
            array7[n7] *= gainFactor;
            final float[] array8 = totalComponents;
            final int n8 = 1;
            array8[n8] *= gainFactor;
            final float[] array9 = totalComponents;
            final int n9 = 2;
            array9[n9] *= gainFactor;
            final int newColor = ((int)(totalComponents[0] * 255.0f) << 16) + ((int)(totalComponents[1] * 255.0f) << 8) + (int)(totalComponents[2] * 255.0f);
            ((IDyeableItem)toOutput.func_77973_b()).setDyedColor(toOutput, newColor);
            return toOutput;
        }
        return ItemStack.field_190927_a;
    }
}
