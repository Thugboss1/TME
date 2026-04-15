// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import gnu.trove.map.hash.TLongObjectHashMap;
import net.minecraft.util.math.BlockPos;

public class PositionPool
{
    public static final BlockPos MID_HEIGHT;
    TLongObjectHashMap<BlockPos> pool;
    int numDuplicateLookups;
    
    public PositionPool() {
        this.pool = (TLongObjectHashMap<BlockPos>)new TLongObjectHashMap();
    }
    
    public BlockPos getPos(final int x, final int y, final int z) {
        final long key = 128L + y | z + 33554432L << 9 | x + 33554432L << 37;
        BlockPos blockPos = (BlockPos)this.pool.get(key);
        if (blockPos != null) {
            ++this.numDuplicateLookups;
            return blockPos;
        }
        blockPos = new BlockPos(x, y, z);
        this.pool.put(key, (Object)blockPos);
        return blockPos;
    }
    
    public BlockPos add(final BlockPos input, final int x, final int y, final int z) {
        return (x == 0 && y == 0 && z == 0) ? input : this.getPos(input.func_177958_n() + x, input.func_177956_o() + y, input.func_177952_p() + z);
    }
    
    public BlockPos add(final BlockPos input, final Vec3i vec) {
        return (vec.func_177958_n() == 0 && vec.func_177956_o() == 0 && vec.func_177952_p() == 0) ? input : this.getPos(input.func_177958_n() + vec.func_177958_n(), input.func_177956_o() + vec.func_177956_o(), input.func_177952_p() + vec.func_177952_p());
    }
    
    public BlockPos subtract(final BlockPos input, final Vec3i vec) {
        return (vec.func_177958_n() == 0 && vec.func_177956_o() == 0 && vec.func_177952_p() == 0) ? input : this.getPos(input.func_177958_n() - vec.func_177958_n(), input.func_177956_o() - vec.func_177956_o(), input.func_177952_p() - vec.func_177952_p());
    }
    
    public BlockPos subtract(final BlockPos input, final int x, final int y, final int z) {
        return (x == 0 && y == 0 && z == 0) ? input : this.getPos(input.func_177958_n() - x, input.func_177956_o() - y, input.func_177952_p() - z);
    }
    
    public BlockPos offset(final BlockPos input, final EnumFacing facing) {
        return this.getPos(input.func_177958_n() + facing.func_82601_c(), input.func_177956_o() + facing.func_96559_d(), input.func_177952_p() + facing.func_82599_e());
    }
    
    public BlockPos offset(final BlockPos input, final EnumFacing facing, final int n) {
        return (n == 0) ? input : this.getPos(input.func_177958_n() + facing.func_82601_c() * n, input.func_177956_o() + facing.func_96559_d() * n, input.func_177952_p() + facing.func_82599_e() * n);
    }
    
    public BlockPos intern(final BlockPos pos) {
        return this.getPos(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public void clear() {
        this.pool.clear();
        this.numDuplicateLookups = 0;
    }
    
    public int size() {
        return this.pool.size();
    }
    
    public int getNumDuplicateLookups() {
        return this.numDuplicateLookups;
    }
    
    static {
        MID_HEIGHT = new BlockPos(0, 128, 0);
    }
}
