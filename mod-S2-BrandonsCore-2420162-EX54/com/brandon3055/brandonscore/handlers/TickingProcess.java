// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.handlers;

public class TickingProcess implements IProcess
{
    public int tick;
    
    public TickingProcess() {
        this.tick = 0;
    }
    
    @Override
    public void updateProcess() {
        ++this.tick;
    }
    
    @Override
    public boolean isDead() {
        return false;
    }
}
