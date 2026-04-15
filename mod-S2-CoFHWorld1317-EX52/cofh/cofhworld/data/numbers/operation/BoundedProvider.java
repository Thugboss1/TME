// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers.operation;

import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.INumberProvider;

public class BoundedProvider implements INumberProvider
{
    protected final INumberProvider value;
    protected final INumberProvider min;
    protected final INumberProvider max;
    
    public BoundedProvider(final INumberProvider value, final INumberProvider min, final INumberProvider max) {
        this.value = value;
        this.min = min;
        this.max = max;
    }
    
    @Override
    public long longValue(final World world, final Random rand, final DataHolder data) {
        return Math.min(Math.max(this.value.longValue(world, rand, data), this.min.longValue(world, rand, data)), this.max.longValue(world, rand, data));
    }
    
    @Override
    public double doubleValue(final World world, final Random rand, final DataHolder data) {
        return Math.min(Math.max(this.value.doubleValue(world, rand, data), this.min.doubleValue(world, rand, data)), this.max.doubleValue(world, rand, data));
    }
}
