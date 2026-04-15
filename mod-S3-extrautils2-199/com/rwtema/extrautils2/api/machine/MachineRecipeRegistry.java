// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import com.google.common.collect.Iterators;
import java.util.Iterator;
import net.minecraftforge.fml.common.Loader;
import java.util.LinkedList;
import net.minecraftforge.fml.common.ModContainer;
import java.util.IdentityHashMap;

public class MachineRecipeRegistry implements Iterable<IMachineRecipe>
{
    private final IdentityHashMap<IMachineRecipe, ModContainer> toBlameMap;
    private final LinkedList<IMachineRecipe> recipes;
    
    public MachineRecipeRegistry() {
        this.toBlameMap = new IdentityHashMap<IMachineRecipe, ModContainer>();
        this.recipes = new LinkedList<IMachineRecipe>();
    }
    
    public void addRecipe(final IMachineRecipe recipe) {
        this.addRecipe(recipe, Loader.instance().activeModContainer());
    }
    
    public void addRecipe(final IMachineRecipe recipe, final ModContainer value) {
        this.recipes.add(recipe);
        this.toBlameMap.put(recipe, value);
    }
    
    public void addPriorityRecipe(final IMachineRecipe recipe) {
        this.addPriorityRecipe(recipe, Loader.instance().activeModContainer());
    }
    
    public void addPriorityRecipe(final IMachineRecipe recipe, final ModContainer value) {
        this.recipes.addFirst(recipe);
        this.toBlameMap.put(recipe, value);
    }
    
    public boolean removeRecipe(final IMachineRecipe recipe) {
        if (this.recipes.remove(recipe)) {
            this.toBlameMap.remove(recipe);
            return true;
        }
        return false;
    }
    
    public ModContainer getOwner(final IMachineRecipe recipe) {
        return this.toBlameMap.get(recipe);
    }
    
    @Override
    public Iterator<IMachineRecipe> iterator() {
        return (Iterator<IMachineRecipe>)Iterators.unmodifiableIterator((Iterator)this.recipes.iterator());
    }
    
    public boolean contains(final IMachineRecipe recipe) {
        return this.toBlameMap.containsKey(recipe);
    }
}
