// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure.rule;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;

public class RandomRule extends FixedRule
{
    private int max;
    private int min;
    
    public RandomRule(final int min, final int max) {
        this(min, max, false);
    }
    
    public RandomRule(final int min, final int max, final boolean maxIncluded) {
        super(0);
        this.min = min;
        this.max = max;
        if (maxIncluded) {
            ++this.max;
        }
    }
    
    @Override
    public void reset(final World world, final Random random, final BlockPos.MutableBlockPos pos) {
        this.times = random.nextInt(this.max - this.min) + this.min;
    }
    
    @Override
    public void init(final World world, final Random random, final BlockPos.MutableBlockPos pos) {
        this.countdown = this.times;
    }
}
