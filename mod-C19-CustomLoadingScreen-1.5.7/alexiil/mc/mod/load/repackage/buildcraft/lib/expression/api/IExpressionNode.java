// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api;

import java.util.function.Supplier;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import java.util.function.DoubleSupplier;

public interface IExpressionNode
{
    default IExpressionNode inline() {
        return this;
    }
    
    String evaluateAsString();
    
    @FunctionalInterface
    public interface INodeDouble extends IExpressionNode, DoubleSupplier
    {
        double evaluate();
        
        default INodeDouble inline() {
            return this;
        }
        
        default String evaluateAsString() {
            return Double.toString(this.evaluate());
        }
        
        @Deprecated
        default double getAsDouble() {
            return this.evaluate();
        }
    }
    
    @FunctionalInterface
    public interface INodeLong extends IExpressionNode, LongSupplier, IntSupplier
    {
        long evaluate();
        
        default INodeLong inline() {
            return this;
        }
        
        default String evaluateAsString() {
            return Long.toString(this.evaluate());
        }
        
        @Deprecated
        default long getAsLong() {
            return this.evaluate();
        }
        
        @Deprecated
        default int getAsInt() {
            return (int)this.evaluate();
        }
    }
    
    @FunctionalInterface
    public interface INodeBoolean extends IExpressionNode, BooleanSupplier
    {
        boolean evaluate();
        
        default INodeBoolean inline() {
            return this;
        }
        
        default String evaluateAsString() {
            return Boolean.toString(this.evaluate());
        }
        
        @Deprecated
        default boolean getAsBoolean() {
            return this.evaluate();
        }
    }
    
    public interface INodeObject<T> extends IExpressionNode, Supplier<T>
    {
        T evaluate();
        
        Class<T> getType();
        
        default INodeObject<T> inline() {
            return this;
        }
        
        default String evaluateAsString() {
            return this.evaluate().toString();
        }
        
        @Deprecated
        default T get() {
            return this.evaluate();
        }
        
        default <T> INodeObject<T> create(final Class<T> clazz, final Supplier<T> supplier) {
            return new INodeObject<T>() {
                @Override
                public T evaluate() {
                    return supplier.get();
                }
                
                @Override
                public Class<T> getType() {
                    return clazz;
                }
            };
        }
    }
    
    @FunctionalInterface
    public interface INodeString extends INodeObject<String>
    {
        default Class<String> getType() {
            return String.class;
        }
    }
}
