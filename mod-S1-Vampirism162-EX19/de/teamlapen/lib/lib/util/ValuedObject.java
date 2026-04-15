// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import java.lang.reflect.Array;
import java.util.Comparator;

public class ValuedObject<T>
{
    public final T object;
    public final int value;
    
    public static <Q> Comparator<ValuedObject<Q>> getComparator() {
        return (qValuedObject, t1) -> qValuedObject.value - t1.value;
    }
    
    public static <Q> Comparator<ValuedObject<Q>> getInvertedComparator() {
        return (qValuedObject, t1) -> t1.value - qValuedObject.value;
    }
    
    public static <Q> Q[] extract(final Class<Q> clz, final ValuedObject<Q>[] array) {
        final Q[] a = (Q[])Array.newInstance(clz, array.length);
        for (int i = 0; i < array.length; ++i) {
            a[i] = array[i].object;
        }
        return a;
    }
    
    public ValuedObject(final T object, final int value) {
        this.object = object;
        this.value = value;
    }
    
    @Override
    public String toString() {
        return "Obj " + this.object + " Value " + this.value;
    }
}
