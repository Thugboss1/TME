// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.network.datasync.DataParameter;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.EntityDataManager;

public class DataWatcherItemStack
{
    public static ItemStack getStack(final EntityDataManager dataManager, final Wrapper key) {
        return (ItemStack)dataManager.func_187225_a((DataParameter)key.wrapper);
    }
    
    public static void setStack(final EntityDataManager dataManager, final ItemStack stack, final Wrapper key) {
        dataManager.func_187227_b((DataParameter)key.wrapper, (Object)stack);
    }
    
    public static void register(final EntityDataManager dataManager, final Wrapper key) {
        dataManager.func_187214_a((DataParameter)key.wrapper, (Object)ItemStack.field_190927_a);
    }
    
    public static class Wrapper
    {
        public final DataParameter<ItemStack> wrapper;
        
        public Wrapper(final DataParameter<ItemStack> wrapper) {
            this.wrapper = wrapper;
        }
    }
}
