// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.compat.jei;

import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public interface IJeiHelper
{
    default IJeiHelper instance() {
        return Instance.getJEIModifier();
    }
    
    void addJEI(final Object p0);
    
    void removeJEI(final Object p0);
    
     <T> void showRecipes(final T p0);
    
     <T> void showUses(final T p0);
    
    void showCategories(final String... p0);
    
    Object getKeybind_showRecipes();
    
    Object getKeybind_showUses();
    
    ItemStack getSlotUnderMouseInJEI();
    
    default void showFluidRecipes(final FluidStack fluid) {
        this.showRecipes(fluid);
    }
    
    default void showFluidUses(final FluidStack fluid) {
        this.showUses(fluid);
    }
    
    public static class Instance implements IJeiHelper
    {
        @Nonnull
        static IJeiHelper JEIModifier;
        
        public static IJeiHelper getJEIModifier() {
            return Instance.JEIModifier;
        }
        
        @Override
        public void addJEI(final Object recipe) {
        }
        
        @Override
        public void removeJEI(final Object recipe) {
        }
        
        @Override
        public <T> void showRecipes(final T ingredient) {
        }
        
        @Override
        public <T> void showUses(final T ingredient) {
        }
        
        @Override
        public void showCategories(final String... uid) {
        }
        
        @Override
        public Object getKeybind_showRecipes() {
            return null;
        }
        
        @Override
        public Object getKeybind_showUses() {
            return null;
        }
        
        @Override
        public ItemStack getSlotUnderMouseInJEI() {
            return ItemStack.field_190927_a;
        }
        
        static {
            Instance.JEIModifier = new Instance();
        }
    }
}
