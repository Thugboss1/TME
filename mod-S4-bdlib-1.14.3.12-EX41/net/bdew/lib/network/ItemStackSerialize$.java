// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import net.minecraft.item.ItemStack;
import scala.Serializable;

public final class ItemStackSerialize$ implements Serializable
{
    public static final ItemStackSerialize$ MODULE$;
    
    static {
        new ItemStackSerialize$();
    }
    
    public ItemStack ser2content(final ItemStackSerialize v) {
        return v.stack();
    }
    
    public ItemStackSerialize content2ser(final ItemStack v) {
        return new ItemStackSerialize(v);
    }
    
    private Object readResolve() {
        return ItemStackSerialize$.MODULE$;
    }
    
    private ItemStackSerialize$() {
        MODULE$ = this;
    }
}
