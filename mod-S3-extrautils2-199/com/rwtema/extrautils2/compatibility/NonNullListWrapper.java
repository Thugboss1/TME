// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.util.NonNullList;

public class NonNullListWrapper<E> extends NonNullList<E>
{
    public NonNullListWrapper(final List<E> delegateIn, @Nullable final E listType) {
        super((List)delegateIn, (Object)listType);
    }
    
    public NonNullListWrapper(final List<E> list) {
        this((List<Object>)list, null);
    }
    
    public static <E> NonNullList<E> wrap(final List<E> subItems) {
        if (subItems instanceof NonNullList) {
            return (NonNullList<E>)subItems;
        }
        return new NonNullListWrapper<E>(subItems, null);
    }
}
