// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.events;

import net.minecraft.util.DamageSource;
import net.minecraftforge.fml.common.eventhandler.Event;

public class DamageSourceEvent extends Event
{
    final DamageSource source;
    
    protected DamageSourceEvent(final DamageSource source) {
        this.source = source;
    }
    
    public DamageSource getSource() {
        return this.source;
    }
    
    public boolean isCancelable() {
        return false;
    }
    
    public static class Init extends DamageSourceEvent
    {
        protected Init(final DamageSource source) {
            super(source);
        }
    }
}
