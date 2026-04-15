// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.universe;

import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraft.nbt.NBTTagCompound;

public class UniverseSavedEvent extends UniverseEvent
{
    private NBTTagCompound data;
    
    public UniverseSavedEvent(final Universe universe, final NBTTagCompound nbt) {
        super(universe);
        this.data = nbt;
    }
    
    public void setData(final String id, final NBTTagCompound nbt) {
        this.data.func_74782_a(id, (NBTBase)nbt);
    }
}
