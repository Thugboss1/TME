// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.ArrayIteratorKt;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;
import java.util.Collection;
import kotlin.jvm.JvmStatic;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.TypeCastException;
import java.util.Collections;
import java.util.Iterator;
import java.util.AbstractSet;

public final class SmartSet<T> extends AbstractSet<T>
{
    private Object data;
    private int size;
    public static final Companion Companion;
    
    public int getSize() {
        return this.size;
    }
    
    @Override
    public final /* bridge */ int size() {
        return this.getSize();
    }
    
    public void setSize(final int <set-?>) {
        this.size = <set-?>;
    }
    
    @NotNull
    @Override
    public Iterator<T> iterator() {
        Iterator<T> iterator;
        if (this.size() == 0) {
            iterator = Collections.emptySet().iterator();
        }
        else if (this.size() == 1) {
            iterator = new SingletonIterator<T>((T)this.data);
        }
        else if (this.size() < 5) {
            final Object data = this.data;
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            iterator = new ArrayIterator<T>((Object[])data);
        }
        else {
            final Object data2 = this.data;
            if (data2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableSet<T>");
            }
            iterator = TypeIntrinsics.asMutableSet(data2).iterator();
        }
        return iterator;
    }
    
    @Override
    public boolean add(final T element) {
        if (this.size() == 0) {
            this.data = element;
        }
        else if (this.size() == 1) {
            if (Intrinsics.areEqual(this.data, element)) {
                return false;
            }
            this.data = new Object[] { this.data, element };
        }
        else if (this.size() < 5) {
            final Object data = this.data;
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            final Object[] arr = (Object[])data;
            if (ArraysKt___ArraysKt.contains(arr, element)) {
                return false;
            }
            SmartSet set4;
            Object data2;
            if (this.size() == 4) {
                final Object[] array = arr;
                final LinkedHashSet $this$apply;
                final LinkedHashSet<Object> set2 = $this$apply = SetsKt__SetsKt.linkedSetOf((Object[])Arrays.copyOf(array, array.length));
                final int n = 0;
                $this$apply.add(element);
                final LinkedHashSet<Object> set3 = set2;
                set4 = this;
                data2 = set3;
            }
            else {
                final Object[] copy = Arrays.copyOf(arr, this.size() + 1);
                Intrinsics.checkExpressionValueIsNotNull(copy, "java.util.Arrays.copyOf(this, newSize)");
                final Object[] $this$apply2;
                final Object[] array2 = $this$apply2 = copy;
                final int n2 = 0;
                $this$apply2[$this$apply2.length - 1] = element;
                final Object[] array3 = array2;
                set4 = this;
                data2 = array3;
            }
            set4.data = data2;
        }
        else {
            final Object data3 = this.data;
            if (data3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableSet<T>");
            }
            final Set set = TypeIntrinsics.asMutableSet(data3);
            if (!set.add(element)) {
                return false;
            }
        }
        this.setSize(this.size() + 1);
        return true;
    }
    
    @Override
    public void clear() {
        this.data = null;
        this.setSize(0);
    }
    
    @Override
    public boolean contains(final Object element) {
        boolean b;
        if (this.size() == 0) {
            b = false;
        }
        else if (this.size() == 1) {
            b = Intrinsics.areEqual(this.data, element);
        }
        else if (this.size() < 5) {
            final Object data = this.data;
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            b = ArraysKt___ArraysKt.contains((Object[])data, element);
        }
        else {
            final Object data2 = this.data;
            if (data2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Set<T>");
            }
            b = ((Set)data2).contains(element);
        }
        return b;
    }
    
    private SmartSet() {
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @JvmStatic
    @NotNull
    public static final <T> SmartSet<T> create() {
        return SmartSet.Companion.create();
    }
    
    public static final class Companion
    {
        @JvmStatic
        @NotNull
        public final <T> SmartSet<T> create() {
            return new SmartSet<T>(null);
        }
        
        @JvmStatic
        @NotNull
        public final <T> SmartSet<T> create(@NotNull final Collection<? extends T> set) {
            Intrinsics.checkParameterIsNotNull(set, "set");
            final SmartSet $this$apply = new SmartSet(null);
            final int n = 0;
            $this$apply.addAll(set);
            return $this$apply;
        }
        
        private Companion() {
        }
    }
    
    private static final class SingletonIterator<T> implements Iterator<T>, KMutableIterator
    {
        private boolean hasNext;
        private final T element;
        
        @Override
        public T next() {
            if (this.hasNext) {
                this.hasNext = false;
                return this.element;
            }
            throw new NoSuchElementException();
        }
        
        @Override
        public boolean hasNext() {
            return this.hasNext;
        }
        
        @NotNull
        public Void remove() {
            throw new UnsupportedOperationException();
        }
        
        public SingletonIterator(final T element) {
            this.element = element;
            this.hasNext = true;
        }
    }
    
    private static final class ArrayIterator<T> implements Iterator<T>, KMutableIterator
    {
        private final Iterator<T> arrayIterator;
        
        @Override
        public boolean hasNext() {
            return this.arrayIterator.hasNext();
        }
        
        @Override
        public T next() {
            return this.arrayIterator.next();
        }
        
        @NotNull
        public Void remove() {
            throw new UnsupportedOperationException();
        }
        
        public ArrayIterator(@NotNull final T[] array) {
            Intrinsics.checkParameterIsNotNull(array, "array");
            this.arrayIterator = ArrayIteratorKt.iterator(array);
        }
    }
}
