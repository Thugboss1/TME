// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.bloodmagic;

import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.item.ItemStack;
import com.blamejared.mtlib.utils.BaseAction;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import net.minecraft.util.ResourceLocation;
import com.blamejared.mtlib.helpers.InputHelper;
import com.blamejared.ModTweaker;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ModOnly;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.bloodmagic.AlchemyArray")
@ZenRegister
@ModOnly("bloodmagic")
public class AlchemyArray
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IItemStack input, final IItemStack catalyst, @Optional final String textureLocation) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new Add(InputHelper.toStack(input), InputHelper.toStack(catalyst), InputHelper.toStack(output), (textureLocation != null) ? new ResourceLocation(textureLocation) : null));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack input, final IItemStack catalyst) {
        ModTweaker.LATE_REMOVALS.add((IAction)new Remove(InputHelper.toStack(input), InputHelper.toStack(catalyst)));
    }
    
    private static class Add extends BaseAction
    {
        private ItemStack input;
        private ItemStack catalyst;
        private ItemStack output;
        private ResourceLocation location;
        
        public Add(final ItemStack input, final ItemStack catalyst, final ItemStack output, final ResourceLocation location) {
            super("AlchemyArray");
            this.input = input;
            this.catalyst = catalyst;
            this.output = output;
            this.location = location;
        }
        
        public void apply() {
            BloodMagicAPI.INSTANCE.getRecipeRegistrar().addAlchemyArray(this.input, this.catalyst, this.output, this.location);
        }
        
        public String describe() {
            return "Adding AlchemyArray Recipe input=" + this.input + ", catalyst=" + this.catalyst + ", output=" + this.output + ", location=" + this.location;
        }
    }
    
    private static class Remove extends BaseAction
    {
        private ItemStack input;
        private ItemStack catalyst;
        
        public Remove(final ItemStack input, final ItemStack catalyst) {
            super("AlchemyArray");
            this.input = input;
            this.catalyst = catalyst;
        }
        
        public void apply() {
            BloodMagicAPI.INSTANCE.getRecipeRegistrar().removeAlchemyArray(this.input, this.catalyst);
        }
        
        public String describe() {
            return "Removing AlchemyArray recipe for: " + this.input + " and " + this.catalyst;
        }
    }
}
