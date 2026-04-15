// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.universe;

import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class PersistentScheduledTaskEvent extends UniverseEvent
{
    private final ResourceLocation id;
    private final NBTTagCompound data;
    
    public PersistentScheduledTaskEvent(final Universe universe, final ResourceLocation i, final NBTTagCompound d) {
        super(universe);
        this.id = i;
        this.data = d;
    }
    
    public ResourceLocation getID() {
        return this.id;
    }
    
    public NBTTagCompound getData() {
        return this.data;
    }
}
