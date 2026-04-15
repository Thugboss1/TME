// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.flight;

import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.eventhandler.Event;

public final class AttachFlightCapabilityEvent extends Event
{
    private final AttachCapabilitiesEvent<Entity> event;
    private final Flight instance;
    
    private AttachFlightCapabilityEvent(final AttachCapabilitiesEvent<Entity> event, final Flight instance) {
        this.event = event;
        this.instance = instance;
    }
    
    public Entity getObject() {
        return (Entity)this.event.getObject();
    }
    
    public void addCapability(final ResourceLocation key, final ICapabilityProvider cap) {
        this.event.addCapability(key, cap);
    }
    
    public Flight getInstance() {
        return this.instance;
    }
    
    public static AttachFlightCapabilityEvent create(final AttachCapabilitiesEvent<Entity> event, final Flight instance) {
        return new AttachFlightCapabilityEvent(event, instance);
    }
}
