// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight.state;

import me.paulf.wings.client.flight.Animator;

public final class StateLift extends State
{
    public StateLift() {
        this(2);
    }
    
    public StateLift(final int stateDelay) {
        super(stateDelay, Animator::beginLift);
    }
    
    @Override
    protected State createLift() {
        return this;
    }
    
    @Override
    protected State getDefault(final double y) {
        return (y >= 0.0) ? this.createGlide() : super.getDefault(y);
    }
}
