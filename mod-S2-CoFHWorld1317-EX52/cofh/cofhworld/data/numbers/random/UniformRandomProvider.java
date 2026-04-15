// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers.random;

import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.ConstantProvider;
import cofh.cofhworld.data.numbers.INumberProvider;

public class UniformRandomProvider extends SkellamRandomProvider
{
    protected INumberProvider max;
    
    public UniformRandomProvider(final Number min, final Number max) {
        super(min);
        this.max = new ConstantProvider(max);
    }
    
    public UniformRandomProvider(final INumberProvider min, final INumberProvider max) {
        super(min);
        this.max = max;
    }
    
    @Override
    public long longValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
        final long min = this.min.longValue(world, rand, data);
        return SkellamRandomProvider.getRandomLong(this.max.longValue(world, rand, data) - min, rand) + min;
    }
    
    @Override
    public double doubleValue(final World world, final Random rand, final INumberProvider.DataHolder data) {
        final double min = this.min.doubleValue(world, rand, data);
        return SkellamRandomProvider.getRandomDouble(this.max.doubleValue(world, rand, data) - min, rand) + min;
    }
}
