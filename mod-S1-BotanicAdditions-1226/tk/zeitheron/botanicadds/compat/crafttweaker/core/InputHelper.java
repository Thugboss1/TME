// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.compat.crafttweaker.core;

import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import net.minecraft.item.crafting.Ingredient;
import crafttweaker.api.item.IIngredient;

public class InputHelper
{
    public static Ingredient toIngredient(final IIngredient iIng) {
        if (iIng == null) {
            return Ingredient.field_193370_a;
        }
        final Object internal = iIng.getInternal();
        if (iIng instanceof IItemStack) {
            return Ingredient.func_193369_a(new ItemStack[] { toStack((IItemStack)iIng) });
        }
        if (!(internal instanceof Ingredient)) {
            return Ingredient.field_193370_a;
        }
        return (Ingredient)internal;
    }
    
    public static ItemStack toStack(final IItemStack iStack) {
        if (iStack == null) {
            return ItemStack.field_190927_a;
        }
        final Object internal = iStack.getInternal();
        if (!(internal instanceof ItemStack)) {
            return ItemStack.field_190927_a;
        }
        return (ItemStack)internal;
    }
}
