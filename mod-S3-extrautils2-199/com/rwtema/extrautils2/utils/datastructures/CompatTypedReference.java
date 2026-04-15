// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import net.minecraft.item.Item;
import java.util.Optional;
import javax.annotation.Nonnull;
import org.apache.commons.lang3.Validate;
import javax.annotation.Nullable;

public class CompatTypedReference<T, V extends CompatTypedReference<T, V>>
{
    @Nullable
    T ref;
    
    public CompatTypedReference() {
        this(null);
    }
    
    public CompatTypedReference(@Nullable final T ref) {
        this.ref = ref;
    }
    
    public V set(final T value) {
        this.ref = value;
        return (V)this;
    }
    
    public T setAndReturnValue(final T value) {
        return this.ref = value;
    }
    
    @Nullable
    public T get() {
        return this.ref;
    }
    
    @Nonnull
    public T getNonnull() {
        return (T)Validate.notNull((Object)this.ref);
    }
    
    public Optional<T> getOptional() {
        return Optional.ofNullable(this.ref);
    }
    
    public static class Test extends CompatTypedReference<Item, Test>
    {
    }
}
