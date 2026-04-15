// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.util;

import net.minecraft.util.math.MathHelper;
import java.util.Random;
import crafttweaker.api.util.IRandom;

public class MCRandom implements IRandom
{
    private final Random random;
    
    public MCRandom(final Random random) {
        this.random = random;
    }
    
    @Override
    public int nextInt() {
        return this.random.nextInt();
    }
    
    @Override
    public int nextInt(final int bound) {
        return this.random.nextInt(bound);
    }
    
    @Override
    public double nextDouble() {
        return this.random.nextDouble();
    }
    
    @Override
    public float nextFloat() {
        return this.random.nextFloat();
    }
    
    @Override
    public boolean nextBoolean() {
        return this.random.nextBoolean();
    }
    
    @Override
    public int nextInt(final int minimum, final int maximum) {
        return MathHelper.func_76136_a(this.random, minimum, maximum);
    }
    
    @Override
    public float nextFloat(final float minimum, final float maximum) {
        return MathHelper.func_151240_a(this.random, minimum, maximum);
    }
    
    @Override
    public double nextDouble(final double minimum, final double maximum) {
        return MathHelper.func_82716_a(this.random, minimum, maximum);
    }
    
    @Override
    public String getRandomUUID() {
        return MathHelper.func_180182_a(this.random).toString();
    }
}
