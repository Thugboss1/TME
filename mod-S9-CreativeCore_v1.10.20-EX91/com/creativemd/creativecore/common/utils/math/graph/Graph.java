// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.graph;

import java.util.Iterator;
import java.util.HashMap;

public abstract class Graph
{
    public final HashMap<Float, Float> points;
    
    public Graph(final HashMap<Float, Float> points) {
        this.points = points;
    }
    
    public Float getPreviousPointX(final float below) {
        Float next = null;
        for (final Float point : this.points.keySet()) {
            if (point <= below && (next == null || point > next)) {
                next = point;
            }
        }
        return next;
    }
    
    public Float getNextPointX(final float above) {
        Float next = null;
        for (final Float point : this.points.keySet()) {
            if (point >= above && (next == null || point < next)) {
                next = point;
            }
        }
        return next;
    }
    
    public float getLastPointX() {
        return this.getPreviousPointX(Float.MAX_VALUE);
    }
    
    public float getFirstPointX() {
        return this.getNextPointX(Float.MIN_VALUE);
    }
    
    public abstract float getY(final float p0);
}
