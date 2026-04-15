// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import com.zuxelus.energycontrol.recipes.KitAssemblerRecipe;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.energycontrol.KitAssembler")
@ZenRegister
public class CraftTweakerIntegration
{
    @ZenMethod
    public static void addRecipe(final IItemStack input1, final IItemStack input2, final IItemStack input3, final IItemStack output, final int time) {
        KitAssemblerRecipe.addRecipe(new KitAssemblerRecipe(getStack(input1), getStack(input2), getStack(input3), getStack(output), time));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input1, final IItemStack input2, final IItemStack input3) {
        KitAssemblerRecipe.removeRecipe(getStack(input1), getStack(input2), getStack(input3), ItemStack.field_190927_a);
    }
    
    private static ItemStack getStack(final IItemStack stack) {
        return CraftTweakerMC.getItemStack(stack);
    }
}
