// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.utils;

import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.NonNullList;

public final class ListUtil
{
    public static <E> NonNullList<E> getListFrom(final E... element) {
        final NonNullList<E> list = (NonNullList<E>)NonNullList.func_191196_a();
        list.addAll((Collection)Arrays.asList(element));
        return list;
    }
    
    private ListUtil() {
    }
}
