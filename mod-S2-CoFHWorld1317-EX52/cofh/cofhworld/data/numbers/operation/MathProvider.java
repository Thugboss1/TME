// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers.operation;

import java.util.Random;
import net.minecraft.world.World;
import java.util.Locale;
import cofh.cofhworld.data.numbers.INumberProvider;

public class MathProvider implements INumberProvider
{
    protected final INumberProvider valueA;
    protected final INumberProvider valueB;
    protected final Operation operation;
    
    public MathProvider(final INumberProvider valueA, final INumberProvider valueB, final String type) {
        this.valueA = valueA;
        this.valueB = valueB;
        this.operation = Operation.valueOf(type.toUpperCase(Locale.US));
    }
    
    @Override
    public long longValue(final World world, final Random rand, final DataHolder data) {
        return this.operation.perform(this.valueA.longValue(world, rand, data), this.valueB.longValue(world, rand, data));
    }
    
    @Override
    public double doubleValue(final World world, final Random rand, final DataHolder data) {
        return this.operation.perform(this.valueA.doubleValue(world, rand, data), this.valueB.doubleValue(world, rand, data));
    }
    
    private enum Operation
    {
        ADD {
            @Override
            public long perform(final long a, final long b) {
                return a + b;
            }
            
            @Override
            public double perform(final double a, final double b) {
                return a + b;
            }
        }, 
        SUBTRACT {
            @Override
            public long perform(final long a, final long b) {
                return a - b;
            }
            
            @Override
            public double perform(final double a, final double b) {
                return a - b;
            }
        }, 
        MULTIPLY {
            @Override
            public long perform(final long a, final long b) {
                return a * b;
            }
            
            @Override
            public double perform(final double a, final double b) {
                return a * b;
            }
        }, 
        DIVIDE {
            @Override
            public long perform(final long a, final long b) {
                return a / b;
            }
            
            @Override
            public double perform(final double a, final double b) {
                return a / b;
            }
        }, 
        MODULO {
            @Override
            public long perform(final long a, final long b) {
                return a % b;
            }
            
            @Override
            public double perform(final double a, final double b) {
                return a % b;
            }
        }, 
        MINIMUM {
            @Override
            public long perform(final long a, final long b) {
                return (a <= b) ? a : b;
            }
            
            @Override
            public double perform(final double a, final double b) {
                return (a <= b) ? a : b;
            }
        }, 
        MAXIMUM {
            @Override
            public long perform(final long a, final long b) {
                return (a >= b) ? a : b;
            }
            
            @Override
            public double perform(final double a, final double b) {
                return (a >= b) ? a : b;
            }
        };
        
        public abstract long perform(final long p0, final long p1);
        
        public abstract double perform(final double p0, final double p1);
    }
}
