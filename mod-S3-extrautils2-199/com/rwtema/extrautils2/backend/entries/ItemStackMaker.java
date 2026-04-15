// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import com.google.common.cache.LoadingCache;

public class ItemStackMaker
{
    private final LoadingCache<ItemRef, IItemStackMaker> cache;
    
    public ItemStackMaker() {
        this.cache = (LoadingCache<ItemRef, IItemStackMaker>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<ItemRef, IItemStackMaker>() {
            public IItemStackMaker load(@Nonnull final ItemRef key) throws Exception {
                return new IItemStackMaker() {
                    @Override
                    public ItemStack newStack() {
                        return key.createItemStack(1);
                    }
                };
            }
        });
    }
    
    public IItemStackMaker of(final ItemStack stack) {
        return (IItemStackMaker)this.cache.getUnchecked((Object)ItemRef.wrap(stack));
    }
}
