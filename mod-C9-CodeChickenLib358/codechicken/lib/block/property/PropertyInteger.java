// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property;

import com.google.common.base.Optional;
import javax.annotation.Nonnull;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyInteger extends PropertyHelper<Integer>
{
    private final ImmutableSet<Integer> valueSet;
    
    public PropertyInteger(final String name, final Collection<Integer> values) {
        super(name, (Class)Integer.class);
        this.valueSet = (ImmutableSet<Integer>)ImmutableSet.copyOf((Collection)values);
    }
    
    public PropertyInteger(final String name, final int max) {
        super(name, (Class)Integer.class);
        final ImmutableSet.Builder<Integer> builder = (ImmutableSet.Builder<Integer>)ImmutableSet.builder();
        for (int i = 0; i < max; ++i) {
            builder.add((Object)i);
        }
        this.valueSet = (ImmutableSet<Integer>)builder.build();
    }
    
    @Nonnull
    public Collection<Integer> func_177700_c() {
        return (Collection<Integer>)this.valueSet;
    }
    
    @Nonnull
    public Optional<Integer> func_185929_b(@Nonnull final String value) {
        try {
            final Integer intValue = Integer.valueOf(value);
            if (this.valueSet.contains((Object)intValue)) {
                return (Optional<Integer>)Optional.of((Object)intValue);
            }
        }
        catch (final NumberFormatException ex) {}
        return (Optional<Integer>)Optional.absent();
    }
    
    @Nonnull
    public String getName(@Nonnull final Integer value) {
        return String.valueOf(value);
    }
}
