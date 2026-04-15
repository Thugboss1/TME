// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure.rule;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;

public class PlaceRule extends RepeatRule
{
    private boolean placed;
    
    @Override
    public boolean continueRepeating(final World world, final Random rand, final BlockPos.MutableBlockPos position) {
        return !this.placed;
    }
    
    @Override
    public void repeat(final World world, final Random rand, final BlockPos.MutableBlockPos position) {
        this.placed = true;
    }
    
    @Override
    public void reset(final World world, final Random random, final BlockPos.MutableBlockPos pos) {
        this.placed = false;
    }
}
