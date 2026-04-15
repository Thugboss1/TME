// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items;

import scala.Some;
import scala.None$;
import net.minecraft.item.Item;
import scala.Option;
import net.minecraft.item.ItemStack;

public final class IStack$
{
    public static final IStack$ MODULE$;
    
    static {
        new IStack$();
    }
    
    public Option<Item> unapply(final ItemStack x) {
        return (Option<Item>)(x.func_190926_b() ? None$.MODULE$ : new Some((Object)x.func_77973_b()));
    }
    
    private IStack$() {
        MODULE$ = this;
    }
}
