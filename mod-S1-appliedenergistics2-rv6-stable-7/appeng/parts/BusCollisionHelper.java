// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts;

import appeng.api.util.AEPartLocation;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import appeng.api.parts.IPartCollisionHelper;

public class BusCollisionHelper implements IPartCollisionHelper
{
    private final List<AxisAlignedBB> boxes;
    private final EnumFacing x;
    private final EnumFacing y;
    private final EnumFacing z;
    private final Entity entity;
    private final boolean isVisual;
    
    public BusCollisionHelper(final List<AxisAlignedBB> boxes, final EnumFacing x, final EnumFacing y, final EnumFacing z, final Entity e, final boolean visual) {
        this.boxes = boxes;
        this.x = x;
        this.y = y;
        this.z = z;
        this.entity = e;
        this.isVisual = visual;
    }
    
    public BusCollisionHelper(final List<AxisAlignedBB> boxes, final AEPartLocation s, final Entity e, final boolean visual) {
        this.boxes = boxes;
        this.entity = e;
        this.isVisual = visual;
        switch (s) {
            case DOWN: {
                this.x = EnumFacing.EAST;
                this.y = EnumFacing.NORTH;
                this.z = EnumFacing.DOWN;
                break;
            }
            case UP: {
                this.x = EnumFacing.EAST;
                this.y = EnumFacing.SOUTH;
                this.z = EnumFacing.UP;
                break;
            }
            case EAST: {
                this.x = EnumFacing.SOUTH;
                this.y = EnumFacing.UP;
                this.z = EnumFacing.EAST;
                break;
            }
            case WEST: {
                this.x = EnumFacing.NORTH;
                this.y = EnumFacing.UP;
                this.z = EnumFacing.WEST;
                break;
            }
            case NORTH: {
                this.x = EnumFacing.WEST;
                this.y = EnumFacing.UP;
                this.z = EnumFacing.NORTH;
                break;
            }
            case SOUTH: {
                this.x = EnumFacing.EAST;
                this.y = EnumFacing.UP;
                this.z = EnumFacing.SOUTH;
                break;
            }
            default: {
                this.x = EnumFacing.EAST;
                this.y = EnumFacing.UP;
                this.z = EnumFacing.SOUTH;
                break;
            }
        }
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    @Override
    public void addBox(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        minX /= 16.0;
        minY /= 16.0;
        minZ /= 16.0;
        maxX /= 16.0;
        maxY /= 16.0;
        maxZ /= 16.0;
        double aX = minX * this.x.func_82601_c() + minY * this.y.func_82601_c() + minZ * this.z.func_82601_c();
        double aY = minX * this.x.func_96559_d() + minY * this.y.func_96559_d() + minZ * this.z.func_96559_d();
        double aZ = minX * this.x.func_82599_e() + minY * this.y.func_82599_e() + minZ * this.z.func_82599_e();
        double bX = maxX * this.x.func_82601_c() + maxY * this.y.func_82601_c() + maxZ * this.z.func_82601_c();
        double bY = maxX * this.x.func_96559_d() + maxY * this.y.func_96559_d() + maxZ * this.z.func_96559_d();
        double bZ = maxX * this.x.func_82599_e() + maxY * this.y.func_82599_e() + maxZ * this.z.func_82599_e();
        if (this.x.func_82601_c() + this.y.func_82601_c() + this.z.func_82601_c() < 0) {
            ++aX;
            ++bX;
        }
        if (this.x.func_96559_d() + this.y.func_96559_d() + this.z.func_96559_d() < 0) {
            ++aY;
            ++bY;
        }
        if (this.x.func_82599_e() + this.y.func_82599_e() + this.z.func_82599_e() < 0) {
            ++aZ;
            ++bZ;
        }
        minX = Math.min(aX, bX);
        minY = Math.min(aY, bY);
        minZ = Math.min(aZ, bZ);
        maxX = Math.max(aX, bX);
        maxY = Math.max(aY, bY);
        maxZ = Math.max(aZ, bZ);
        this.boxes.add(new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ));
    }
    
    @Override
    public EnumFacing getWorldX() {
        return this.x;
    }
    
    @Override
    public EnumFacing getWorldY() {
        return this.y;
    }
    
    @Override
    public EnumFacing getWorldZ() {
        return this.z;
    }
    
    @Override
    public boolean isBBCollision() {
        return !this.isVisual;
    }
}
