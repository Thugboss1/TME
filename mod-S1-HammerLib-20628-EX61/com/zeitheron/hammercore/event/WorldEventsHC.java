// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event;

import net.minecraft.world.World;
import java.io.Serializable;
import com.zeitheron.hammercore.lib.zlib.utils.IndexedMap;
import net.minecraftforge.event.world.WorldEvent;

public class WorldEventsHC
{
    public static class LoadData extends WorldEvent
    {
        public final IndexedMap<String, Serializable> additionalData;
        
        public LoadData(final World world, final IndexedMap<String, Serializable> pars) {
            super(world);
            this.additionalData = pars;
        }
    }
    
    public static class SaveData extends WorldEvent
    {
        public final IndexedMap<String, Serializable> additionalData;
        
        public SaveData(final World world, final IndexedMap<String, Serializable> pars) {
            super(world);
            this.additionalData = pars;
        }
    }
}
