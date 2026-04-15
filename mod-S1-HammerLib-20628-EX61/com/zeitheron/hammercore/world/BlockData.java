// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world;

import net.minecraft.nbt.JsonToNBT;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.io.Serializable;

public class BlockData implements Serializable
{
    private final int dimId;
    private final long pos;
    private final String registryName;
    private final int meta;
    private final String nbt;
    private transient BlockPos posBP;
    private final int marker;
    
    public BlockData(final World world, final BlockPos pos, final IBlockState state) {
        this(world, pos, state, null);
    }
    
    public BlockData(final World world, final BlockPos pos, final IBlockState state, @Nullable final TileEntity tile) {
        this.marker = 3;
        this.pos = pos.func_177986_g();
        this.dimId = world.field_73011_w.getDimension();
        this.registryName = state.func_177230_c().getRegistryName().toString();
        this.meta = state.func_177230_c().func_176201_c(state);
        this.posBP = pos;
        if (tile != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            tile.func_189515_b(nbt);
            this.nbt = nbt.toString();
        }
        else {
            this.nbt = null;
        }
    }
    
    public BlockData(final World world, final BlockPos pos, final IBlockState state, final int marker) {
        this(world, pos, state, marker, null);
    }
    
    public BlockData(final World world, final BlockPos pos, final IBlockState state, final int marker, @Nullable final TileEntity tile) {
        this.marker = marker;
        this.pos = pos.func_177986_g();
        this.dimId = world.field_73011_w.getDimension();
        this.registryName = state.func_177230_c().getRegistryName().toString();
        this.meta = state.func_177230_c().func_176201_c(state);
        this.posBP = pos;
        if (tile != null) {
            final NBTTagCompound nbt = new NBTTagCompound();
            tile.func_189515_b(nbt);
            this.nbt = nbt.toString();
        }
        else {
            this.nbt = null;
        }
    }
    
    public void place(final World world) {
        final BlockPos pos = (this.posBP != null) ? this.posBP : (this.posBP = BlockPos.func_177969_a(this.pos));
        final IBlockState state = ((Block)GameRegistry.findRegistry((Class)Block.class).getValue(new ResourceLocation(this.registryName))).func_176203_a(this.meta);
        TileEntity tile = null;
        try {
            tile = TileEntity.func_190200_a(world, JsonToNBT.func_180713_a(this.nbt));
        }
        catch (final Exception ex) {}
        world.func_180501_a(pos, state, 3);
        if (tile != null) {
            world.func_175690_a(pos, tile);
        }
    }
    
    public boolean canBePlaced(final World world) {
        final BlockPos pos = (this.posBP != null) ? this.posBP : (this.posBP = BlockPos.func_177969_a(this.pos));
        return world.func_72863_F().func_191062_e(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
    }
}
