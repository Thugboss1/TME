// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.structure;

import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.util.EnumFacing;

public abstract class StructureGenerator
{
    public static final EnumFacing[] CLOCKWISE_FACINGS;
    
    public static EnumFacing getNextClockwise(final EnumFacing facing) {
        final int index = ArrayUtils.indexOf((Object[])StructureGenerator.CLOCKWISE_FACINGS, (Object)facing);
        if (index < 0) {
            throw new IllegalArgumentException();
        }
        return StructureGenerator.CLOCKWISE_FACINGS[(index + 1) % StructureGenerator.CLOCKWISE_FACINGS.length];
    }
    
    public abstract void generate(final World p0, final BlockPos p1, final Random p2);
    
    public abstract StructureGenerator rotate(final EnumFacing p0, final EnumFacing p1);
    
    public abstract StructureGenerator rotateTowards(final EnumFacing p0);
    
    static {
        CLOCKWISE_FACINGS = new EnumFacing[] { EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST };
    }
}
