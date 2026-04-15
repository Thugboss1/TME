// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.util.EnumFacing;
import codechicken.lib.vec.Vector3;

public class VectorUtils
{
    public static Vector3 calculateNormal(final Vector3... vertices) {
        final Vector3 diff1 = vertices[1].copy().subtract(vertices[0]);
        final Vector3 diff2 = vertices[2].copy().subtract(vertices[0]);
        return diff1.crossProduct(diff2).normalize().copy();
    }
    
    public static int findSide(final Vector3 normal) {
        if (normal.y <= -0.99) {
            return 0;
        }
        if (normal.y >= 0.99) {
            return 1;
        }
        if (normal.z <= -0.99) {
            return 2;
        }
        if (normal.z >= 0.99) {
            return 3;
        }
        if (normal.x <= -0.99) {
            return 4;
        }
        if (normal.x >= 0.99) {
            return 5;
        }
        return -1;
    }
    
    public static EnumFacing calcNormalSide(final Vector3 normal) {
        if (normal.y <= -0.99) {
            return EnumFacing.DOWN;
        }
        if (normal.y >= 0.99) {
            return EnumFacing.UP;
        }
        if (normal.z <= -0.99) {
            return EnumFacing.NORTH;
        }
        if (normal.z >= 0.99) {
            return EnumFacing.SOUTH;
        }
        if (normal.x <= -0.99) {
            return EnumFacing.WEST;
        }
        if (normal.x >= 0.99) {
            return EnumFacing.EAST;
        }
        return null;
    }
}
