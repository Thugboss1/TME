// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.info;

import java.util.Arrays;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableBoolean;
import java.util.function.DoublePredicate;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import java.util.function.LongPredicate;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableLong;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.List;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;
import java.util.Collection;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;

public abstract class VariableInfo<N extends IVariableNode>
{
    public final N node;
    public CacheType cacheType;
    public boolean setIsComplete;
    
    public VariableInfo(final N node) {
        this.cacheType = CacheType.NEVER;
        this.setIsComplete = false;
        this.node = node;
    }
    
    @Override
    public String toString() {
        return this.node.toString();
    }
    
    public abstract Collection<?> getPossibleValues();
    
    public abstract boolean shouldCacheCurrentValue();
    
    public abstract int getCurrentOrdinal();
    
    public enum CacheType
    {
        NEVER, 
        MATCHES_EXP, 
        IN_SET, 
        ALWAYS;
    }
    
    public static class VariableInfoObject<T> extends VariableInfo<NodeVariableObject<T>>
    {
        public final List<T> possibleValues;
        public Predicate<T> shouldCacheFunc;
        
        public VariableInfoObject(final NodeVariableObject<T> node) {
            super(node);
            this.possibleValues = new ArrayList<T>();
            this.shouldCacheFunc = this.possibleValues::contains;
        }
        
        @Override
        public Collection<?> getPossibleValues() {
            return this.possibleValues;
        }
        
        @Override
        public boolean shouldCacheCurrentValue() {
            switch (this.cacheType) {
                case NEVER: {
                    return false;
                }
                case MATCHES_EXP: {
                    return this.shouldCacheFunc.test((T)((NodeVariableObject)this.node).value);
                }
                case IN_SET: {
                    return this.possibleValues.contains(((NodeVariableObject)this.node).value);
                }
                case ALWAYS: {
                    return true;
                }
                default: {
                    throw new IllegalStateException("Unknown CacheType " + this.cacheType);
                }
            }
        }
        
        @Override
        public int getCurrentOrdinal() {
            return this.possibleValues.indexOf(((NodeVariableObject)this.node).value);
        }
    }
    
    public static class VariableInfoLong extends VariableInfo<NodeVariableLong>
    {
        public final List<Long> possibleValues;
        public LongPredicate shouldCacheFunc;
        
        public VariableInfoLong(final NodeVariableLong node) {
            super(node);
            this.possibleValues = new ArrayList<Long>();
            this.shouldCacheFunc = this.possibleValues::contains;
        }
        
        @Override
        public Collection<Long> getPossibleValues() {
            return this.possibleValues;
        }
        
        @Override
        public boolean shouldCacheCurrentValue() {
            switch (this.cacheType) {
                case NEVER: {
                    return false;
                }
                case MATCHES_EXP: {
                    return this.shouldCacheFunc.test(((NodeVariableLong)this.node).value);
                }
                case IN_SET: {
                    return this.possibleValues.contains(((NodeVariableLong)this.node).value);
                }
                case ALWAYS: {
                    return true;
                }
                default: {
                    throw new IllegalStateException("Unknown CacheType " + this.cacheType);
                }
            }
        }
        
        @Override
        public int getCurrentOrdinal() {
            return this.possibleValues.indexOf(((NodeVariableLong)this.node).value);
        }
    }
    
    public static class VariableInfoDouble extends VariableInfo<NodeVariableDouble>
    {
        public final List<Double> possibleValues;
        public DoublePredicate shouldCacheFunc;
        
        public VariableInfoDouble(final NodeVariableDouble node) {
            super(node);
            this.possibleValues = new ArrayList<Double>();
            this.shouldCacheFunc = this.possibleValues::contains;
        }
        
        @Override
        public Collection<Double> getPossibleValues() {
            return this.possibleValues;
        }
        
        @Override
        public boolean shouldCacheCurrentValue() {
            switch (this.cacheType) {
                case NEVER: {
                    return false;
                }
                case MATCHES_EXP: {
                    return this.shouldCacheFunc.test(((NodeVariableDouble)this.node).value);
                }
                case IN_SET: {
                    return this.possibleValues.contains(((NodeVariableDouble)this.node).value);
                }
                case ALWAYS: {
                    return true;
                }
                default: {
                    throw new IllegalStateException("Unknown CacheType " + this.cacheType);
                }
            }
        }
        
        @Override
        public int getCurrentOrdinal() {
            return this.possibleValues.indexOf(((NodeVariableDouble)this.node).value);
        }
    }
    
    public static class VariableInfoBoolean extends VariableInfo<NodeVariableBoolean>
    {
        public BooleanPossibilities possibleValues;
        
        public VariableInfoBoolean(final NodeVariableBoolean node) {
            super(node);
            this.possibleValues = BooleanPossibilities.FALSE_TRUE;
            this.cacheType = CacheType.ALWAYS;
            this.setIsComplete = true;
        }
        
        @Override
        public Collection<Boolean> getPossibleValues() {
            return this.possibleValues.possible;
        }
        
        @Override
        public boolean shouldCacheCurrentValue() {
            switch (this.cacheType) {
                case NEVER: {
                    return false;
                }
                case MATCHES_EXP:
                case IN_SET: {
                    switch (this.possibleValues) {
                        case FALSE: {
                            return !((NodeVariableBoolean)this.node).value;
                        }
                        case TRUE: {
                            return ((NodeVariableBoolean)this.node).value;
                        }
                        default: {
                            return true;
                        }
                    }
                    break;
                }
                case ALWAYS: {
                    return true;
                }
                default: {
                    throw new IllegalStateException("Unknown CacheType " + this.cacheType);
                }
            }
        }
        
        @Override
        public int getCurrentOrdinal() {
            final boolean current = ((NodeVariableBoolean)this.node).value;
            switch (this.possibleValues) {
                case FALSE: {
                    return current ? -1 : 0;
                }
                case TRUE: {
                    return current ? 0 : -1;
                }
                default: {
                    return current ? 1 : 0;
                }
            }
        }
        
        public enum BooleanPossibilities
        {
            FALSE(new Boolean[] { Boolean.FALSE }), 
            TRUE(new Boolean[] { Boolean.TRUE }), 
            FALSE_TRUE(new Boolean[] { Boolean.FALSE, Boolean.TRUE });
            
            public final Collection<Boolean> possible;
            
            private BooleanPossibilities(final Boolean[] possible) {
                this.possible = Arrays.asList(possible);
            }
        }
    }
}
