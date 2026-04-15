// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property;

import com.google.common.base.Joiner;
import codechicken.lib.math.MathHelper;
import codechicken.lib.util.ArrayUtils;
import com.google.common.base.Optional;
import javax.annotation.Nonnull;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.function.Function;
import java.util.Collection;
import java.util.Set;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyString extends PropertyHelper<String>
{
    private final Set<String> valuesSet;
    private final String[] metaLookup;
    
    public PropertyString(final String name, final Collection<String> values) {
        super(name, (Class)String.class);
        this.metaLookup = values.stream().map((Function<? super String, ?>)String::intern).toArray(String[]::new);
        Collections.addAll(this.valuesSet = new HashSet<String>(), this.metaLookup);
    }
    
    public PropertyString(final String name, final String... values) {
        super(name, (Class)String.class);
        this.metaLookup = Arrays.stream(values).map((Function<? super String, ?>)String::intern).toArray(String[]::new);
        Collections.addAll(this.valuesSet = new HashSet<String>(), this.metaLookup);
    }
    
    public List<String> values() {
        return Lists.newArrayList((Object[])this.metaLookup);
    }
    
    @Nonnull
    public Collection<String> func_177700_c() {
        return (Collection<String>)Collections.unmodifiableSet((Set<?>)this.valuesSet);
    }
    
    @Nonnull
    public Optional<String> func_185929_b(@Nonnull final String value) {
        if (this.valuesSet.contains(value.intern())) {
            return (Optional<String>)Optional.of((Object)value.intern());
        }
        return (Optional<String>)Optional.absent();
    }
    
    @Nonnull
    public String getName(@Nonnull final String value) {
        return value.intern();
    }
    
    public int toMeta(final String value) {
        return ArrayUtils.indexOf(this.metaLookup, value.intern());
    }
    
    public String fromMeta(final int meta) {
        if (!MathHelper.between(0.0, meta, this.metaLookup.length)) {
            throw new IllegalArgumentException(String.format("Meta data out of bounds. Meta: %s, Lookup: %s.", meta, Joiner.on(",").join((Object[])this.metaLookup)));
        }
        return this.metaLookup[meta];
    }
}
