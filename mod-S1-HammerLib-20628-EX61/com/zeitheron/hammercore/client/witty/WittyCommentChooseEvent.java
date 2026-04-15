// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.witty;

import java.util.Random;
import net.minecraftforge.fml.common.eventhandler.Event;

public class WittyCommentChooseEvent extends Event
{
    public final Random rand;
    private IWittyComment witty;
    
    public WittyCommentChooseEvent() {
        this.rand = new Random();
    }
    
    public boolean isCustomWittyComment() {
        return this.getWittyComment() != null;
    }
    
    public IWittyComment getWittyComment() {
        return this.witty;
    }
    
    public void setWittyComment(final IWittyComment witty) {
        this.witty = witty;
    }
}
