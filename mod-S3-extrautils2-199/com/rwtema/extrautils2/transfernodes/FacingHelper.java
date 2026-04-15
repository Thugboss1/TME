// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import java.util.Iterator;
import java.util.function.Function;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.Vec3i;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import net.minecraft.entity.EntityLivingBase;
import java.util.Random;
import java.util.List;
import java.util.function.ToDoubleFunction;
import net.minecraft.util.math.BlockPos;
import java.util.function.ToIntFunction;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.function.BiFunction;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;

public class FacingHelper
{
    public static final EnumMap<EnumFacing, EnumSet<EnumFacing>> orthogonal;
    public static final EnumMap<EnumFacing, BiFunction<AxisAlignedBB, Double, AxisAlignedBB>> aabbsetters;
    public static final EnumMap<EnumFacing, ToIntFunction<BlockPos>> blockFaceGetters;
    public static final EnumMap<EnumFacing.Axis, ToIntFunction<BlockPos>> blockPosGetters;
    public static final EnumMap<EnumFacing, ToDoubleFunction<AxisAlignedBB>> aabbGetters;
    public static final EnumMap<EnumFacing, List<EnumFacing>> lists;
    public static final EnumMap<EnumFacing, EnumSet<EnumFacing>> nonEqual;
    public static final EnumMap<EnumFacing, EnumSet<EnumFacing>> horizontalOrthogonal;
    public static final EnumFacing[] facingPlusNull;
    private static final Random r;
    private static final EnumFacing[] facingValues;
    public static EnumFacing[][] randOrders;
    
    public static Iterable<EnumFacing> getRandomFaceOrder() {
        return new FaceIterRandom();
    }
    
    public static EnumFacing getDirectionFromEntityLiving(final BlockPos pos, final EntityLivingBase placer) {
        if (Math.abs(placer.field_70165_t - (pos.func_177958_n() + 0.5f)) < 2.0 && Math.abs(placer.field_70161_v - (pos.func_177952_p() + 0.5f)) < 2.0) {
            final double d0 = placer.field_70163_u + placer.func_70047_e();
            if (d0 - pos.func_177956_o() > 2.0) {
                return EnumFacing.UP;
            }
            if (pos.func_177956_o() - d0 > 0.0) {
                return EnumFacing.DOWN;
            }
        }
        return placer.func_174811_aO().func_176734_d();
    }
    
    static {
        orthogonal = CollectionHelper.populateEnumMultiMap(EnumFacing.class, (facing, facing2) -> facing.func_176740_k() != facing2.func_176740_k());
        aabbsetters = new EnumMap<EnumFacing, BiFunction<AxisAlignedBB, Double, AxisAlignedBB>>((Map<EnumFacing, ? extends BiFunction<AxisAlignedBB, Double, AxisAlignedBB>>)ImmutableMap.builder().put((Object)EnumFacing.DOWN, (b, t) -> new AxisAlignedBB(b.field_72340_a, (double)t, b.field_72339_c, b.field_72336_d, b.field_72337_e, b.field_72334_f)).put((Object)EnumFacing.UP, (b, t) -> new AxisAlignedBB(b.field_72340_a, b.field_72338_b, b.field_72339_c, b.field_72336_d, (double)t, b.field_72334_f)).put((Object)EnumFacing.NORTH, (b, t) -> new AxisAlignedBB(b.field_72340_a, b.field_72338_b, (double)t, b.field_72336_d, b.field_72337_e, b.field_72334_f)).put((Object)EnumFacing.SOUTH, (b, t) -> new AxisAlignedBB(b.field_72340_a, b.field_72338_b, b.field_72339_c, b.field_72336_d, b.field_72337_e, (double)t)).put((Object)EnumFacing.WEST, (b, t) -> new AxisAlignedBB((double)t, b.field_72338_b, b.field_72339_c, b.field_72336_d, b.field_72337_e, b.field_72334_f)).put((Object)EnumFacing.EAST, (b, t) -> new AxisAlignedBB(b.field_72340_a, b.field_72338_b, b.field_72339_c, (double)t, b.field_72337_e, b.field_72334_f)).build());
        blockFaceGetters = new EnumMap<EnumFacing, ToIntFunction<BlockPos>>((Map<EnumFacing, ? extends ToIntFunction<BlockPos>>)ImmutableMap.builder().put((Object)EnumFacing.DOWN, (Object)Vec3i::func_177956_o).put((Object)EnumFacing.UP, t -> t.func_177956_o() + 1).put((Object)EnumFacing.NORTH, (Object)Vec3i::func_177952_p).put((Object)EnumFacing.SOUTH, t -> t.func_177952_p() + 1).put((Object)EnumFacing.WEST, (Object)Vec3i::func_177958_n).put((Object)EnumFacing.EAST, t -> t.func_177958_n() + 1).build());
        blockPosGetters = new EnumMap<EnumFacing.Axis, ToIntFunction<BlockPos>>((Map<EnumFacing.Axis, ? extends ToIntFunction<BlockPos>>)ImmutableMap.builder().put((Object)EnumFacing.Axis.Y, (Object)Vec3i::func_177956_o).put((Object)EnumFacing.Axis.X, (Object)Vec3i::func_177958_n).put((Object)EnumFacing.Axis.Z, (Object)Vec3i::func_177952_p).build());
        aabbGetters = new EnumMap<EnumFacing, ToDoubleFunction<AxisAlignedBB>>((Map<EnumFacing, ? extends ToDoubleFunction<AxisAlignedBB>>)ImmutableMap.builder().put((Object)EnumFacing.DOWN, t -> t.field_72338_b).put((Object)EnumFacing.UP, t -> t.field_72337_e).put((Object)EnumFacing.NORTH, t -> t.field_72339_c).put((Object)EnumFacing.SOUTH, t -> t.field_72334_f).put((Object)EnumFacing.WEST, t -> t.field_72340_a).put((Object)EnumFacing.EAST, t -> t.field_72336_d).build());
        lists = CollectionHelper.populateEnumMap(EnumFacing.class, (Function<EnumFacing, List<EnumFacing>>)ImmutableList::of);
        nonEqual = CollectionHelper.populateEnumMultiMap(EnumFacing.class, (facing, facing2) -> facing != facing2);
        horizontalOrthogonal = CollectionHelper.populateEnumMultiMap(EnumFacing.class, (facing, facing2) -> facing.func_176740_k() != facing2.func_176740_k() && facing2.func_176740_k() != EnumFacing.Axis.Y);
        facingPlusNull = new EnumFacing[] { null, EnumFacing.DOWN, EnumFacing.UP, EnumFacing.WEST, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.NORTH };
        r = new Random();
        facingValues = EnumFacing.values();
        final EnumFacing[] base = EnumFacing.values();
        FacingHelper.randOrders = new EnumFacing[12][6];
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 6; ++j) {
                final int k = (i + j) % 6;
                FacingHelper.randOrders[i * 2][j] = base[k];
                FacingHelper.randOrders[i * 2 + 1][j] = base[5 - k];
            }
        }
    }
    
    private static class FaceIterRandom implements Iterable<EnumFacing>, Iterator<EnumFacing>
    {
        byte[] b;
        byte i;
        
        private FaceIterRandom() {
            this.b = new byte[] { 0, 1, 2, 3, 4, 5 };
            this.i = 0;
        }
        
        @Override
        public Iterator<EnumFacing> iterator() {
            this.i = 0;
            return this;
        }
        
        @Override
        public boolean hasNext() {
            return this.i < 6;
        }
        
        @Override
        public EnumFacing next() {
            if (this.i == 5) {
                ++this.i;
                return FacingHelper.facingValues[this.b[5]];
            }
            final int k = this.i + FacingHelper.r.nextInt(6 - this.i);
            if (k == this.i) {
                ++this.i;
                return FacingHelper.facingValues[this.b[k]];
            }
            final byte t = this.b[k];
            this.b[k] = this.b[this.i];
            this.b[this.i] = t;
            ++this.i;
            return FacingHelper.facingValues[t];
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
