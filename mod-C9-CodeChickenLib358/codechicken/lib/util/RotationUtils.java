// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.util.math.BlockPos;
import codechicken.lib.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLivingBase;

public class RotationUtils
{
    public static EnumFacing getPlacedRotationHorizontal(final EntityLivingBase entity) {
        final int facing = MathHelper.floor(entity.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        return entityRotationToSide(facing).func_176734_d();
    }
    
    public static EnumFacing getPlacedRotation(final BlockPos pos, final EntityLivingBase entity) {
        final int entityRotation = (int)Math.floor(entity.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        if (Math.abs(entity.field_70165_t - pos.func_177958_n()) < 2.0 && Math.abs(entity.field_70161_v - pos.func_177952_p()) < 2.0) {
            final double eyeDistance = entity.field_70163_u + 1.82 - pos.func_177956_o();
            if (eyeDistance > 2.0) {
                return EnumFacing.DOWN;
            }
            if (eyeDistance < 0.0) {
                return EnumFacing.UP;
            }
        }
        return entityRotationToSide(entityRotation);
    }
    
    public static EnumFacing getPlacedRotation(final BlockPos pos, final EntityLivingBase entity, final boolean onlyHorizon) {
        if (onlyHorizon) {
            return getPlacedRotationHorizontal(entity);
        }
        return getPlacedRotation(pos, entity);
    }
    
    public static EnumFacing rotateCounterClockwise(final EnumFacing facing) {
        switch (facing) {
            case NORTH: {
                return EnumFacing.WEST;
            }
            case EAST: {
                return EnumFacing.NORTH;
            }
            case SOUTH: {
                return EnumFacing.EAST;
            }
            case WEST: {
                return EnumFacing.SOUTH;
            }
            default: {
                throw new IllegalStateException("Unable to get CCW facing of " + facing);
            }
        }
    }
    
    public static EnumFacing rotateClockwise(final EnumFacing facing) {
        switch (facing) {
            case NORTH: {
                return EnumFacing.EAST;
            }
            case EAST: {
                return EnumFacing.SOUTH;
            }
            case SOUTH: {
                return EnumFacing.WEST;
            }
            case WEST: {
                return EnumFacing.NORTH;
            }
            default: {
                throw new IllegalStateException("Unable to get CW facing of " + facing);
            }
        }
    }
    
    public static EnumFacing rotateForward(final EnumFacing facing) {
        switch (facing) {
            case NORTH: {
                return EnumFacing.DOWN;
            }
            case DOWN: {
                return EnumFacing.UP;
            }
            case UP: {
                return EnumFacing.WEST;
            }
            case WEST: {
                return EnumFacing.EAST;
            }
            case EAST: {
                return EnumFacing.SOUTH;
            }
            case SOUTH: {
                return EnumFacing.NORTH;
            }
            default: {
                return EnumFacing.NORTH;
            }
        }
    }
    
    public static EnumFacing rotateBackwards(final EnumFacing facing) {
        switch (facing) {
            case NORTH: {
                return EnumFacing.SOUTH;
            }
            case SOUTH: {
                return EnumFacing.EAST;
            }
            case EAST: {
                return EnumFacing.WEST;
            }
            case WEST: {
                return EnumFacing.UP;
            }
            case UP: {
                return EnumFacing.DOWN;
            }
            case DOWN: {
                return EnumFacing.NORTH;
            }
            default: {
                return EnumFacing.NORTH;
            }
        }
    }
    
    public static EnumFacing entityRotationToSide(final int rotation) {
        switch (rotation) {
            case 0: {
                return EnumFacing.SOUTH;
            }
            case 1: {
                return EnumFacing.WEST;
            }
            case 2: {
                return EnumFacing.NORTH;
            }
            default: {
                return EnumFacing.EAST;
            }
        }
    }
}
