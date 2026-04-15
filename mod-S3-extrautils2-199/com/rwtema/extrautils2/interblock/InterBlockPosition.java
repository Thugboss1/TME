// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.interblock;

import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;

public class InterBlockPosition
{
    @Nonnull
    final BlockPos lowerPos;
    @Nonnull
    final EnumFacing.Axis axis;
    
    public InterBlockPosition(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
        this.axis = side.func_176740_k();
        if (side.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) {
            this.lowerPos = pos;
        }
        else {
            this.lowerPos = pos.func_177972_a(side);
        }
    }
    
    public InterBlockPosition(@Nonnull final BlockPos a, @Nonnull final BlockPos b) {
        final int dx = a.func_177958_n() - b.func_177958_n();
        final int dy = a.func_177958_n() - b.func_177958_n();
        final int dz = a.func_177958_n() - b.func_177958_n();
        if (dx != 0) {
            this.axis = EnumFacing.Axis.X;
            if (dy != 0 || dz != 0) {
                throw new IllegalStateException();
            }
            if (dx == -1) {
                this.lowerPos = a;
            }
            else {
                if (dx != 1) {
                    throw new IllegalStateException();
                }
                this.lowerPos = b;
            }
        }
        else if (dy != 0) {
            if (dz != 0) {
                throw new IllegalStateException();
            }
            this.axis = EnumFacing.Axis.X;
            if (dy == -1) {
                this.lowerPos = a;
            }
            else {
                if (dy != 1) {
                    throw new IllegalStateException();
                }
                this.lowerPos = b;
            }
        }
        else {
            this.axis = EnumFacing.Axis.Z;
            if (dz == -1) {
                this.lowerPos = a;
            }
            else {
                if (dz != 1) {
                    throw new IllegalStateException();
                }
                this.lowerPos = b;
            }
        }
    }
    
    public InterBlockPosition(@Nonnull final BlockPos lowerPos, @Nonnull final EnumFacing.Axis axis) {
        this.lowerPos = lowerPos;
        this.axis = axis;
    }
    
    @Nonnull
    public BlockPos getLowerPos() {
        return this.lowerPos;
    }
    
    @Nonnull
    public BlockPos getUpperPos() {
        switch (this.axis) {
            case X: {
                return this.lowerPos.func_177982_a(1, 0, 0);
            }
            case Y: {
                return this.lowerPos.func_177982_a(0, 1, 0);
            }
            case Z: {
                return this.lowerPos.func_177982_a(0, 0, 1);
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
}
