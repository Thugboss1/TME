// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block;

import java.util.StringJoiner;
import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import crafttweaker.CraftTweakerAPI;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.Collection;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.properties.IProperty;
import crafttweaker.api.block.BlockStateMatcherOr;
import java.util.Arrays;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlockStateMatcher;

public class BlockStateMatcher implements IBlockStateMatcher
{
    private final IBlockState blockState;
    private final Map<String, List<String>> allowedProperties;
    
    public BlockStateMatcher(final IBlockState blockState, final Map<String, List<String>> allowedProperties) {
        this.blockState = blockState;
        this.allowedProperties = (Map<String, List<String>>)ImmutableMap.copyOf((Map)allowedProperties);
    }
    
    public BlockStateMatcher(final IBlockState blockState) {
        this(blockState, (Map<String, List<String>>)ImmutableMap.of());
    }
    
    public static IBlockStateMatcher create(final IBlockState... blockStates) {
        if (blockStates == null) {
            throw new IllegalArgumentException("Cannot create matcher for null blockstate");
        }
        for (final Object o : blockStates) {
            if (o == null) {
                throw new IllegalArgumentException("Cannot create matcher for null blockstate");
            }
        }
        if (blockStates.length == 1) {
            return new BlockStateMatcher(blockStates[0]);
        }
        return new BlockStateMatcherOr(Arrays.copyOf(blockStates, blockStates.length));
    }
    
    @Override
    public boolean matches(final IBlockState stateToMatch) {
        if (stateToMatch == null) {
            return false;
        }
        if (((net.minecraft.block.state.IBlockState)this.blockState.getInternal()).func_177230_c().equals(((net.minecraft.block.state.IBlockState)stateToMatch.getInternal()).func_177230_c())) {
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : ((net.minecraft.block.state.IBlockState)stateToMatch.getInternal()).func_177228_b().entrySet()) {
                final List<String> allowed = this.allowedProperties.get(entry.getKey().func_177701_a());
                if (allowed != null && !allowed.contains(entry.getValue().toString()) && !allowed.contains("*")) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    @Override
    public IBlockStateMatcher or(final IBlockStateMatcher matcher) {
        return new BlockStateMatcherOr(this, matcher);
    }
    
    @Override
    public Collection<IBlockState> getMatchingBlockStates() {
        final net.minecraft.block.state.IBlockState state = (net.minecraft.block.state.IBlockState)this.blockState.getInternal();
        return state.func_177230_c().func_176194_O().func_177619_a().stream().map(MCBlockState::new).filter((Predicate<? super Object>)this::matches).collect((Collector<? super Object, ?, Collection<IBlockState>>)Collectors.toList());
    }
    
    @Override
    public IBlockStateMatcher allowValuesForProperty(final String name, final String... values) {
        CraftTweakerAPI.logWarning("IBlockStateMatcher#allowValuesForProperty is deprecated. Please use IBlockStateMatcher#withMatchedValuesForProperty instead.");
        return this.withMatchedValuesForProperty(name, values);
    }
    
    @Override
    public IBlockStateMatcher withMatchedValuesForProperty(final String name, final String... values) {
        final Map<String, List<String>> newProps = new HashMap<String, List<String>>();
        for (final Map.Entry<String, List<String>> entry : this.allowedProperties.entrySet()) {
            newProps.put(entry.getKey(), (List<String>)ImmutableList.copyOf((Collection)entry.getValue()));
        }
        final List<String> newValues = (List<String>)ImmutableList.copyOf((Object[])values);
        if (newValues.contains("*") && newValues.size() > 1) {
            newProps.put(name, (List<String>)ImmutableList.of((Object)"*"));
        }
        else {
            newProps.put(name, newValues);
        }
        return new BlockStateMatcher(this.blockState, newProps);
    }
    
    @Override
    public List<String> getMatchedValuesForProperty(final String name) {
        if (this.allowedProperties.containsKey(name)) {
            return (List<String>)ImmutableList.copyOf((Collection)this.allowedProperties.get(name));
        }
        return (List<String>)ImmutableList.of((Object)"*");
    }
    
    @Override
    public Map<String, List<String>> getMatchedProperties() {
        final Map<String, List<String>> props = new HashMap<String, List<String>>();
        for (final Map.Entry<String, List<String>> entry : this.allowedProperties.entrySet()) {
            props.put(entry.getKey(), (List<String>)ImmutableList.copyOf((Collection)entry.getValue()));
        }
        return (Map<String, List<String>>)ImmutableMap.copyOf((Map)props);
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder("Matcher (");
        final net.minecraft.block.state.IBlockState state = (net.minecraft.block.state.IBlockState)this.blockState.getInternal();
        builder.append(state.func_177230_c().getRegistryName());
        if (!this.allowedProperties.isEmpty()) {
            builder.append(":");
            final StringJoiner joiner = new StringJoiner(",");
            for (final Map.Entry<String, List<String>> entry : this.allowedProperties.entrySet()) {
                joiner.add(entry.getKey() + "=" + entry.getValue());
            }
            builder.append(joiner);
        }
        return builder.append(")").toString();
    }
    
    @Override
    public boolean isCompound() {
        return false;
    }
    
    @Override
    public String toCommandString() {
        final StringBuilder builder = new StringBuilder();
        builder.append(this.blockState.toCommandString());
        if (!this.allowedProperties.isEmpty()) {
            for (final Map.Entry<String, List<String>> allowedProperty : this.allowedProperties.entrySet()) {
                builder.append(".withMatchedValuesForProperty(");
                builder.append(allowedProperty.getKey()).append(", ");
                builder.append(allowedProperty.getValue().toString());
                builder.append(")");
            }
        }
        return builder.toString();
    }
}
