// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.graph;

import java.util.HashMap;

public class LinearGraph extends Graph
{
    public LinearGraph(final HashMap<Float, Float> points) {
        super(points);
    }
    
    @Override
    public float getY(final float x) {
        final Float pointBefore = this.getPreviousPointX(x);
        final Float pointAfter = this.getNextPointX(x);
        if (pointBefore != null && pointAfter != null) {
            if (pointBefore == pointAfter) {
                return this.points.get(pointBefore);
            }
            final float distance = pointAfter - pointBefore;
            final float relativePos = x - pointBefore;
            final float percentage = relativePos / distance;
            final float pointBeforeY = this.points.get(pointBefore);
            final float distanceY = this.points.get(pointAfter) - pointBeforeY;
            return pointBeforeY + distanceY * percentage;
        }
        else {
            if (pointBefore != null) {
                return this.points.get(pointBefore);
            }
            if (pointAfter != null) {
                return this.points.get(pointAfter);
            }
            return 0.0f;
        }
    }
}
