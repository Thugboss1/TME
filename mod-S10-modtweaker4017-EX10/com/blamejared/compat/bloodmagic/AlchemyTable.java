// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.bloodmagic;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import WayofTime.bloodmagic.potion.BMPotionUtils;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import java.util.Collection;
import WayofTime.bloodmagic.recipe.alchemyTable.AlchemyTableRecipe;
import WayofTime.bloodmagic.core.registry.AlchemyTableRecipeRegistry;
import WayofTime.bloodmagic.recipe.alchemyTable.AlchemyTablePotionRecipe;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import com.blamejared.mtlib.utils.BaseAction;
import java.util.Iterator;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.util.Arrays;
import crafttweaker.api.potions.IPotionEffect;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.bloodmagic.AlchemyTable")
@ZenRegister
@ModOnly("bloodmagic")
public class AlchemyTable
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient[] inputs, final int syphon, final int ticks, final int minTier) {
        if (inputs.length == 0 || inputs.length > 6) {
            CraftTweakerAPI.logError("Invalid Input Array! Maximum size is 6!");
            return;
        }
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(output), syphon, ticks, minTier, InputHelper.toObjects(inputs)));
    }
    
    @ZenMethod
    public static void addPotionRecipe(final IItemStack[] inputs, final IPotionEffect effects, final int syphon, final int ticks, final int minTier) {
        if (inputs.length == 0 || inputs.length > 5) {
            CraftTweakerAPI.logError("Invalid Input Array! Maximum size is 5 (to account for catalysts)!");
            return;
        }
        final List<ItemStack> inputsNew = withoutFlask(Arrays.asList(InputHelper.toStacks(inputs)));
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddPotion(inputsNew, CraftTweakerMC.getPotionEffect(effects), syphon, ticks, minTier));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack[] inputs) {
        if (inputs.length == 0 || inputs.length > 6) {
            CraftTweakerAPI.logError("Invalid Input Array! Maximum size is 6!");
            return;
        }
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStacks(inputs)));
    }
    
    public static List<ItemStack> withoutFlask(final List<ItemStack> inputs) {
        final List<ItemStack> inputsNew = new ArrayList<ItemStack>();
        for (final ItemStack item : inputs) {
            if (item.func_77973_b() == RegistrarBloodMagicItems.POTION_FLASK) {
                continue;
            }
            inputsNew.add(item);
        }
        return inputsNew;
    }
    
    public static String[] getStringFromStacks(final Object[] arr) {
        final String[] retArr = new String[arr.length];
        for (int i = 0; i < arr.length; ++i) {
            retArr[i] = arr[i].toString();
        }
        return retArr;
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack output;
        private int syphon;
        private int ticks;
        private int minTier;
        private Object[] inputs;
        
        public Add(final ItemStack output, final int syphon, final int ticks, final int minTier, final Object[] inputs) {
            super("AlchemyTable");
            this.output = output;
            this.syphon = syphon;
            this.ticks = ticks;
            this.minTier = minTier;
            this.inputs = inputs;
        }
        
        public void apply() {
            BloodMagicAPI.INSTANCE.getRecipeRegistrar().addAlchemyTable(this.output, this.syphon, this.ticks, this.minTier, this.inputs);
        }
        
        public String describe() {
            return "Adding AlchemyTable recipe for: " + this.output + " from: [" + String.join(",", (CharSequence[])AlchemyTable.getStringFromStacks(this.inputs)) + "] syphon: " + this.syphon + ", ticks: " + this.ticks + ", minTier: " + this.minTier;
        }
    }
    
    private static class AddPotion extends BaseAction
    {
        private int syphon;
        private int ticks;
        private int minTier;
        private List<ItemStack> inputs;
        private PotionEffect effect;
        
        public AddPotion(final List<ItemStack> inputs, final PotionEffect effect, final int syphon, final int ticks, final int minTier) {
            super("AlchemyTable");
            this.inputs = inputs;
            this.effect = effect;
            this.syphon = syphon;
            this.ticks = ticks;
            this.minTier = minTier;
        }
        
        public void apply() {
            AlchemyTableRecipeRegistry.registerRecipe((AlchemyTableRecipe)new AlchemyTablePotionRecipe(this.syphon, this.ticks, this.minTier, (List)this.inputs, this.effect));
            final List<ItemStack> lengtheningList = new ArrayList<ItemStack>();
            lengtheningList.addAll(this.inputs);
            lengtheningList.add(ComponentTypes.CATALYST_LENGTH_1.getStack());
            AlchemyTableRecipeRegistry.registerRecipe((AlchemyTableRecipe)BMPotionUtils.getLengthAugmentRecipe(this.syphon, this.ticks, this.minTier, (List)lengtheningList, this.effect, 1.0));
            final List<ItemStack> powerList = new ArrayList<ItemStack>();
            powerList.addAll(this.inputs);
            powerList.add(ComponentTypes.CATALYST_POWER_1.getStack());
            AlchemyTableRecipeRegistry.registerRecipe((AlchemyTableRecipe)BMPotionUtils.getPowerAugmentRecipe(this.syphon, this.ticks, this.minTier, (List)powerList, this.effect, 1));
        }
        
        public String describe() {
            return "Adding AlchemyTable potion recipe for: [" + this.effect.func_76453_d() + "] with input: [" + String.join(",", (CharSequence[])AlchemyTable.getStringFromStacks(this.inputs.toArray())) + "] syphon: " + this.syphon + ", ticks: " + this.ticks + ", minTier: " + this.minTier;
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack[] inputs;
        
        public Remove(final ItemStack[] inputs) {
            super("AlchemyTable");
            this.inputs = inputs;
        }
        
        public void apply() {
            if (!BloodMagicAPI.INSTANCE.getRecipeRegistrar().removeAlchemyTable(this.inputs)) {
                final List<ItemStack> inputsList = new ArrayList<ItemStack>(Arrays.asList(this.inputs));
                AlchemyTableRecipe recipe = AlchemyTableRecipeRegistry.getMatchingRecipe((List)inputsList, (World)null, (BlockPos)null);
                if (recipe == null) {
                    return;
                }
                AlchemyTableRecipeRegistry.removeRecipe(recipe);
                final List<ItemStack> newInputsList = AlchemyTable.withoutFlask(inputsList);
                newInputsList.add(recipe.getRecipeOutput((List)inputsList));
                newInputsList.add(ComponentTypes.CATALYST_POWER_1.getStack());
                recipe = AlchemyTableRecipeRegistry.getMatchingRecipe((List)newInputsList, (World)null, (BlockPos)null);
                if (recipe != null) {
                    AlchemyTableRecipeRegistry.removeRecipe(recipe);
                }
                newInputsList.remove(ComponentTypes.CATALYST_POWER_1.getStack());
                newInputsList.add(ComponentTypes.CATALYST_LENGTH_1.getStack());
                recipe = AlchemyTableRecipeRegistry.getMatchingRecipe((List)newInputsList, (World)null, (BlockPos)null);
                if (recipe != null) {
                    AlchemyTableRecipeRegistry.removeRecipe(recipe);
                }
            }
        }
        
        public String describe() {
            return "Removing AlchemyTable recipe for: [" + String.join(",", (CharSequence[])AlchemyTable.getStringFromStacks(this.inputs)) + "]";
        }
    }
}
