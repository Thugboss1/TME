// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import java.beans.ConstructorProperties;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class BlockLocation
{
    private final BlockPos pos;
    
    public BlockLocation(final int x, final int y, final int z) {
        this(new BlockPos(x, y, z));
    }
    
    public BlockLocation add(final int x, final int y, final int z) {
        return new BlockLocation(this.pos.func_177982_a(x, y, z));
    }
    
    public BlockLocation add(final BlockLocation loc) {
        return this.add(loc.pos.func_177958_n(), loc.pos.func_177956_o(), loc.pos.func_177952_p());
    }
    
    public BlockLocation subtract(final int x, final int y, final int z) {
        return this.add(-x, -y, -z);
    }
    
    public BlockLocation subtract(final BlockLocation loc) {
        return this.subtract(loc.pos.func_177958_n(), loc.pos.func_177956_o(), loc.pos.func_177952_p());
    }
    
    public Block getBlock(final World world) {
        return world.func_180495_p(this.pos).func_177230_c();
    }
    
    public IBlockState getBlockState(final World world) {
        return world.func_180495_p(this.pos);
    }
    
    public int getMeta(final World world) {
        final IBlockState state = this.getBlockState(world);
        return state.func_177230_c().func_176201_c(state);
    }
    
    public TileEntity getTileEntity(final World world) {
        return world.func_175625_s(this.pos);
    }
    
    public BlockLocation setBlock(final World world, final IBlockState block) {
        world.func_175656_a(this.pos, block);
        return this;
    }
    
    public BlockLocation rotate(final double cos, final double sin) {
        return new BlockLocation((int)Math.round(this.pos.func_177958_n() * cos + this.pos.func_177952_p() * sin), this.pos.func_177956_o(), (int)Math.round(-this.pos.func_177958_n() * sin + this.pos.func_177952_p() * cos));
    }
    
    public int getX() {
        return this.pos.func_177958_n();
    }
    
    public int getY() {
        return this.pos.func_177956_o();
    }
    
    public int getZ() {
        return this.pos.func_177952_p();
    }
    
    public BlockLocation clone() {
        return new BlockLocation(this.pos);
    }
    
    public static BlockLocation fromTileEntity(final TileEntity te) {
        final BlockPos pos = te.func_174877_v();
        return new BlockLocation(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    @ConstructorProperties({ "pos" })
    public BlockLocation(final BlockPos pos) {
        this.pos = pos;
    }
    
    public BlockPos getPos() {
        return this.pos;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BlockLocation)) {
            return false;
        }
        final BlockLocation other = (BlockLocation)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$pos = this.getPos();
        final Object other$pos = other.getPos();
        if (this$pos == null) {
            if (other$pos == null) {
                return true;
            }
        }
        else if (this$pos.equals(other$pos)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof BlockLocation;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $pos = this.getPos();
        result = result * 59 + (($pos == null) ? 43 : $pos.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "BlockLocation(pos=" + this.getPos() + ")";
    }
}
