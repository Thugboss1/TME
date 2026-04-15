// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.computers;

public class ArgHelper
{
    private final Object[] args;
    
    public ArgHelper(final Object[] args) {
        this.args = args;
    }
    
    public int count() {
        return this.args.length;
    }
    
    public Object checkAny(final int index) {
        if (index >= this.count()) {
            throw new IllegalArgumentException("Expected argument at index: " + index);
        }
        return this.args[index];
    }
    
    public boolean checkBoolean(final int index) {
        if (index >= this.count()) {
            throw new IllegalArgumentException("Expected boolean at index: " + index);
        }
        if (this.args[index] instanceof Boolean) {
            return (boolean)this.args[index];
        }
        throw new IllegalArgumentException("Expected boolean at index: " + index);
    }
    
    public int checkInteger(final int index) {
        if (index >= this.count()) {
            throw new IllegalArgumentException("Expected integer at index: " + index);
        }
        if (this.args[index] instanceof Double) {
            final double d = (double)this.args[index];
            return (int)d;
        }
        throw new IllegalArgumentException("Expected integer at index: " + index);
    }
    
    public double checkDouble(final int index) {
        if (index >= this.count()) {
            throw new IllegalArgumentException("Expected double at index: " + index);
        }
        if (this.args[index] instanceof Double) {
            return (double)this.args[index];
        }
        throw new IllegalArgumentException("Expected double at index: " + index);
    }
    
    public Object[] toArray() {
        return this.args;
    }
}
