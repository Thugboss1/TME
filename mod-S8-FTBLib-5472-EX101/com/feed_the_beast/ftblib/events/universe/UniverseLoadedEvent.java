// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.universe;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.WorldServer;
import com.feed_the_beast.ftblib.lib.data.Universe;

public abstract class UniverseLoadedEvent extends UniverseEvent
{
    public UniverseLoadedEvent(final Universe universe) {
        super(universe);
    }
    
    public WorldServer getWorld() {
        return this.getUniverse().world;
    }
    
    public static class Pre extends UniverseLoadedEvent
    {
        private final NBTTagCompound data;
        
        public Pre(final Universe universe, final NBTTagCompound nbt) {
            super(universe);
            this.data = nbt;
        }
        
        public NBTTagCompound getData(final String id) {
            final NBTTagCompound tag = this.data.func_74775_l(id);
            return tag.func_82582_d() ? this.data.func_74775_l(id + ":data") : tag;
        }
    }
    
    public static class CreateServerTeams extends UniverseLoadedEvent
    {
        public CreateServerTeams(final Universe universe) {
            super(universe);
        }
    }
    
    public static class Post extends UniverseLoadedEvent
    {
        private final NBTTagCompound data;
        
        public Post(final Universe universe, final NBTTagCompound nbt) {
            super(universe);
            this.data = nbt;
        }
        
        public NBTTagCompound getData(final String id) {
            final NBTTagCompound tag = this.data.func_74775_l(id);
            return tag.func_82582_d() ? this.data.func_74775_l(id + ":data") : tag;
        }
    }
    
    public static class Finished extends UniverseLoadedEvent
    {
        public Finished(final Universe universe) {
            super(universe);
        }
    }
}
