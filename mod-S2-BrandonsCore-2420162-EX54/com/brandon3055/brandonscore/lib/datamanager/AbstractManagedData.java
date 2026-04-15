// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib.datamanager;

public abstract class AbstractManagedData implements IManagedData
{
    protected String name;
    protected int index;
    
    public AbstractManagedData() {
        this.name = "";
        this.index = 0;
    }
    
    @Override
    public void setName(final String name) {
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void setIndex(final int index) {
        this.index = index;
    }
    
    @Override
    public int getIndex() {
        return this.index;
    }
}
