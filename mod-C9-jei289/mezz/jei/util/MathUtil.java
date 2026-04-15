// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import java.util.Iterator;
import java.awt.Rectangle;
import java.util.Collection;

public final class MathUtil
{
    private MathUtil() {
    }
    
    public static int divideCeil(final int numerator, final int denominator) {
        return (int)Math.ceil(numerator / (float)denominator);
    }
    
    public static int clamp(final int value, final int min, final int max) {
        if (value < min) {
            return min;
        }
        return Math.min(value, max);
    }
    
    public static boolean intersects(final Collection<Rectangle> areas, final Rectangle comparisonArea) {
        for (final Rectangle area : areas) {
            if (area.intersects(comparisonArea)) {
                return true;
            }
        }
        return false;
    }
    
    public static Rectangle moveDownToAvoidIntersection(final Collection<Rectangle> areas, final Rectangle comparisonArea) {
        for (final Rectangle area : areas) {
            if (area.intersects(comparisonArea)) {
                final Rectangle movedDown = new Rectangle(comparisonArea);
                movedDown.y = area.y + area.height;
                return moveDownToAvoidIntersection(areas, movedDown);
            }
        }
        return comparisonArea;
    }
    
    public static boolean contains(final Collection<Rectangle> areas, final int x, final int y) {
        for (final Rectangle guiArea : areas) {
            if (guiArea.contains(x, y)) {
                return true;
            }
        }
        return false;
    }
}
