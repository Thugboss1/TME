// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.crafttweaker;

import net.minecraft.item.ItemStack;
import com.buuz135.industrial.utils.apihandlers.RecipeHandlers;
import com.buuz135.industrial.api.recipe.LaserDrillEntry;
import crafttweaker.IAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.industrialforegoing.LaserDrill")
public class CTLaserDrill
{
    @ZenMethod
    public static void add(final int meta, final IItemStack output, final int weight) {
        throw new UnsupportedOperationException("Deprecated API Method since v1.12.0, use the new config for the Laser Drill located in config/laser_drill_ores");
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        throw new UnsupportedOperationException("Deprecated API Method since v1.12.0, use the new config for the Laser Drill located in config/laser_drill_ores");
    }
    
    private static class Add implements IAction
    {
        private final LaserDrillEntry entry;
        
        private Add(final LaserDrillEntry entry) {
            this.entry = entry;
        }
        
        public void apply() {
            RecipeHandlers.LASER_ENTRIES.put((Object)CTAction.ADD, (Object)this.entry);
        }
        
        public String describe() {
            return "Adding Laser drill " + this.entry.getStack().func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack stack;
        
        private Remove(final ItemStack stack) {
            this.stack = stack;
        }
        
        public void apply() {
        }
        
        public String describe() {
            return "Removing Laser Drill entry " + this.stack.func_82833_r();
        }
    }
}
