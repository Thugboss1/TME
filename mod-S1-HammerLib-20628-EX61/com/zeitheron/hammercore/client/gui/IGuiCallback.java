// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui;

import com.zeitheron.hammercore.lib.zlib.utils.IndexedMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.hammercore.utils.WorldLocation;
import net.minecraft.entity.player.EntityPlayer;
import java.util.function.BiFunction;

public interface IGuiCallback
{
    default void setGuiID(final int id) {
        Vars.ids.put(id, this);
    }
    
    default int getGuiID() {
        final Integer i = Vars.ids.getKey(this);
        return (i != null) ? i : 0;
    }
    
    default IGuiCallback create(final BiFunction<EntityPlayer, WorldLocation, Object> client, final BiFunction<EntityPlayer, WorldLocation, Object> server) {
        return new IGuiCallback() {
            @Override
            public Object getServerGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
                return server.apply(player, new WorldLocation(world, pos));
            }
            
            @Override
            public Object getClientGuiElement(final EntityPlayer player, final World world, final BlockPos pos) {
                return client.apply(player, new WorldLocation(world, pos));
            }
        };
    }
    
    Object getServerGuiElement(final EntityPlayer p0, final World p1, final BlockPos p2);
    
    Object getClientGuiElement(final EntityPlayer p0, final World p1, final BlockPos p2);
    
    public static class Vars
    {
        private static final IndexedMap<Integer, IGuiCallback> ids;
        
        static {
            ids = new IndexedMap<Integer, IGuiCallback>();
        }
    }
}
