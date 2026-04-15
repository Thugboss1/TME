// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.helpers;

import scala.Function1;
import net.minecraft.util.NonNullList;
import scala.collection.TraversableOnce;

public final class NonNullHelper$
{
    public static final NonNullHelper$ MODULE$;
    
    static {
        new NonNullHelper$();
    }
    
    public <T> NonNullList<T> toNonNullList(final TraversableOnce<T> input) {
        final NonNullList list = NonNullList.func_191196_a();
        input.foreach((Function1)new NonNullHelper$$anonfun$toNonNullList.NonNullHelper$$anonfun$toNonNullList$1(list));
        return (NonNullList<T>)list;
    }
    
    private NonNullHelper$() {
        MODULE$ = this;
    }
}
