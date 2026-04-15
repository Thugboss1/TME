// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.biome.Biome;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class IBlockAccessFake implements IBlockAccess
{
    public IBlockAccess parent;
    public BlockPos pos;
    public IBlockState fakeState;
    
    public void set(final IBlockAccess world, final BlockPos pos, final IBlockState fakeState) {
        this.parent = world;
        this.pos = pos;
        this.fakeState = fakeState;
    }
    
    public TileEntity func_175625_s(final BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return null;
        }
        return this.parent.func_175625_s(pos);
    }
    
    public int func_175626_b(final BlockPos pos, final int lightValue) {
        return this.parent.func_175626_b(pos, lightValue);
    }
    
    public IBlockState func_180495_p(final BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return this.fakeState;
        }
        return this.parent.func_180495_p(pos);
    }
    
    public boolean func_175623_d(final BlockPos pos) {
        if (pos.equals((Object)this.pos)) {
            return this.fakeState.func_177230_c().isAir(this.fakeState, (IBlockAccess)this, pos);
        }
        return this.parent.func_175623_d(pos);
    }
    
    public Biome func_180494_b(final BlockPos pos) {
        return this.parent.func_180494_b(pos);
    }
    
    public int func_175627_a(final BlockPos pos, final EnumFacing direction) {
        return this.parent.func_175627_a(pos, direction);
    }
    
    public WorldType func_175624_G() {
        return this.parent.func_175624_G();
    }
    
    public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _default) {
        if (pos.equals((Object)this.pos)) {
            return this.fakeState.isSideSolid((IBlockAccess)this, pos, side);
        }
        return this.parent.isSideSolid(pos, side, _default);
    }
}
