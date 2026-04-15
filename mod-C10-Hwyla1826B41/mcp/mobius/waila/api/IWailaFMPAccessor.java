// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import net.minecraft.util.math.Vec3d;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

@Deprecated
public interface IWailaFMPAccessor
{
    World getWorld();
    
    EntityPlayer getPlayer();
    
    TileEntity getTileEntity();
    
    RayTraceResult getPosition();
    
    NBTTagCompound getNBTData();
    
    NBTTagCompound getFullNBTData();
    
    int getNBTInteger(final NBTTagCompound p0, final String p1);
    
    double getPartialFrame();
    
    Vec3d getRenderingPosition();
    
    String getID();
}
