// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.raytracer;

import codechicken.lib.math.MathHelper;
import net.minecraft.util.EnumFacing;
import codechicken.lib.vec.Vector3;
import net.minecraft.util.math.AxisAlignedBB;
import codechicken.lib.vec.Cuboid6;

public class IndexedCuboid6 extends Cuboid6
{
    public Object data;
    
    public IndexedCuboid6(final Object data, final Cuboid6 cuboid) {
        super(cuboid);
        this.data = data;
    }
    
    public IndexedCuboid6(final Object data, final AxisAlignedBB box) {
        super(box);
        this.data = data;
    }
    
    public CuboidRayTraceResult calculateIntercept(final Vector3 start, final Vector3 end) {
        Vector3 hit = null;
        EnumFacing sideHit = null;
        double dist = Double.MAX_VALUE;
        for (final EnumFacing face : EnumFacing.values()) {
            Vector3 suspectHit = null;
            switch (face) {
                case DOWN: {
                    suspectHit = start.copy().XZintercept(end, this.min.y);
                    break;
                }
                case UP: {
                    suspectHit = start.copy().XZintercept(end, this.max.y);
                    break;
                }
                case NORTH: {
                    suspectHit = start.copy().XYintercept(end, this.min.z);
                    break;
                }
                case SOUTH: {
                    suspectHit = start.copy().XYintercept(end, this.max.z);
                    break;
                }
                case WEST: {
                    suspectHit = start.copy().YZintercept(end, this.min.x);
                    break;
                }
                case EAST: {
                    suspectHit = start.copy().YZintercept(end, this.max.x);
                    break;
                }
            }
            Label_0452: {
                if (suspectHit != null) {
                    switch (face) {
                        case DOWN:
                        case UP: {
                            if (!MathHelper.between(this.min.x, suspectHit.x, this.max.x)) {
                                break Label_0452;
                            }
                            if (!MathHelper.between(this.min.z, suspectHit.z, this.max.z)) {
                                break Label_0452;
                            }
                            break;
                        }
                        case NORTH:
                        case SOUTH: {
                            if (!MathHelper.between(this.min.x, suspectHit.x, this.max.x)) {
                                break Label_0452;
                            }
                            if (!MathHelper.between(this.min.y, suspectHit.y, this.max.y)) {
                                break Label_0452;
                            }
                            break;
                        }
                        case WEST:
                        case EAST: {
                            if (!MathHelper.between(this.min.y, suspectHit.y, this.max.y)) {
                                break Label_0452;
                            }
                            if (!MathHelper.between(this.min.z, suspectHit.z, this.max.z)) {
                                break Label_0452;
                            }
                            break;
                        }
                    }
                    final double suspectDist = suspectHit.copy().subtract(start).magSquared();
                    if (suspectDist < dist) {
                        sideHit = face;
                        dist = suspectDist;
                        hit = suspectHit;
                    }
                }
            }
        }
        if (sideHit != null && hit != null) {
            return new CuboidRayTraceResult(hit, sideHit, this, dist);
        }
        return null;
    }
    
    @Override
    public IndexedCuboid6 copy() {
        return new IndexedCuboid6(this.data, this);
    }
}
