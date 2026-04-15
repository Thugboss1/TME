// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.math;

import net.minecraft.block.Block;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockLog;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Random;

public class MathUtils
{
    public static final Random RAND;
    public static final float[] NORMALS_X;
    public static final float[] NORMALS_Y;
    public static final float[] NORMALS_Z;
    public static final int[] ROTATION_X;
    public static final int[] ROTATION_Y;
    private static final AxisAlignedBB[] FULL_BLOCK_AABB_ROTATED_BOXES;
    private static final int CACHED_SPIRAL_POINTS_SIZE = 81;
    private static ChunkPos[] CACHED_SPIRAL_POINTS;
    
    public static boolean isNumberBetween(final int num, final int num1, final int num2) {
        final int min = Math.min(num1, num2);
        final int max = Math.max(num1, num2);
        return num >= min && num <= max;
    }
    
    public static BlockLog.EnumAxis getAxis(final BlockPos pos1, final BlockPos pos2) {
        final int x = pos1.func_177958_n() - pos2.func_177958_n();
        final int y = pos1.func_177956_o() - pos2.func_177956_o();
        final int z = pos1.func_177952_p() - pos2.func_177952_p();
        if (x != 0 && y == 0 && z == 0) {
            return BlockLog.EnumAxis.X;
        }
        if (x == 0 && y != 0 && z == 0) {
            return BlockLog.EnumAxis.Y;
        }
        if (x == 0 && y == 0 && z != 0) {
            return BlockLog.EnumAxis.Z;
        }
        return BlockLog.EnumAxis.NONE;
    }
    
    public static boolean isPosBetween(final BlockPos pos, final BlockPos pos1, final BlockPos pos2) {
        final int posx = pos.func_177958_n();
        final int posy = pos.func_177956_o();
        final int posz = pos.func_177952_p();
        final int pos1x = pos1.func_177958_n();
        final int pos1y = pos1.func_177956_o();
        final int pos1z = pos1.func_177952_p();
        if (posx == pos1x && posy == pos1y && posz == pos1z) {
            return true;
        }
        final int pos2x = pos2.func_177958_n();
        final int pos2y = pos2.func_177956_o();
        final int pos2z = pos2.func_177952_p();
        if (posx == pos2x && posy == pos2y && posz == pos2z) {
            return true;
        }
        final int x = pos1x - pos2x;
        final int y = pos1y - pos2y;
        final int z = pos1z - pos2z;
        if (x != 0 && y == 0 && z == 0) {
            return posy == pos1y && posz == pos1z && isNumberBetween(posx, pos1x, pos2x);
        }
        if (x == 0 && y != 0 && z == 0) {
            return posx == pos1x && posz == pos1z && isNumberBetween(posy, pos1y, pos2y);
        }
        return x == 0 && y == 0 && z != 0 && posx == pos1x && posy == pos1y && isNumberBetween(posz, pos1z, pos2z);
    }
    
    @Nullable
    public static EnumFacing getFacing(final BlockPos pos1, final BlockPos pos2) {
        final int x = pos2.func_177958_n() - pos1.func_177958_n();
        final int y = pos2.func_177956_o() - pos1.func_177956_o();
        final int z = pos2.func_177952_p() - pos1.func_177952_p();
        if (x != 0 && y == 0 && z == 0) {
            return (x > 0) ? EnumFacing.EAST : EnumFacing.WEST;
        }
        if (x == 0 && y != 0 && z == 0) {
            return (y > 0) ? EnumFacing.UP : EnumFacing.DOWN;
        }
        if (x == 0 && y == 0 && z != 0) {
            return (z > 0) ? EnumFacing.SOUTH : EnumFacing.NORTH;
        }
        return null;
    }
    
    public static double sq(final double value) {
        return value * value;
    }
    
    public static double sqrt(final double value) {
        return (value == 0.0 || value == 1.0) ? value : Math.sqrt(value);
    }
    
    public static double sqrt2sq(final double x, final double y) {
        return sqrt(sq(x) + sq(y));
    }
    
    public static double sqrt3sq(final double x, final double y, final double z) {
        return sqrt(sq(x) + sq(y) + sq(z));
    }
    
    public static double distSq(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        return (x1 == x2 && y1 == y2 && z1 == z2) ? 0.0 : (sq(x2 - x1) + sq(y2 - y1) + sq(z2 - z1));
    }
    
    public static double dist(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        return sqrt(distSq(x1, y1, z1, x2, y2, z2));
    }
    
    public static double distSq(final double x1, final double y1, final double x2, final double y2) {
        return sq(x2 - x1) + sq(y2 - y1);
    }
    
    public static double dist(final double x1, final double y1, final double x2, final double y2) {
        return sqrt(distSq(x1, y1, x2, y2));
    }
    
    public static int chunk(final int i) {
        return i >> 4;
    }
    
    public static int chunk(final double d) {
        return chunk(MathHelper.func_76128_c(d));
    }
    
    public static boolean canParseInt(@Nullable final String string) {
        if (string == null || string.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(string);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static boolean canParseDouble(@Nullable final String string) {
        if (string == null || string.isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(string);
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static float lerp(final float min, final float max, final float value) {
        return min + (max - min) * value;
    }
    
    public static double lerp(final double min, final double max, final double value) {
        return min + (max - min) * value;
    }
    
    public static Vec3d lerp(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2, final double value) {
        return new Vec3d(lerp(x1, x2, value), lerp(y1, y2, value), lerp(z1, z2, value));
    }
    
    public static Vec3d lerp(final Vec3d v1, final Vec3d v2, final double value) {
        return lerp(v1.field_72450_a, v1.field_72448_b, v1.field_72449_c, v2.field_72450_a, v2.field_72448_b, v2.field_72449_c, value);
    }
    
    public static double map(final double min1, final double max1, final double min2, final double max2, final double value) {
        return lerp(min2, max2, (value - min1) / (max1 - min1));
    }
    
    public static double mod(double i, final double n) {
        i %= n;
        return (i < 0.0) ? (i + n) : i;
    }
    
    public static int mod(int i, final int n) {
        i %= n;
        return (i < 0) ? (i + n) : i;
    }
    
    @Nullable
    public static RayTraceResult rayTrace(final Entity entity, final double dist, final boolean useLiquids) {
        final Vec3d start = entity.func_174824_e(1.0f);
        final Vec3d look = entity.func_70040_Z();
        final Vec3d end = start.func_72441_c(look.field_72450_a * dist, look.field_72448_b * dist, look.field_72449_c * dist);
        return entity.field_70170_p.func_147447_a(start, end, useLiquids, !useLiquids, false);
    }
    
    @Nullable
    public static RayTraceResult rayTrace(final EntityPlayer player, final boolean useLiquids) {
        return rayTrace((Entity)player, player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e(), useLiquids);
    }
    
    @Nullable
    public static RayTraceResult collisionRayTrace(final BlockPos pos, final Vec3d start, final Vec3d end, final Iterable<AxisAlignedBB> boxes) {
        RayTraceResult result = null;
        double dist = Double.POSITIVE_INFINITY;
        int i = 0;
        for (final AxisAlignedBB aabb : boxes) {
            final RayTraceResult r = collisionRayTrace(pos, start, end, aabb, i, null);
            if (r != null) {
                final double d1 = r.field_72307_f.func_72436_e(start);
                if (d1 < dist) {
                    result = r;
                    dist = d1;
                }
            }
            ++i;
        }
        return result;
    }
    
    @Nullable
    public static RayTraceResult collisionRayTrace(final BlockPos pos, final Vec3d start, final Vec3d end, @Nullable final AxisAlignedBB box, final int subHit, @Nullable final Object hitInfo) {
        if (box == null) {
            return null;
        }
        RayTraceResult result = box.func_186670_a(pos).func_72327_a(start, end);
        if (result == null) {
            return null;
        }
        result = new RayTraceResult(RayTraceResult.Type.BLOCK, result.field_72307_f, result.field_178784_b, pos);
        result.subHit = subHit;
        result.hitInfo = hitInfo;
        return result;
    }
    
    @Nullable
    public static RayTraceResult collisionRayTrace(final BlockPos pos, final Vec3d start, final Vec3d end, final AxisAlignedBB box) {
        return collisionRayTrace(pos, start, end, box, -1, null);
    }
    
    public static AxisAlignedBB rotateAABB(AxisAlignedBB box, final EnumFacing facing) {
        switch (facing) {
            case DOWN: {
                return box;
            }
            case UP: {
                return new AxisAlignedBB(1.0 - box.field_72340_a, 1.0 - box.field_72338_b, 1.0 - box.field_72339_c, 1.0 - box.field_72336_d, 1.0 - box.field_72337_e, 1.0 - box.field_72334_f);
            }
            case NORTH: {
                return new AxisAlignedBB(box.field_72340_a, box.field_72339_c, box.field_72338_b, box.field_72336_d, box.field_72334_f, box.field_72337_e);
            }
            case SOUTH: {
                box = rotateAABB(box, EnumFacing.NORTH);
                return new AxisAlignedBB(1.0 - box.field_72340_a, box.field_72338_b, 1.0 - box.field_72339_c, 1.0 - box.field_72336_d, box.field_72337_e, 1.0 - box.field_72334_f);
            }
            case WEST: {
                return rotateCW(rotateAABB(box, EnumFacing.SOUTH));
            }
            case EAST: {
                return rotateCW(rotateAABB(box, EnumFacing.NORTH));
            }
            default: {
                return box;
            }
        }
    }
    
    public static AxisAlignedBB rotateCW(final AxisAlignedBB box) {
        return new AxisAlignedBB(1.0 - box.field_72339_c, box.field_72338_b, box.field_72340_a, 1.0 - box.field_72334_f, box.field_72337_e, box.field_72336_d);
    }
    
    public static AxisAlignedBB[] getRotatedBoxes(final AxisAlignedBB box) {
        if (box.equals((Object)Block.field_185505_j)) {
            return MathUtils.FULL_BLOCK_AABB_ROTATED_BOXES;
        }
        final AxisAlignedBB[] boxes = new AxisAlignedBB[6];
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            boxes[f.ordinal()] = rotateAABB(box, f);
        }
        return boxes;
    }
    
    public static boolean intersects(final int ax1, final int ay1, final int ax2, final int ay2, final int bx1, final int by1, final int bx2, final int by2) {
        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }
    
    public static boolean intersects(final double ax1, final double ay1, final double ax2, final double ay2, final double bx1, final double by1, final double bx2, final double by2) {
        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }
    
    public static ChunkPos getSpiralPoint(int index) {
        if (index < 0) {
            index = 0;
        }
        if (index < 81) {
            if (MathUtils.CACHED_SPIRAL_POINTS == null) {
                MathUtils.CACHED_SPIRAL_POINTS = new ChunkPos[81];
                for (int i = 0; i < 81; ++i) {
                    MathUtils.CACHED_SPIRAL_POINTS[i] = getSpiralPoint0(i);
                }
            }
            return MathUtils.CACHED_SPIRAL_POINTS[index];
        }
        return getSpiralPoint0(index);
    }
    
    public static ChunkPos getSpiralPoint0(final int index) {
        int x = 0;
        int z = 0;
        int p = 1;
        int ringIndex = 0;
        final double sqrtceil = Math.ceil(Math.sqrt(index));
        final int s = (int)(sqrtceil + (sqrtceil % 2.0 + 1.0) % 2.0);
        if (s > 1) {
            ringIndex = index - (s - 2) * (s - 2);
            p = s * s - (s - 2) * (s - 2);
        }
        final int ri = (ringIndex + s / 2) % p;
        if (s > 1) {
            x = ((ri < p / 4) ? ri : ((ri <= p / 4 * 2 - 1) ? (p / 4) : ((ri <= p / 4 * 3) ? (p / 4 * 3 - ri) : 0)));
        }
        if (s > 1) {
            z = ((ri < p / 4) ? 0 : ((ri <= p / 4 * 2 - 1) ? (ri - p / 4) : ((ri <= p / 4 * 3) ? (p / 4) : (p - ri))));
        }
        return new ChunkPos(x - s / 2, z - s / 2);
    }
    
    static {
        RAND = new Random();
        NORMALS_X = new float[] { 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f };
        NORMALS_Y = new float[] { -1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f };
        NORMALS_Z = new float[] { 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f };
        ROTATION_X = new int[] { 90, 270, 0, 0, 0, 0 };
        ROTATION_Y = new int[] { 0, 0, 180, 0, 90, 270 };
        FULL_BLOCK_AABB_ROTATED_BOXES = new AxisAlignedBB[] { Block.field_185505_j, Block.field_185505_j, Block.field_185505_j, Block.field_185505_j, Block.field_185505_j, Block.field_185505_j };
        MathUtils.CACHED_SPIRAL_POINTS = null;
    }
}
