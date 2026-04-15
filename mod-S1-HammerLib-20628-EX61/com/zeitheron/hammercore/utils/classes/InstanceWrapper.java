// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.classes;

public class InstanceWrapper extends ClassWrapper
{
    private Object inst;
    
    public InstanceWrapper(final Object inst) {
        super(inst.getClass());
        this.inst = inst;
    }
    
    @Override
    public Object getInstance() {
        return this.inst;
    }
}
