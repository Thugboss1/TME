// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.handlers;

import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.item.ItemStack;
import java.lang.reflect.Field;
import thaumcraft.common.lib.crafting.DustTriggerOre;
import thaumcraft.common.lib.crafting.DustTriggerSimple;
import crafttweaker.api.minecraft.CraftTweakerMC;
import thaumcraft.api.crafting.IDustTrigger;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.oredict.IOreDictEntry;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.block.IBlock;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.thaumcraft.SalisMundus")
@ZenRegister
@ModOnly("thaumcraft")
public class DustTrigger
{
    private DustTrigger() {
    }
    
    @ZenMethod
    public static void addSingleConversion(final IBlock in, final IItemStack out, @Optional final String research) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionAddTrigger(in, out, research));
    }
    
    @ZenMethod
    public static void addSingleConversion(final IOreDictEntry in, final IItemStack out, @Optional final String research) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new ActionAddTrigger(in, out, research));
    }
    
    @ZenMethod
    public static void removeSingleConversion(final IIngredient output) {
        ModTweaker.LATE_REMOVALS.add((IAction)new ActionRemoveTrigger(output));
    }
    
    static final class ActionAddTrigger implements IAction
    {
        private final IItemStack output;
        private final IDustTrigger trigger;
        
        ActionAddTrigger(final IBlock in, final IItemStack output, final String research) {
            this.output = output;
            this.trigger = (IDustTrigger)new DustTriggerSimple(research, CraftTweakerMC.getBlock(in), CraftTweakerMC.getItemStack(output));
        }
        
        ActionAddTrigger(final IOreDictEntry in, final IItemStack output, final String research) {
            this.output = output;
            this.trigger = (IDustTrigger)new DustTriggerOre(research, in.getName(), CraftTweakerMC.getItemStack(output));
        }
        
        public void apply() {
            IDustTrigger.registerDustTrigger(this.trigger);
        }
        
        public String describe() {
            return "Adding Salis mundus Conversion with output " + this.output.toCommandString();
        }
    }
    
    static final class ActionRemoveTrigger implements IAction
    {
        private static Field simpleTriggerResult;
        private static Field oredictTriggerResult;
        private static boolean didReflection;
        private final IIngredient output;
        
        ActionRemoveTrigger(final IIngredient output) {
            this.output = output;
        }
        
        private static void doDirtyReflection() {
            if (ActionRemoveTrigger.didReflection) {
                return;
            }
            try {
                (ActionRemoveTrigger.simpleTriggerResult = DustTriggerSimple.class.getDeclaredField("result")).setAccessible(true);
                (ActionRemoveTrigger.oredictTriggerResult = DustTriggerOre.class.getDeclaredField("result")).setAccessible(true);
                ActionRemoveTrigger.didReflection = true;
            }
            catch (final NoSuchFieldException e) {
                e.printStackTrace();
            }
        }
        
        public void apply() {
            doDirtyReflection();
            final Iterator<IDustTrigger> iterator = IDustTrigger.triggers.iterator();
            while (iterator.hasNext()) {
                final IDustTrigger trigger = iterator.next();
                try {
                    IItemStack item;
                    if (trigger instanceof DustTriggerSimple && ActionRemoveTrigger.simpleTriggerResult != null) {
                        item = CraftTweakerMC.getIItemStack((ItemStack)ActionRemoveTrigger.simpleTriggerResult.get(trigger));
                    }
                    else {
                        if (!(trigger instanceof DustTriggerOre) || ActionRemoveTrigger.oredictTriggerResult == null) {
                            continue;
                        }
                        item = CraftTweakerMC.getIItemStack((ItemStack)ActionRemoveTrigger.oredictTriggerResult.get(trigger));
                    }
                    if (!this.output.contains((IIngredient)item)) {
                        continue;
                    }
                    iterator.remove();
                }
                catch (final IllegalAccessException e) {
                    CraftTweakerAPI.logError("Error while applying remove Salis mundus action: ", (Throwable)e);
                }
            }
        }
        
        public String describe() {
            return "Removing all Single Salis mundus actions that return " + this.output.toCommandString();
        }
        
        static {
            ActionRemoveTrigger.didReflection = false;
        }
    }
}
