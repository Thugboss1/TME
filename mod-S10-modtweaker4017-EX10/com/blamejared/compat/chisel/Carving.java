// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.chisel;

import net.minecraft.item.ItemStack;
import crafttweaker.CraftTweakerAPI;
import team.chisel.api.carving.CarvingUtils;
import com.blamejared.mtlib.utils.BaseAction;
import com.blamejared.mtlib.helpers.InputHelper;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("mods.chisel.Carving")
@ModOnly("chisel")
public class Carving
{
    @ZenMethod
    public static void addGroup(final String name) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionAddGroup(name));
    }
    
    @ZenMethod
    public static void addVariation(final String groupName, final IItemStack stack) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionAddVariation(groupName, InputHelper.toStack(stack)));
    }
    
    @ZenMethod
    public static void removeGroup(final String name) {
        ModTweaker.LATE_REMOVALS.add((IAction)new ActionRemoveGroup(name));
    }
    
    @ZenMethod
    public static void removeVariation(final String groupName, final IItemStack stack) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionRemoveVariation(groupName, InputHelper.toStack(stack)));
    }
    
    private static class ActionAddGroup extends BaseAction
    {
        private String groupName;
        
        protected ActionAddGroup(final String groupName) {
            super("Carving");
            this.groupName = groupName;
        }
        
        public void apply() {
            if (CarvingUtils.getChiselRegistry().getSortedGroupNames().contains(this.groupName)) {
                CraftTweakerAPI.logError("Error trying to add a  Chisel Group that already exists! Group: " + this.groupName);
                return;
            }
            CarvingUtils.getChiselRegistry().addGroup(CarvingUtils.getDefaultGroupFor(this.groupName));
        }
        
        public String describe() {
            return "Adding chisel group called: " + this.groupName;
        }
    }
    
    private static class ActionAddVariation extends BaseAction
    {
        private String groupName;
        private ItemStack stack;
        
        protected ActionAddVariation(final String groupName, final ItemStack stack) {
            super("Variation");
            this.groupName = groupName;
            this.stack = stack;
        }
        
        public void apply() {
            CarvingUtils.getChiselRegistry().addVariation(this.groupName, CarvingUtils.variationFor(this.stack, 0));
        }
        
        public String describe() {
            return "Adding chisel variation for group: " + this.groupName + " and item: " + this.stack;
        }
    }
    
    private static class ActionRemoveGroup extends BaseAction
    {
        private String groupName;
        
        protected ActionRemoveGroup(final String groupName) {
            super("Carving");
            this.groupName = groupName;
        }
        
        public void apply() {
            if (!CarvingUtils.getChiselRegistry().getSortedGroupNames().contains(this.groupName)) {
                CraftTweakerAPI.logError("Error trying to remove Chisel Group that doesn't exist! Group: " + this.groupName);
                return;
            }
            CarvingUtils.getChiselRegistry().removeGroup(this.groupName);
        }
        
        public String describe() {
            return "Removing chisel group called: " + this.groupName;
        }
    }
    
    private static class ActionRemoveVariation extends BaseAction
    {
        private String groupName;
        private ItemStack item;
        
        protected ActionRemoveVariation(final String groupName, final ItemStack item) {
            super("Variation");
            this.groupName = groupName;
            this.item = item;
        }
        
        public void apply() {
            CarvingUtils.getChiselRegistry().removeVariation(this.item, this.groupName);
        }
        
        public String describe() {
            return "Removing chisel group called: " + this.groupName;
        }
    }
}
