// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils.datastructures;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import com.google.common.base.Preconditions;
import java.util.HashMap;

public abstract class StackMap<P, T> extends HashMap<P, T>
{
    private static final long serialVersionUID = 5383477742290646466L;
    
    @Override
    public final T put(final P key, final T value) {
        Preconditions.checkArgument(this.isValidKey(key), (Object)"Key is invalid");
        Preconditions.checkNotNull((Object)value);
        return super.put(key, value);
    }
    
    @Override
    public final boolean containsKey(final Object key) {
        final P stack = this.getStack(key);
        if (stack == null) {
            return false;
        }
        for (final Map.Entry<P, T> entry : this.entrySet()) {
            if (this.areEqual(stack, entry.getKey())) {
                return true;
            }
        }
        return super.containsKey(key);
    }
    
    @Nullable
    @Override
    public final T get(final Object key) {
        final P stack = this.getStack(key);
        if (stack == null) {
            return null;
        }
        for (final Map.Entry<P, T> entry : this.entrySet()) {
            if (this.areEqual(stack, entry.getKey())) {
                return entry.getValue();
            }
        }
        return super.get(key);
    }
    
    protected abstract boolean areEqual(final P p0, final Object p1);
    
    protected abstract boolean isValidKey(final Object p0);
    
    @Nullable
    protected abstract P getStack(final Object p0);
}
