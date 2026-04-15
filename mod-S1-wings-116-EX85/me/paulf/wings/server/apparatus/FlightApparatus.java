// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.apparatus;

import me.paulf.wings.server.flight.Flight;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface FlightApparatus
{
    void onFlight(final EntityPlayer p0, final ItemStack p1, final Vec3d p2);
    
    void onLanding(final EntityPlayer p0, final ItemStack p1, final Vec3d p2);
    
    boolean isUsable(final EntityPlayer p0, final ItemStack p1);
    
    boolean isLandable(final EntityPlayer p0, final ItemStack p1);
    
    FlightState createState(final Flight p0);
    
    public interface FlightState
    {
        public static final FlightState VOID = (player, stack) -> {};
        
        void onUpdate(final EntityPlayer p0, final ItemStack p1);
    }
}
