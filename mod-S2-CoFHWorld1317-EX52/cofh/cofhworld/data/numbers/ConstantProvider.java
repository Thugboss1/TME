// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers;

import java.util.Random;
import net.minecraft.world.World;

public class ConstantProvider implements INumberProvider
{
    protected Number min;
    
    public ConstantProvider(final Number value) {
        if (value == null) {
            throw new IllegalArgumentException("Null value not allowed");
        }
        this.min = value;
    }
    
    @Override
    public long longValue(final World world, final Random rand, final DataHolder data) {
        return this.min.longValue();
    }
    
    @Override
    public double doubleValue(final World world, final Random rand, final DataHolder data) {
        return this.min.doubleValue();
    }
}
