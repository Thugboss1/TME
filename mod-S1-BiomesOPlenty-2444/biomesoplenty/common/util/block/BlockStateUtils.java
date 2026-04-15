// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.block;

import com.google.common.collect.UnmodifiableIterator;
import biomesoplenty.common.block.IBOPBlock;
import net.minecraft.block.Block;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Stack;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import net.minecraft.block.state.IBlockState;

public class BlockStateUtils
{
    public static String getStateInfoAsString(final IBlockState state) {
        String desc = state.func_177230_c().getClass().getName() + "[";
        final Iterator it = (Iterator)state.func_177228_b().entrySet().iterator();
        boolean first = true;
        while (it.hasNext()) {
            if (!first) {
                desc += ",";
            }
            final Map.Entry entry = it.next();
            final IProperty iproperty = entry.getKey();
            final Comparable comparable = entry.getValue();
            desc = desc + iproperty.func_177701_a() + "=" + iproperty.func_177702_a(comparable);
            first = false;
        }
        desc += "]";
        return desc;
    }
    
    public static ImmutableSet<IBlockState> getStatesSet(final IBlockState baseState, final IProperty... properties) {
        final Stack<IProperty> propStack = new Stack<IProperty>();
        final List<IBlockState> states = new ArrayList<IBlockState>();
        for (final IProperty prop : properties) {
            propStack.push(prop);
        }
        if (!propStack.isEmpty()) {
            addStatesToList(baseState, states, propStack);
        }
        final ImmutableSet<IBlockState> ret = (ImmutableSet<IBlockState>)ImmutableSet.copyOf((Collection)states);
        return ret;
    }
    
    private static void addStatesToList(final IBlockState state, final List<IBlockState> list, final Stack<IProperty> stack) {
        if (stack.empty()) {
            list.add(state);
            return;
        }
        final IProperty prop = stack.pop();
        for (final Object value : prop.func_177700_c()) {
            addStatesToList(state.func_177226_a(prop, (Comparable)value), list, stack);
        }
        stack.push(prop);
    }
    
    public static ImmutableSet<IBlockState> getBlockPresets(final Block block) {
        if (!(block instanceof IBOPBlock)) {
            return (ImmutableSet<IBlockState>)ImmutableSet.of();
        }
        IBlockState defaultState = block.func_176223_P();
        if (defaultState == null) {
            defaultState = block.func_176194_O().func_177621_b();
        }
        return getStatesSet(defaultState, ((IBOPBlock)block).getPresetProperties());
    }
    
    public static IBlockState getPresetState(final IBlockState state) {
        IBlockState outState = state.func_177230_c().func_176223_P();
        if (state.func_177230_c() instanceof IBOPBlock) {
            final IBOPBlock bopBlock = (IBOPBlock)state.func_177230_c();
            for (final IProperty property : bopBlock.getPresetProperties()) {
                outState = outState.func_177226_a(property, state.func_177229_b(property));
            }
        }
        return outState;
    }
    
    public static IProperty getPropertyByName(final IBlockState blockState, final String propertyName) {
        for (final IProperty property : blockState.func_177228_b().keySet()) {
            if (property.func_177701_a().equals(propertyName)) {
                return property;
            }
        }
        return null;
    }
    
    public static boolean isValidPropertyName(final IBlockState blockState, final String propertyName) {
        return getPropertyByName(blockState, propertyName) != null;
    }
    
    public static Comparable getPropertyValueByName(final IBlockState blockState, final IProperty property, final String valueName) {
        for (final Comparable value : (ImmutableSet)property.func_177700_c()) {
            if (value.toString().equals(valueName)) {
                return value;
            }
        }
        return null;
    }
}
