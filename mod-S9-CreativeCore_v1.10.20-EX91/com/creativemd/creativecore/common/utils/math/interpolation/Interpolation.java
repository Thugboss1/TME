// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.interpolation;

import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import com.creativemd.creativecore.common.utils.math.vec.Vec;

public abstract class Interpolation<T extends Vec>
{
    protected LinkedHashMap<Double, T> points;
    protected ArrayList<T> pointVecs;
    private final Class classOfT;
    
    public Interpolation(final double[] times, final T[] points) {
        this.points = new LinkedHashMap<Double, T>();
        this.pointVecs = new ArrayList<T>();
        if (points.length < 2) {
            throw new IllegalArgumentException("At least two points are needed!");
        }
        if (times.length != points.length) {
            throw new IllegalArgumentException("Invalid times array!");
        }
        this.classOfT = points[0].getClass();
        for (int i = 0; i < points.length; ++i) {
            this.points.put(times[i], points[i]);
        }
        this.pointVecs = new ArrayList<T>((Collection<? extends T>)this.points.values());
    }
    
    public Interpolation(final T... points) {
        this.points = new LinkedHashMap<Double, T>();
        this.pointVecs = new ArrayList<T>();
        if (points.length < 2) {
            throw new IllegalArgumentException("At least two points are needed!");
        }
        this.classOfT = points[0].getClass();
        double time = 0.0;
        final double stepLength = 1.0 / (points.length - 1);
        for (int i = 0; i < points.length; ++i) {
            this.points.put(time, points[i]);
            time += stepLength;
        }
        this.pointVecs = new ArrayList<T>((Collection<? extends T>)this.points.values());
    }
    
    protected double getValue(final int index, final int dim) {
        return this.pointVecs.get(index).getValueByDim(dim);
    }
    
    public T valueAt(final double t) {
        if (t < 0.0 || t > 1.0) {
            return (T)Vec.createEmptyVec(this.classOfT);
        }
        Map.Entry<Double, T> firstPoint = null;
        int indexFirst = -1;
        Map.Entry<Double, T> secondPoint = null;
        int indexSecond = -1;
        int i = 0;
        for (final Map.Entry<Double, T> entry : this.points.entrySet()) {
            if (entry.getKey() >= t) {
                if (firstPoint == null) {
                    firstPoint = entry;
                    indexFirst = i;
                    break;
                }
                secondPoint = entry;
                indexSecond = i;
                break;
            }
            else {
                firstPoint = entry;
                indexFirst = i;
                ++i;
            }
        }
        if (secondPoint == null) {
            return firstPoint.getValue().copy();
        }
        final T vec = (T)Vec.copyVec(firstPoint.getValue());
        final double pointDistance = secondPoint.getKey() - firstPoint.getKey();
        final double mu = (t - firstPoint.getKey()) / pointDistance;
        for (int dim = 0; dim < vec.getDimensionCount(); ++dim) {
            vec.setValueByDim(dim, this.valueAt(mu, indexFirst, indexSecond, dim));
        }
        return vec;
    }
    
    public abstract double valueAt(final double p0, final int p1, final int p2, final int p3);
}
