// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import com.buuz135.industrial.proxy.block.BlockConveyor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;

public class MovementUtils
{
    public static void handleConveyorMovement(final Entity entity, final EnumFacing direction, final BlockPos pos, final BlockConveyor.EnumType type) {
        if (entity instanceof EntityPlayer && entity.func_70093_af()) {
            return;
        }
        if (entity.field_70163_u - pos.func_177956_o() > 0.3 && !type.isVertical()) {
            return;
        }
        try {
            final AxisAlignedBB collision = entity.field_70170_p.func_180495_p(pos).func_177230_c().func_180646_a(entity.field_70170_p.func_180495_p(pos), (IBlockAccess)entity.field_70170_p, pos).func_186670_a(pos);
            if (!type.isVertical() && !collision.func_186662_g(0.01).func_72326_a(entity.func_174813_aQ())) {
                return;
            }
            double speed = 0.2;
            if (type.isFast()) {
                speed *= 2.0;
            }
            Vec3d vec3d = new Vec3d(speed * direction.func_176730_m().func_177958_n(), speed * direction.func_176730_m().func_177956_o(), speed * direction.func_176730_m().func_177952_p());
            if (type.isVertical()) {
                vec3d = vec3d.func_72441_c(0.0, type.isUp() ? 0.258 : -0.05, 0.0);
                entity.field_70122_E = false;
            }
            if (direction == EnumFacing.NORTH || direction == EnumFacing.SOUTH) {
                if (entity.field_70165_t - pos.func_177958_n() < 0.45) {
                    vec3d = vec3d.func_72441_c(0.08, 0.0, 0.0);
                }
                else if (entity.field_70165_t - pos.func_177958_n() > 0.55) {
                    vec3d = vec3d.func_72441_c(-0.08, 0.0, 0.0);
                }
            }
            if (direction == EnumFacing.EAST || direction == EnumFacing.WEST) {
                if (entity.field_70161_v - pos.func_177952_p() < 0.45) {
                    vec3d = vec3d.func_72441_c(0.0, 0.0, 0.08);
                }
                else if (entity.field_70161_v - pos.func_177952_p() > 0.55) {
                    vec3d = vec3d.func_72441_c(0.0, 0.0, -0.08);
                }
            }
            entity.field_70159_w = vec3d.field_72450_a;
            if (vec3d.field_72448_b != 0.0) {
                entity.field_70181_x = vec3d.field_72448_b;
            }
            entity.field_70179_y = vec3d.field_72449_c;
        }
        catch (final Exception e) {
            System.out.println("Found error while trying to move " + entity.toString() + " at position " + pos.toString());
            e.printStackTrace();
        }
    }
    
    public static void handleConveyorMovement(final Entity entity, final EnumFacing direction, final BlockPos pos, final BlockConveyor.EnumType type, final List<Entity> filter) {
        if (filter.contains(entity)) {
            return;
        }
        handleConveyorMovement(entity, direction, pos, type);
    }
}
