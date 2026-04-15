// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;

public abstract class LazySideMask
{
    byte calc;
    byte result;
    
    public boolean get(final TileEntity parent, final EnumFacing side) {
        return this.get(side.ordinal(), parent);
    }
    
    public boolean isEmpty(final TileEntity parent) {
        if (this.calc != 63) {
            for (int i = 0; i < 6; ++i) {
                this.get(i, parent);
            }
        }
        return this.result == 0;
    }
    
    protected boolean get(final int bitIndex, final TileEntity parent) {
        final int mask = 1 << bitIndex;
        if ((this.calc & mask) == 0x0) {
            this.calc |= (byte)mask;
            if (this.test(bitIndex, parent)) {
                this.result |= (byte)mask;
            }
            else {
                this.result &= (byte)~mask;
            }
        }
        return (this.result & mask) != 0x0;
    }
    
    protected boolean test(final int bitIndex, final TileEntity tile) {
        final World world = tile.func_145831_w();
        final BlockPos pos = tile.func_174877_v();
        final EnumFacing facing = EnumFacing.values()[bitIndex];
        final BlockPos offset = pos.func_177972_a(facing);
        final TileEntity tileEntity = world.func_175625_s(offset);
        return this.test(tileEntity, world, offset, facing.func_176734_d(), tile, bitIndex);
    }
    
    protected abstract boolean test(@Nullable final TileEntity p0, final World p1, final BlockPos p2, final EnumFacing p3, final TileEntity p4, final int p5);
    
    public void invalidateAll() {
        this.calc = 0;
    }
    
    public void invalidate(final int bitIndex) {
        this.calc &= (byte)(1 << bitIndex);
    }
    
    public abstract static class HasCap extends LazySideMask
    {
        @Override
        protected boolean test(final TileEntity tileEntity, final World world, final BlockPos offset, final EnumFacing opposite, final TileEntity tile, final int bitIndex) {
            return tileEntity != null && tileEntity.hasCapability((Capability)this.getCapability(), opposite);
        }
        
        protected abstract Capability<?> getCapability();
        
        public static class Energy extends HasCap
        {
            @Override
            protected Capability<?> getCapability() {
                return (Capability<?>)CapabilityEnergy.ENERGY;
            }
        }
    }
}
