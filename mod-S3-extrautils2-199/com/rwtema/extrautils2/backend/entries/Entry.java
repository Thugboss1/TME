// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import java.util.Collection;
import com.rwtema.extrautils2.ExtraUtils2;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import net.minecraftforge.common.config.Configuration;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import com.google.common.cache.LoadingCache;

public abstract class Entry<T> implements IItemStackMaker
{
    public final String name;
    public final LoadingCache<Integer, IItemStackMaker> metaCache;
    public T value;
    public boolean enabled;
    public List<IRecipe> recipes;
    
    public Entry(final String name) {
        this.metaCache = (LoadingCache<Integer, IItemStackMaker>)CacheBuilder.newBuilder().initialCapacity(1).build((CacheLoader)new CacheLoader<Integer, IItemStackMaker>() {
            public IItemStackMaker load(@Nonnull final Integer key) throws Exception {
                if (key == 0) {
                    return Entry.this;
                }
                return new IItemStackMaker() {
                    @Override
                    public ItemStack newStack() {
                        return Entry.this.newStack(1, key);
                    }
                };
            }
        });
        this.recipes = new ArrayList<IRecipe>();
        this.name = name;
        EntryHandler.entries.add(this);
    }
    
    public String getDisplayName(final int meta) {
        final ItemStack itemStack = this.newStack(1, meta);
        String title;
        if (StackHelper.isNonNull(itemStack)) {
            title = itemStack.func_82833_r();
        }
        else {
            title = this.name;
        }
        return title;
    }
    
    public IItemStackMaker getMetaMaker(final int meta) {
        return (IItemStackMaker)this.metaCache.getUnchecked((Object)meta);
    }
    
    public IItemStackMaker getOreDicMaker() {
        return (IItemStackMaker)this.metaCache.getUnchecked((Object)32767);
    }
    
    protected abstract T initValue();
    
    public void loadAdditionalConfig(final Configuration config) {
    }
    
    public void preInitLoad() {
        this.value = this.initValue();
    }
    
    public void preInitRegister() {
    }
    
    public void addRecipes() {
    }
    
    public boolean isActive() {
        return this.enabled;
    }
    
    public void registerOres() {
    }
    
    public void addShapeless(final String location, final ItemStack stack, final Object... recipe) {
        CraftingHelper.addShapeless(location, stack, recipe);
    }
    
    public void addShaped(final String location, final ItemStack stack, final Object... recipe) {
        CraftingHelper.addShaped(location, stack, recipe);
    }
    
    public void addShapeless(final String location, final Item stack, final Object... recipe) {
        CraftingHelper.addShapeless(location, stack, recipe);
    }
    
    public void addShaped(final String location, final Item stack, final Object... recipe) {
        CraftingHelper.addShaped(location, stack, recipe);
    }
    
    public void addShapeless(final String location, final Block stack, final Object... recipe) {
        CraftingHelper.addShapeless(location, stack, recipe);
    }
    
    public void addShaped(final String location, final Block stack, final Object... recipe) {
        CraftingHelper.addShaped(location, stack, recipe);
    }
    
    public void postInit() {
    }
    
    @Override
    public final ItemStack newStack() {
        return this.newStack(1);
    }
    
    public final ItemStack newStackMeta(final int meta) {
        return this.newStack(1, meta);
    }
    
    @Override
    public final ItemStack newStack(final int amount) {
        return this.newStack(amount, 0);
    }
    
    public ItemStack newStack(final int amount, final int meta) {
        return StackHelper.empty();
    }
    
    public String getConfigLabel() {
        return this.name;
    }
    
    public void addAchievements() {
    }
    
    public Set<Entry<?>> getDependencies() {
        return (Set<Entry<?>>)ImmutableSet.of();
    }
    
    public void init() {
    }
    
    public boolean isEnabledByDefault() {
        return true;
    }
    
    public List<ItemStack> getCreativeStacks() {
        final ItemStack element = this.newStack();
        if (StackHelper.isNull(element)) {
            return (List<ItemStack>)ImmutableList.of();
        }
        return (List<ItemStack>)ImmutableList.copyOf((Collection)ExtraUtils2.proxy.getSubItems(element.func_77973_b()));
    }
}
