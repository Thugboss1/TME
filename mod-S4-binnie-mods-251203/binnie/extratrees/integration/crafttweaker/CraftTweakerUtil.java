// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.crafttweaker;

import net.minecraftforge.fluids.FluidStack;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IIngredient;

public class CraftTweakerUtil
{
    public static ItemStack getItemStack(final IIngredient item) {
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        final Object internal = item.getInternal();
        if (!(internal instanceof ItemStack)) {
            CraftTweakerAPI.logError("Not a valid item stack: " + item);
            return ItemStack.field_190927_a;
        }
        return (ItemStack)internal;
    }
    
    public static FluidStack getLiquidStack(final IIngredient stack) {
        if (stack == null || !(stack.getInternal() instanceof FluidStack)) {
            return null;
        }
        return (FluidStack)stack.getInternal();
    }
}
