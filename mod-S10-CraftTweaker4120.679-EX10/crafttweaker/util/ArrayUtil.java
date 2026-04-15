// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.util;

import crafttweaker.api.block.IBlockStateMatcher;
import crafttweaker.api.block.IBlockPattern;
import crafttweaker.api.item.IIngredient;
import java.util.Arrays;
import crafttweaker.api.item.IItemTransformer;
import crafttweaker.api.item.IItemTransformerNew;
import crafttweaker.api.item.IItemCondition;

public class ArrayUtil
{
    public static final IItemCondition[] EMPTY_CONDITIONS;
    public static final IItemTransformerNew[] EMPTY_TRANSFORMERS;
    public static final IItemTransformer[] EMPTY_TRANSFORMERS_NEW;
    
    public static IItemCondition[] append(final IItemCondition[] values, final IItemCondition value) {
        final IItemCondition[] result = Arrays.copyOf(values, values.length + 1);
        result[values.length] = value;
        return result;
    }
    
    public static IItemTransformer[] append(final IItemTransformer[] values, final IItemTransformer value) {
        final IItemTransformer[] result = Arrays.copyOf(values, values.length + 1);
        result[values.length] = value;
        return result;
    }
    
    public static IItemTransformerNew[] append(final IItemTransformerNew[] values, final IItemTransformerNew value) {
        final IItemTransformerNew[] result = Arrays.copyOf(values, values.length + 1);
        result[values.length] = value;
        return result;
    }
    
    public static IIngredient[] append(final IIngredient[] values, final IIngredient value) {
        final IIngredient[] result = Arrays.copyOf(values, values.length + 1);
        result[values.length] = value;
        return result;
    }
    
    public static IBlockPattern[] append(final IBlockPattern[] values, final IBlockPattern value) {
        final IBlockPattern[] result = Arrays.copyOf(values, values.length + 1);
        result[values.length] = value;
        return result;
    }
    
    public static IBlockStateMatcher[] append(final IBlockStateMatcher[] values, final IBlockStateMatcher value) {
        final IBlockStateMatcher[] result = Arrays.copyOf(values, values.length + 1);
        result[values.length] = value;
        return result;
    }
    
    static {
        EMPTY_CONDITIONS = new IItemCondition[0];
        EMPTY_TRANSFORMERS = new IItemTransformerNew[0];
        EMPTY_TRANSFORMERS_NEW = new IItemTransformer[0];
    }
}
