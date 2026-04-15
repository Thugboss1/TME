// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.miner;

import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.api.Coord4D;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.BlockLiquid;
import mekanism.common.tile.TileEntityBoundingBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import java.util.HashMap;
import mekanism.api.util.BlockInfo;
import java.util.BitSet;
import mekanism.api.Chunk3D;
import java.util.Map;
import mekanism.common.tile.TileEntityDigitalMiner;

public class ThreadMinerSearch extends Thread
{
    private TileEntityDigitalMiner tileEntity;
    public State state;
    private Map<Chunk3D, BitSet> oresToMine;
    private Map<Integer, MinerFilter> replaceMap;
    private Map<BlockInfo, MinerFilter> acceptedItems;
    public int found;
    
    public ThreadMinerSearch(final TileEntityDigitalMiner tile) {
        this.state = State.IDLE;
        this.oresToMine = new HashMap<Chunk3D, BitSet>();
        this.replaceMap = new HashMap<Integer, MinerFilter>();
        this.acceptedItems = new HashMap<BlockInfo, MinerFilter>();
        this.found = 0;
        this.tileEntity = tile;
    }
    
    @Override
    public void run() {
        this.state = State.SEARCHING;
        if (!this.tileEntity.inverse && this.tileEntity.filters.isEmpty()) {
            this.state = State.FINISHED;
            return;
        }
        final Coord4D coord = this.tileEntity.getStartingCoord();
        final int diameter = this.tileEntity.getDiameter();
        final int size = this.tileEntity.getTotalSize();
        final BlockInfo info = new BlockInfo(null, 0);
        final BlockPos minerPos = this.tileEntity.func_174877_v();
        final World world = this.tileEntity.func_145831_w();
        for (int i = 0; i < size; ++i) {
            if (this.tileEntity.func_145837_r()) {
                return;
            }
            final int x = coord.x + i % diameter;
            final int z = coord.z + i / diameter % diameter;
            final int y = coord.y + i / diameter / diameter;
            if (minerPos.func_177958_n() != x || minerPos.func_177956_o() != y || minerPos.func_177952_p() != z) {
                final BlockPos testPos = new BlockPos(x, y, z);
                if (world.func_175667_e(testPos)) {
                    if (!(world.func_175625_s(testPos) instanceof TileEntityBoundingBlock)) {
                        final IBlockState state = world.func_180495_p(testPos);
                        info.block = state.func_177230_c();
                        info.meta = state.func_177230_c().func_176201_c(state);
                        if (info.block != null && !(info.block instanceof BlockLiquid) && !(info.block instanceof IFluidBlock)) {
                            if (!info.block.isAir(state, (IBlockAccess)world, testPos)) {
                                if (state.func_185887_b(world, testPos) >= 0.0f) {
                                    MinerFilter filterFound = null;
                                    if (this.acceptedItems.containsKey(info)) {
                                        filterFound = this.acceptedItems.get(info);
                                    }
                                    else {
                                        final ItemStack stack = new ItemStack(info.block, 1, info.meta);
                                        if (this.tileEntity.isReplaceStack(stack)) {
                                            continue;
                                        }
                                        for (final MinerFilter filter : this.tileEntity.filters) {
                                            if (filter.canFilter(stack)) {
                                                filterFound = filter;
                                                break;
                                            }
                                        }
                                        this.acceptedItems.put(info, filterFound);
                                    }
                                    if (this.tileEntity.inverse == (filterFound == null)) {
                                        this.set(i, new Coord4D(x, y, z, world.field_73011_w.getDimension()));
                                        this.replaceMap.put(i, filterFound);
                                        ++this.found;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        this.state = State.FINISHED;
        this.tileEntity.oresToMine = this.oresToMine;
        this.tileEntity.replaceMap = this.replaceMap;
        MekanismUtils.saveChunk(this.tileEntity);
    }
    
    public void set(final int i, final Coord4D location) {
        final Chunk3D chunk = new Chunk3D(location);
        this.oresToMine.computeIfAbsent(chunk, k -> new BitSet());
        this.oresToMine.get(chunk).set(i);
    }
    
    public void reset() {
        this.state = State.IDLE;
    }
    
    public enum State
    {
        IDLE("Not ready"), 
        SEARCHING("Searching"), 
        PAUSED("Paused"), 
        FINISHED("Ready");
        
        public String desc;
        
        private State(final String s) {
            this.desc = s;
        }
    }
}
