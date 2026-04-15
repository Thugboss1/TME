// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;

public class AdvancedAABB extends AxisAlignedBB
{
    public EnumFacing fd;
    public Vec3d[][] drawOverride;
    
    public AdvancedAABB(final double xMin, final double yMin, final double zMin, final double xMax, final double yMax, final double zMax, final EnumFacing fd, final Vec3d[]... drawOverride) {
        super(xMin, yMin, zMin, xMax, yMax, zMax);
        this.fd = fd;
        this.drawOverride = drawOverride;
    }
    
    public AdvancedAABB(final double xMin, final double yMin, final double zMin, final double xMax, final double yMax, final double zMax, final EnumFacing fd) {
        this(xMin, yMin, zMin, xMax, yMax, zMax, fd, new Vec3d[0][]);
    }
    
    public AdvancedAABB(final double xMin, final double yMin, final double zMin, final double xMax, final double yMax, final double zMax, final Vec3d[]... drawOverride) {
        this(xMin, yMin, zMin, xMax, yMax, zMax, (EnumFacing)null, drawOverride);
    }
    
    public AdvancedAABB(final double xMin, final double yMin, final double zMin, final double xMax, final double yMax, final double zMax) {
        this(xMin, yMin, zMin, xMax, yMax, zMax, (EnumFacing)null, new Vec3d[0][]);
    }
    
    public AdvancedAABB(final AxisAlignedBB aabb, final EnumFacing fd) {
        this(aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f, fd, new Vec3d[0][]);
    }
}
