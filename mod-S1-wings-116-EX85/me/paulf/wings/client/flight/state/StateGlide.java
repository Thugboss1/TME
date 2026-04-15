// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.flight.state;

import me.paulf.wings.client.flight.Animator;

public final class StateGlide extends State
{
    private static final int LIFT_STATE_DELAY = 6;
    
    public StateGlide() {
        super(Animator::beginGlide);
    }
    
    @Override
    protected State createLift() {
        return new StateLift(6);
    }
    
    @Override
    protected State createGlide() {
        return this;
    }
}
