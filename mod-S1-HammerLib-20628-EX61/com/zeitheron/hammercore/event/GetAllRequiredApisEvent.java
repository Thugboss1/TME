// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event;

import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fml.common.eventhandler.Event;

public class GetAllRequiredApisEvent extends Event
{
    public final Map<String, String> NDEP;
    
    public GetAllRequiredApisEvent() {
        this.NDEP = new HashMap<String, String>();
    }
    
    public void addRequiredApi(final String api) {
        this.NDEP.put(api, "~");
    }
    
    public void addRequiredApi(final String api, final String version) {
        this.NDEP.put(api, "=" + version);
    }
}
