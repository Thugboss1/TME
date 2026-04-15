// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import java.util.Set;

public class ConfigOptionIntSet extends ConfigOption<Set<Integer>>
{
    protected Set<Integer> value;
    
    public ConfigOptionIntSet(final boolean enforceServer, final Set<Integer> defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeInt(this.value.size());
        for (final int i : this.value) {
            buf.writeInt(i);
        }
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        final int size = buf.readInt();
        final ImmutableSet.Builder<Integer> builder = (ImmutableSet.Builder<Integer>)ImmutableSet.builder();
        for (int i = 0; i < size; ++i) {
            builder.add((Object)buf.readInt());
        }
        this.value = (Set<Integer>)builder.build();
    }
    
    @Override
    public Set<Integer> getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final Set<Integer> value) {
        this.value = value;
    }
}
