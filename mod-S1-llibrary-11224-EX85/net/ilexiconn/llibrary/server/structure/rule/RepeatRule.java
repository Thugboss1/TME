// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure.rule;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;

public abstract class RepeatRule
{
    private int spacingX;
    private int spacingY;
    private int spacingZ;
    
    public void setSpacing(final int spacingX, final int spacingY, final int spacingZ) {
        this.spacingX = spacingX;
        this.spacingY = spacingY;
        this.spacingZ = spacingZ;
    }
    
    public int getSpacingX() {
        return this.spacingX;
    }
    
    public int getSpacingY() {
        return this.spacingY;
    }
    
    public int getSpacingZ() {
        return this.spacingZ;
    }
    
    public abstract boolean continueRepeating(final World p0, final Random p1, final BlockPos.MutableBlockPos p2);
    
    public abstract void repeat(final World p0, final Random p1, final BlockPos.MutableBlockPos p2);
    
    public abstract void reset(final World p0, final Random p1, final BlockPos.MutableBlockPos p2);
    
    public void init(final World world, final Random random, final BlockPos.MutableBlockPos pos) {
        this.reset(world, random, pos);
    }
}
