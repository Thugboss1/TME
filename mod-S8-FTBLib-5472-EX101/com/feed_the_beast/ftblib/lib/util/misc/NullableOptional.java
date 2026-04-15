// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.feed_the_beast.ftblib.lib.util.CommonUtils;
import javax.annotation.Nullable;

public abstract class NullableOptional<T>
{
    private static final NullableOptional<?> EMPTY;
    private static final NullableOptional<?> NULL;
    
    public static NullableOptional empty() {
        return NullableOptional.EMPTY;
    }
    
    public static <E> NullableOptional<E> of(@Nullable final E object) {
        return (object == null) ? CommonUtils.cast(NullableOptional.NULL) : new Value<E>((Object)object);
    }
    
    private NullableOptional() {
    }
    
    public abstract boolean isPresent();
    
    public abstract boolean isNonNull();
    
    @Nullable
    public abstract T get();
    
    public abstract T getNonNull();
    
    static {
        EMPTY = new NullableOptional<Object>() {
            @Override
            public boolean isPresent() {
                return false;
            }
            
            @Override
            public boolean isNonNull() {
                return false;
            }
            
            @Nullable
            @Override
            public Object get() {
                throw new IllegalStateException();
            }
            
            @Override
            public Object getNonNull() {
                throw new NullPointerException();
            }
            
            @Override
            public int hashCode() {
                return 0;
            }
            
            @Override
            public String toString() {
                return "empty";
            }
        };
        NULL = new NullableOptional<Object>() {
            @Override
            public boolean isPresent() {
                return true;
            }
            
            @Override
            public boolean isNonNull() {
                return false;
            }
            
            @Nullable
            @Override
            public Object get() {
                return null;
            }
            
            @Override
            public Object getNonNull() {
                throw new NullPointerException();
            }
            
            @Override
            public int hashCode() {
                return 0;
            }
            
            @Override
            public String toString() {
                return "null";
            }
        };
    }
    
    private static class Value<E> extends NullableOptional<E>
    {
        private final E value;
        
        private Value(final E v) {
            super(null);
            this.value = v;
        }
        
        @Override
        public boolean isPresent() {
            return true;
        }
        
        @Override
        public boolean isNonNull() {
            return true;
        }
        
        @Override
        public E get() {
            return this.value;
        }
        
        @Override
        public E getNonNull() {
            return this.value;
        }
        
        @Override
        public int hashCode() {
            return this.value.hashCode();
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof Value && this.value.equals(((Value)obj).value);
        }
        
        @Override
        public String toString() {
            return this.value.toString();
        }
    }
}
