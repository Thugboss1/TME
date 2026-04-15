// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.handlers;

import crafttweaker.api.item.IIngredient;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import thaumcraft.api.internal.WeightedRandomLoot;
import java.util.ArrayList;
import com.blamejared.mtlib.helpers.LogHelper;
import thaumcraft.api.ThaumcraftApi;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thaumcraft.LootBag")
@ZenRegister
@ModOnly("thaumcraft")
public class LootBag
{
    @ZenMethod
    public static void addLoot(final WeightedItemStack stack, final int[] bagTypes) {
        if (bagTypes == null || bagTypes.length <= 0) {
            CraftTweakerAPI.logError("Invalid array size (or null) for LootBag!");
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(stack.getStack()), (int)stack.getPercent(), bagTypes));
    }
    
    @ZenMethod
    public static void removeLoot(final IItemStack stack, final int[] bagTypes) {
        if (bagTypes == null || bagTypes.length <= 0) {
            CraftTweakerAPI.logError("Invalid array size (or null) for LootBag!");
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Remove(stack, bagTypes));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack stack;
        private int chance;
        private int[] bagTypes;
        
        public Add(final ItemStack stack, final int chance, final int[] bagTypes) {
            super("LootBag");
            this.stack = stack;
            this.chance = chance;
            this.bagTypes = bagTypes;
        }
        
        public void apply() {
            ThaumcraftApi.addLootBagItem(this.stack, this.chance, this.bagTypes);
        }
        
        public String describe() {
            return "Adding " + this.getRecipeInfo() + " to LootBag types: " + this.getBags();
        }
        
        public String getBags() {
            final String[] arr = new String[this.bagTypes.length];
            for (int i = 0; i < this.bagTypes.length; ++i) {
                arr[i] = String.valueOf(this.bagTypes[i]);
            }
            return String.join(",", (CharSequence[])arr);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((Object)this.stack);
        }
    }
    
    private static class Remove extends BaseAction
    {
        private IItemStack stack;
        private int[] bagTypes;
        
        public Remove(final IItemStack stack, final int[] bagTypes) {
            super("LootBag");
            this.stack = stack;
            this.bagTypes = bagTypes;
        }
        
        public void apply() {
            for (final int i : this.bagTypes) {
                ArrayList<WeightedRandomLoot> list = new ArrayList<WeightedRandomLoot>();
                switch (i) {
                    case 0: {
                        list = WeightedRandomLoot.lootBagCommon;
                        break;
                    }
                    case 1: {
                        list = WeightedRandomLoot.lootBagUncommon;
                        break;
                    }
                    case 2: {
                        list = WeightedRandomLoot.lootBagRare;
                        break;
                    }
                    default: {
                        CraftTweakerAPI.logError("Invalid bag type! Type: " + i + " is out of bounds!");
                        break;
                    }
                }
                final List<WeightedRandomLoot> remove = new ArrayList<WeightedRandomLoot>();
                for (final WeightedRandomLoot loot : list) {
                    if (this.stack.matches(InputHelper.toIItemStack(loot.item))) {
                        remove.add(loot);
                    }
                }
                list.removeAll(remove);
            }
        }
        
        public String describe() {
            return "Removing " + this.getRecipeInfo() + " from LootBag types: " + this.getBags();
        }
        
        public String getBags() {
            final String[] arr = new String[this.bagTypes.length];
            for (int i = 0; i < this.bagTypes.length; ++i) {
                arr[i] = String.valueOf(this.bagTypes[i]);
            }
            return String.join(",", (CharSequence[])arr);
        }
        
        protected String getRecipeInfo() {
            return LogHelper.getStackDescription((IIngredient)this.stack);
        }
    }
}
