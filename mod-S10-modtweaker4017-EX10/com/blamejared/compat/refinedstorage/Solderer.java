// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.refinedstorage;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.refinedstorage.Solderer")
@ModOnly("refinedstorage")
@ZenRegister
@Deprecated
public class Solderer
{
    @ZenMethod
    @Deprecated
    public static void addRecipe(final String name, final IItemStack output, final int time, final IItemStack[] rows) {
        CraftTweakerAPI.logError("The solderer has been removed from refined storage in 1.6, nothing to do");
    }
    
    @ZenMethod
    @Deprecated
    public static void removeRecipe(final IItemStack output) {
        CraftTweakerAPI.logError("The solderer has been removed from refined storage in 1.6, nothing to do");
    }
}
