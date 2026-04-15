// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.structure;

import net.minecraft.block.Block;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import com.zeitheron.hammercore.client.render.world.VirtualWorld;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.LinkedHashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import java.util.Map;

public class Structure
{
    protected final Map<Long, IBlockState> stateMap;
    protected final Map<Long, NBTTagCompound> tileMap;
    
    public Structure() {
        this.stateMap = new LinkedHashMap<Long, IBlockState>();
        this.tileMap = new LinkedHashMap<Long, NBTTagCompound>();
    }
    
    public void placeStateAt(final BlockPos pos, final IBlockState state) {
        this.stateMap.put(pos.func_177986_g(), state);
    }
    
    public void placeTileNBTAt(final BlockPos pos, final NBTTagCompound nbt) {
        this.tileMap.put(pos.func_177986_g(), nbt);
    }
    
    public IBlockState getStateAt(final BlockPos pos) {
        return this.stateMap.get(pos.func_177986_g());
    }
    
    public NBTTagCompound getTileNBTAt(final BlockPos pos) {
        return (this.tileMap.get(pos.func_177986_g()) != null) ? this.tileMap.get(pos.func_177986_g()).func_74737_b() : this.tileMap.get(pos.func_177986_g());
    }
    
    protected void build(final World world, final BlockPos at) {
        for (final Long l : this.stateMap.keySet().toArray(new Long[0])) {
            if (l != null) {
                final BlockPos pos = BlockPos.func_177969_a((long)l);
                final BlockPos tpos = at.func_177971_a((Vec3i)pos);
                if (world.func_175667_e(tpos)) {
                    NBTTagCompound nbt = this.tileMap.get(l);
                    final IBlockState state = this.getStateAt(pos);
                    world.func_175656_a(tpos, state);
                    if (!world.func_175667_e(tpos)) {
                        world.func_175726_f(tpos);
                    }
                    if (nbt != null) {
                        nbt = nbt.func_74737_b();
                        nbt.func_74768_a("x", tpos.func_177958_n());
                        nbt.func_74768_a("y", tpos.func_177956_o());
                        nbt.func_74768_a("z", tpos.func_177952_p());
                        final TileEntity tile = TileEntity.func_190200_a(world, nbt);
                        world.func_175690_a(at.func_177971_a((Vec3i)pos), tile);
                    }
                }
            }
        }
    }
    
    public void build(final VirtualWorld world, final BlockPos at) {
        for (final Long l : this.stateMap.keySet().toArray(new Long[0])) {
            if (l != null) {
                final BlockPos pos = BlockPos.func_177969_a((long)l);
                final BlockPos tpos = at.func_177971_a((Vec3i)pos);
                final IBlockState state = this.getStateAt(pos);
                world.setBlockState(tpos, state);
            }
        }
    }
    
    protected NBTTagCompound serialize() {
        final NBTTagCompound nbt = new NBTTagCompound();
        final NBTTagList list = new NBTTagList();
        for (final Long l : this.stateMap.keySet().toArray(new Long[0])) {
            final IBlockState state = this.stateMap.get(l);
            final NBTTagCompound tileData = this.tileMap.get(l);
            final NBTTagCompound nbt2 = new NBTTagCompound();
            nbt2.func_74772_a("Position", (long)l);
            nbt2.func_74778_a("Block", state.func_177230_c().getRegistryName().toString());
            nbt2.func_74768_a("Metadata", state.func_177230_c().func_176201_c(state));
            if (tileData != null) {
                nbt2.func_74782_a("TileData", (NBTBase)tileData);
            }
            list.func_74742_a((NBTBase)nbt2);
        }
        nbt.func_74782_a("Blocks", (NBTBase)list);
        return nbt;
    }
    
    protected void deserialize(final NBTTagCompound nbt) {
        final NBTTagList list = nbt.func_150295_c("Blocks", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            try {
                final NBTTagCompound nbt2 = list.func_150305_b(i);
                final long posLong = nbt2.func_74763_f("Position");
                final BlockPos pos = BlockPos.func_177969_a(posLong);
                final IBlockState state = Block.func_149684_b(nbt2.func_74779_i("Block")).func_176203_a(nbt2.func_74762_e("Metadata"));
                final NBTTagCompound tile = nbt2.func_74775_l("TileData");
                this.placeStateAt(pos, state);
                this.placeTileNBTAt(pos, tile);
            }
            catch (final Throwable t) {}
        }
    }
}
