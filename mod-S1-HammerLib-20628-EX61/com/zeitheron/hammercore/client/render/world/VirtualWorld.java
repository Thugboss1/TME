// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.world;

import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Biomes;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import javax.vecmath.Vector3f;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.utils.XYZMap;
import net.minecraft.world.IBlockAccess;

public class VirtualWorld implements IBlockAccess
{
    public XYZMap<TileEntity> tiles;
    public XYZMap<IBlockState> states;
    public XYZMap<Biome> biomes;
    public XYZMap<Integer> colors;
    private final Vector3f minPos;
    private final Vector3f maxPos;
    Object render;
    
    public VirtualWorld() {
        this.tiles = new XYZMap<TileEntity>();
        this.states = new XYZMap<IBlockState>();
        this.biomes = new XYZMap<Biome>();
        this.colors = new XYZMap<Integer>();
        this.minPos = new Vector3f(2.14748365E9f, 2.14748365E9f, 2.14748365E9f);
        this.maxPos = new Vector3f(-2.14748365E9f, -2.14748365E9f, -2.14748365E9f);
    }
    
    public BlockPos[] getAllPlacedStatePositions() {
        return this.states.toKeyArray();
    }
    
    public TileEntity func_175625_s(final BlockPos pos) {
        return this.tiles.getOnPos(pos);
    }
    
    public void setTileEntity(final BlockPos pos, final TileEntity tile) {
        this.tiles.setOnPos(pos, tile);
        this.indexPos(pos);
    }
    
    @SideOnly(Side.CLIENT)
    public int func_175626_b(final BlockPos pos, final int light) {
        Integer actual = this.colors.getOnPos(pos);
        if (actual == null) {
            this.colors.setOnPos(pos, actual = 15728880);
        }
        return actual;
    }
    
    public void setCombinedLight(final BlockPos pos, final int light) {
        this.colors.setOnPos(pos, light);
    }
    
    public IBlockState func_180495_p(final BlockPos pos) {
        IBlockState actual = this.states.getOnPos(pos);
        if (actual == null) {
            this.states.setOnPos(pos, actual = Blocks.field_150350_a.func_176223_P());
        }
        return actual;
    }
    
    public void setBlockState(final BlockPos pos, final IBlockState state) {
        this.states.setOnPos(pos, state);
        if (state.func_177230_c() != Blocks.field_150350_a) {
            this.indexPos(pos);
        }
        if (state.func_177230_c().hasTileEntity(state)) {
            this.setTileEntity(pos, state.func_177230_c().createTileEntity((World)null, state));
        }
    }
    
    public boolean func_175623_d(final BlockPos pos) {
        return this.func_180495_p(pos).func_177230_c() == Blocks.field_150350_a;
    }
    
    public Biome func_180494_b(BlockPos pos) {
        pos = new BlockPos(pos.func_177958_n(), 0, pos.func_177952_p());
        Biome actual = this.biomes.getOnPos(pos);
        if (actual == null) {
            this.biomes.setOnPos(pos, actual = Biomes.field_76772_c);
        }
        return actual;
    }
    
    public void setBiome(final BlockPos pos, final Biome biome) {
        this.biomes.setOnPos(new BlockPos(pos.func_177958_n(), 0, pos.func_177952_p()), biome);
    }
    
    public int func_175627_a(final BlockPos pos, final EnumFacing direction) {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public WorldType func_175624_G() {
        return WorldType.field_77137_b;
    }
    
    public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _unknown) {
        return this.func_180495_p(pos).isSideSolid((IBlockAccess)this, pos, side);
    }
    
    private void indexPos(final BlockPos pos) {
        this.minPos.setX(Math.min(this.minPos.getX(), (float)pos.func_177958_n()));
        this.minPos.setY(Math.min(this.minPos.getY(), (float)pos.func_177956_o()));
        this.minPos.setZ(Math.min(this.minPos.getZ(), (float)pos.func_177952_p()));
        this.maxPos.setX(Math.max(this.maxPos.getX(), (float)pos.func_177958_n()));
        this.maxPos.setY(Math.max(this.maxPos.getY(), (float)pos.func_177956_o()));
        this.maxPos.setZ(Math.max(this.maxPos.getZ(), (float)pos.func_177952_p()));
    }
    
    public void clear() {
        this.biomes.clear();
        this.colors.clear();
        this.states.clear();
        this.tiles.clear();
        this.minPos.set(2.14748365E9f, 2.14748365E9f, 2.14748365E9f);
        this.maxPos.set(-2.14748365E9f, -2.14748365E9f, -2.14748365E9f);
    }
    
    public Vector3f getSize() {
        final Vector3f result = new Vector3f();
        result.setX(this.maxPos.getX() - this.minPos.getX() + 1.0f);
        result.setY(this.maxPos.getY() - this.minPos.getY() + 1.0f);
        result.setZ(this.maxPos.getZ() - this.minPos.getZ() + 1.0f);
        return result;
    }
    
    public Vector3f getMinPos() {
        return this.minPos;
    }
    
    public Vector3f getMaxPos() {
        return this.maxPos;
    }
    
    @SideOnly(Side.CLIENT)
    public VirtualWorldRender getRender() {
        VirtualWorldRender vwr = WorldUtil.cast(this.render, VirtualWorldRender.class);
        if (vwr == null) {
            vwr = (VirtualWorldRender)(this.render = new VirtualWorldRender(this));
        }
        return vwr;
    }
}
