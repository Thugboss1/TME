// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.crafttweaker;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.meteor.extrabotany.ExtraBotany;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.extrabotany.Lexicon")
@ModOnly("extrabotany")
@ZenRegister
public class Lexicon
{
    @ZenMethod
    public static void addDimensionPage(final String name, final String entry, final int page_number, final IItemStack[] outputs, final IIngredient[] inputs, final int[] mana) {
        ExtraBotany.LATE_ADDITIONS.add((IAction)new AddPageDimension(name, entry, page_number, outputs, inputs, mana));
    }
}
