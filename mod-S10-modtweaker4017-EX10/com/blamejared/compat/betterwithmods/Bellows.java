// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import java.util.Map;
import betterwithmods.common.registry.BellowsManager;
import com.blamejared.mtlib.utils.BaseMapAddition;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import betterwithmods.util.item.Stack;
import com.blamejared.mtlib.helpers.InputHelper;
import betterwithmods.util.item.StackMap;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Bellows")
@ModOnly("betterwithmods")
@ZenRegister
public class Bellows
{
    @ZenMethod
    public static void set(final IItemStack stack, final float value) {
        final StackMap<Float> map = (StackMap<Float>)new StackMap((Object)1.0f);
        map.put(new Stack(InputHelper.toStack(stack)), (Object)value);
        ModTweaker.LATE_ADDITIONS.add((IAction)new Set(map));
    }
    
    public static class Set extends BaseMapAddition<Stack, Float>
    {
        protected Set(final StackMap<Float> map) {
            super("Set Bellows Item Weight", (Map)BellowsManager.bellowing, (Map)map);
        }
        
        protected String getRecipeInfo(final Map.Entry<Stack, Float> recipe) {
            return recipe.getKey().toString() + " -> " + recipe.getValue();
        }
    }
}
