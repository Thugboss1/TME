// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.world.World;

public interface IWailaEntityAccessor
{
    @Nonnull
    World getWorld();
    
    @Nonnull
    EntityPlayer getPlayer();
    
    @Nonnull
    Entity getEntity();
    
    @Nonnull
    RayTraceResult getMOP();
    
    @Nullable
    Vec3d getRenderingPosition();
    
    @Nonnull
    NBTTagCompound getNBTData();
    
    int getNBTInteger(final NBTTagCompound p0, final String p1);
    
    double getPartialFrame();
}
