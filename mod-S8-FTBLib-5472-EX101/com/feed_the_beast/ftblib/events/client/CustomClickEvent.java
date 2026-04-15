// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.client;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import com.feed_the_beast.ftblib.events.FTBLibEvent;

@Cancelable
public class CustomClickEvent extends FTBLibEvent
{
    private final ResourceLocation id;
    
    public CustomClickEvent(final ResourceLocation _id) {
        this.id = _id;
    }
    
    public ResourceLocation getID() {
        return this.id;
    }
}
