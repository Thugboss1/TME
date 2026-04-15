// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting;

import java.util.List;
import net.minecraftforge.fml.common.eventhandler.Event;

public class LightUniformEvent extends Event
{
    final List<ColoredLight> lights;
    
    public LightUniformEvent(final List<ColoredLight> lights) {
        this.lights = lights;
    }
    
    public List<ColoredLight> getLights() {
        return this.lights;
    }
    
    public boolean isCancelable() {
        return false;
    }
}
