// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure.rule;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;

public class FixedRule extends RepeatRule
{
    protected int times;
    protected int countdown;
    
    public FixedRule(final int times) {
        this.times = times;
        this.countdown = times;
    }
    
    @Override
    public boolean continueRepeating(final World world, final Random rand, final BlockPos.MutableBlockPos position) {
        return this.countdown > 0;
    }
    
    @Override
    public void repeat(final World world, final Random rand, final BlockPos.MutableBlockPos position) {
        --this.countdown;
        position.func_181079_c(position.func_177958_n() + this.getSpacingX(), position.func_177956_o() + this.getSpacingY(), position.func_177952_p() + this.getSpacingZ());
    }
    
    @Override
    public void reset(final World world, final Random random, final BlockPos.MutableBlockPos pos) {
        this.countdown = this.times;
    }
}
