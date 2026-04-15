// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.Event;

@SideOnly(Side.CLIENT)
public class ResourceManagerReloadEvent extends Event
{
    final IResourceManager manager;
    final Predicate<IResourceType> resourceType;
    
    public ResourceManagerReloadEvent(final IResourceManager manager, final Predicate<IResourceType> resourceType) {
        this.manager = manager;
        this.resourceType = resourceType;
    }
    
    public IResourceManager getManager() {
        return this.manager;
    }
    
    public Predicate<IResourceType> getResourceType() {
        return this.resourceType;
    }
    
    public boolean isType(final IResourceType type) {
        return this.resourceType.test(type);
    }
}
