// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.block.state;

import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.block.state.BlockStateContainer;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.HashMap;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import java.util.Map;

public class VirtualState
{
    private final Map<IProperty<?>, Comparable<?>> props;
    @Nullable
    private Integer hashCode;
    
    private VirtualState() {
        this.hashCode = null;
        this.props = new HashMap<IProperty<?>, Comparable<?>>();
    }
    
    public Map<String, String> getSerializedProperties() {
        final Map<String, String> result = new HashMap<String, String>();
        this.props.forEach((p, v) -> {
            final String s = result.put(p.func_177701_a(), p.func_177702_a(v));
            return;
        });
        return result;
    }
    
    public <T extends Comparable<T>> T get(final IProperty<T> prop) {
        return (T)this.props.get(prop);
    }
    
    public boolean matches(final IBlockState state) {
        for (final Map.Entry<IProperty<?>, Comparable<?>> prop : this.props.entrySet()) {
            if (!state.func_177229_b((IProperty)prop.getKey()).equals(prop.getValue())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        return (this.hashCode == null) ? (this.hashCode = this.props.hashCode()) : this.hashCode;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof VirtualState && this.props.equals(((VirtualState)obj).props);
    }
    
    public IBlockState synthesize(final BlockStateContainer container) {
        IBlockState state = container.func_177621_b();
        for (final Map.Entry<IProperty<?>, Comparable<?>> prop : this.props.entrySet()) {
            state = state.func_177226_a((IProperty)prop.getKey(), (Comparable)prop.getValue());
        }
        return state;
    }
    
    private Stream<VirtualState> cartesian(final IProperty<?> prop) {
        return prop.func_177700_c().stream().map(v -> this.compose((IProperty<?>)prop, v));
    }
    
    private VirtualState compose(final IProperty<?> prop, final Comparable value) {
        final VirtualState result = new VirtualState();
        result.props.putAll(this.props);
        result.props.put(prop, value);
        return result;
    }
    
    private VirtualState compose(final VirtualState other) {
        final VirtualState result = new VirtualState();
        result.props.putAll(this.props);
        result.props.putAll(other.props);
        return result;
    }
    
    public static List<VirtualState> cartesian(final List<IProperty<?>> props) {
        return props.stream().reduce((List<VirtualState>)Lists.newArrayList((Object[])new VirtualState[] { new VirtualState() }), (l, p) -> l.stream().flatMap(s -> s.cartesian((IProperty<?>)p)).collect(Collectors.toList()), (a, b) -> a.stream().flatMap(s -> b.stream().map(s::compose)).collect(Collectors.toList()));
    }
}
