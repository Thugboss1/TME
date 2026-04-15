// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers.random;

import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.ConstantProvider;
import cofh.cofhworld.data.numbers.INumberProvider;

public class SkellamRandomProvider implements INumberProvider
{
    protected INumberProvider min;
    
    public SkellamRandomProvider(final Number value) {
        this.min = new ConstantProvider(value);
    }
    
    public SkellamRandomProvider(final INumberProvider value) {
        this.min = value;
    }
    
    @Override
    public long longValue(final World world, final Random rand, final DataHolder data) {
        final long val = this.min.longValue(world, rand, data);
        return getRandomLong(val, rand) - getRandomLong(val, rand);
    }
    
    @Override
    public double doubleValue(final World world, final Random rand, final DataHolder data) {
        final double val = this.min.doubleValue(world, rand, data);
        return getRandomDouble(val, rand) - getRandomDouble(val, rand);
    }
    
    public static long getRandomLong(final long val, final Random rand) {
        if (val == 0L) {
            return 0L;
        }
        final int low = (int)(val & 0x7FFFFFFFL);
        final int mid = (int)(val >>> 31 & 0x7FFFFFFFL);
        final int high = (int)(val >>> 62 & 0x7FFFFFFFL);
        final boolean mh = (mid | high) > 0;
        long r = mh ? (rand.nextInt() & Integer.MAX_VALUE) : ((long)rand.nextInt(low));
        if (mh) {
            r |= (long)((high > 0) ? (rand.nextInt() & Integer.MAX_VALUE) : rand.nextInt(mid)) << 31;
        }
        if (high > 0) {
            r |= (long)rand.nextInt(high) << 62;
        }
        return r;
    }
    
    public static double getRandomDouble(final double val, final Random rand) {
        return rand.nextDouble() * val;
    }
}
