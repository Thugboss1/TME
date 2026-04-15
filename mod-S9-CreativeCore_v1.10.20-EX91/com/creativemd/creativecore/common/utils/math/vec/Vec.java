// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

import java.lang.reflect.InvocationTargetException;

public abstract class Vec<T extends Vec>
{
    public Vec() {
    }
    
    public Vec(final Vec vec) {
        for (int i = 0; i < vec.getDimensionCount(); ++i) {
            this.setValueByDim(i, vec.getValueByDim(i));
        }
    }
    
    public abstract void setValueByDim(final int p0, final double p1);
    
    public abstract double getValueByDim(final int p0);
    
    public abstract int getDimensionCount();
    
    public T copy() {
        return (T)copyVec(this);
    }
    
    public T add(final Vec vec) {
        final T newVec = this.copy();
        for (int i = 0; i < vec.getDimensionCount(); ++i) {
            newVec.setValueByDim(i, newVec.getValueByDim(i) + vec.getValueByDim(i));
        }
        return newVec;
    }
    
    public T sub(final Vec vec) {
        final T newVec = this.copy();
        for (int i = 0; i < vec.getDimensionCount(); ++i) {
            newVec.setValueByDim(i, newVec.getValueByDim(i) - vec.getValueByDim(i));
        }
        return newVec;
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("[");
        for (int i = 0; i < this.getDimensionCount(); ++i) {
            if (i > 0) {
                builder.append(",");
            }
            builder.append(this.getValueByDim(i));
        }
        builder.append("]");
        return builder.toString();
    }
    
    public static Vec copyVec(final Vec vec) {
        switch (vec.getDimensionCount()) {
            case 1: {
                return new Vec1(vec);
            }
            case 2: {
                return new Vec2(vec);
            }
            case 3: {
                return new Vec3(vec);
            }
            default: {
                return null;
            }
        }
    }
    
    public static Vec createEmptyVec(final Class className) {
        try {
            return className.getConstructor(Vec.class).newInstance(new Vec1(0.0));
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
            return null;
        }
    }
}
