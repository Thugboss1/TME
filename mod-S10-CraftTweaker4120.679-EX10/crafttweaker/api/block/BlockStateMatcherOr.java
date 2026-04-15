// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import java.util.StringJoiner;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import crafttweaker.CraftTweakerAPI;
import java.util.ArrayList;
import java.util.Collection;
import crafttweaker.util.ArrayUtil;

public class BlockStateMatcherOr implements IBlockStateMatcher
{
    private final IBlockStateMatcher[] elements;
    
    public BlockStateMatcherOr(final IBlockStateMatcher[] elements) {
        this.elements = elements;
    }
    
    public BlockStateMatcherOr(final IBlockStateMatcher a, final IBlockStateMatcher b) {
        this.elements = new IBlockStateMatcher[] { a, b };
    }
    
    @Override
    public boolean matches(final IBlockState blockState) {
        for (final IBlockStateMatcher matcher : this.elements) {
            if (matcher.matches(blockState)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public IBlockStateMatcher or(final IBlockStateMatcher matcher) {
        return new BlockStateMatcherOr(ArrayUtil.append(this.elements, matcher));
    }
    
    @Override
    public Collection<IBlockState> getMatchingBlockStates() {
        final Collection<IBlockState> matchingStates = new ArrayList<IBlockState>();
        for (final IBlockStateMatcher matcher : this.elements) {
            final Collection<IBlockState> states = matcher.getMatchingBlockStates();
            if (states != null) {
                matchingStates.addAll(states);
            }
        }
        return matchingStates;
    }
    
    @Override
    public IBlockStateMatcher allowValuesForProperty(final String name, final String... values) {
        CraftTweakerAPI.logWarning("IBlockStateMatcher#allowValuesForProperty is deprecated. Please use IBlockStateMatcher#withMatchedValuesForProperty instead.");
        return this.withMatchedValuesForProperty(name, values);
    }
    
    @Override
    public IBlockStateMatcher withMatchedValuesForProperty(final String name, final String... values) {
        CraftTweakerAPI.logWarning("Cannot change matched values for a compound blockstate matcher");
        return this;
    }
    
    @Override
    public List<String> getMatchedValuesForProperty(final String name) {
        CraftTweakerAPI.logWarning("Cannot retrieve matched values for a compound blockstate matcher");
        return new ArrayList<String>();
    }
    
    @Override
    public Map<String, List<String>> getMatchedProperties() {
        CraftTweakerAPI.logWarning("Cannot retrieve matched values for a compound blockstate matcher");
        return new HashMap<String, List<String>>();
    }
    
    @Override
    public String toString() {
        final StringJoiner joiner = new StringJoiner(" | ", "Matcher (", ")");
        for (final IBlockStateMatcher element : this.elements) {
            joiner.add(element.toString());
        }
        return joiner.toString();
    }
    
    @Override
    public boolean isCompound() {
        return true;
    }
    
    @Override
    public String toCommandString() {
        final StringJoiner joiner = new StringJoiner(" | ");
        for (final IBlockStateMatcher element : this.elements) {
            joiner.add(element.toCommandString());
        }
        return joiner.toString();
    }
}
