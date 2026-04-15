// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import net.minecraft.entity.Entity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;

public final class MathHelper
{
    private static final String[] ORDINAL_SUFFIXES;
    
    public static float pointDistanceSpace(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        return (float)Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2) + (z1 - z2) * (z1 - z2));
    }
    
    public static float pointDistancePlane(final double x1, final double y1, final double x2, final double y2) {
        return VanillaPacketDispatcher.pointDistancePlane(x1, y1, x2, y2);
    }
    
    public static void setEntityMotionFromVector(final Entity entity, final Vector3 originalPosVector, final float modifier) {
        final Vector3 entityVector = Vector3.fromEntityCenter(entity);
        Vector3 finalVector = originalPosVector.subtract(entityVector);
        if (finalVector.mag() > 1.0) {
            finalVector = finalVector.normalize();
        }
        entity.field_70159_w = finalVector.x * modifier;
        entity.field_70181_x = finalVector.y * modifier;
        entity.field_70179_y = finalVector.z * modifier;
    }
    
    public static String numberToOrdinal(final int i) {
        return (i % 100 == 11 || i % 100 == 12 || i % 100 == 13) ? (i + "th") : (i + MathHelper.ORDINAL_SUFFIXES[i % 10]);
    }
    
    static {
        ORDINAL_SUFFIXES = new String[] { "th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th" };
    }
}
