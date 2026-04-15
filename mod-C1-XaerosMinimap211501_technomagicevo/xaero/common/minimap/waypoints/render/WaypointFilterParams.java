// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints.render;

import net.minecraft.util.math.Vec3d;

public class WaypointFilterParams
{
    public double cameraX;
    public double cameraY;
    public double cameraZ;
    public double actualEntityX;
    public double actualEntityY;
    public double actualEntityZ;
    public Vec3d lookVector;
    public double dimDiv;
    public boolean deathpoints;
    public double waypointsDistance;
    public double waypointsDistanceMin;
    public double playerY;
    
    public void setParams(final double cameraX, final double cameraY, final double cameraZ, final double actualEntityX, final double actualEntityY, final double actualEntityZ, final Vec3d lookVector, final double dimDiv, final boolean deathpoints, final double waypointsDistance, final double waypointsDistanceMin, final double playerY) {
        this.cameraX = cameraX;
        this.cameraY = cameraY;
        this.cameraZ = cameraZ;
        this.actualEntityX = actualEntityX;
        this.actualEntityY = actualEntityY;
        this.actualEntityZ = actualEntityZ;
        this.lookVector = lookVector;
        this.dimDiv = dimDiv;
        this.deathpoints = deathpoints;
        this.waypointsDistance = waypointsDistance;
        this.waypointsDistanceMin = waypointsDistanceMin;
        this.playerY = playerY;
    }
}
