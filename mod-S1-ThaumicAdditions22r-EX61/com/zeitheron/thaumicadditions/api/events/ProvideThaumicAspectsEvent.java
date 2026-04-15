// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.events;

import java.util.ArrayList;
import thaumcraft.api.aspects.Aspect;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ProvideThaumicAspectsEvent extends Event
{
    public final List<Aspect> aspects;
    
    public ProvideThaumicAspectsEvent() {
        (this.aspects = new ArrayList<Aspect>()).addAll(Aspect.aspects.values());
    }
    
    public void add(final Aspect aspect) {
        if (!this.aspects.contains(aspect)) {
            this.aspects.add(aspect);
        }
    }
    
    public List<Aspect> getAspects() {
        return this.aspects;
    }
}
