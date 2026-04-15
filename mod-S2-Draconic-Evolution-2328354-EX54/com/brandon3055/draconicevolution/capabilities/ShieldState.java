// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.capabilities;

public class ShieldState implements IShieldState
{
    private boolean shieldState;
    
    public ShieldState() {
        this.shieldState = true;
    }
    
    @Override
    public boolean getShieldState() {
        return this.shieldState;
    }
    
    @Override
    public void setShieldState(final boolean state) {
        this.shieldState = state;
    }
}
