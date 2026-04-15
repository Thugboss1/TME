// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.storage.network;

import net.minecraft.block.Block;
import net.minecraft.world.World;
import com.jaquadro.minecraft.storagedrawers.block.BlockController;
import com.jaquadro.minecraft.storagedrawers.api.storage.INetworked;
import net.minecraft.tileentity.TileEntity;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Queue;

public class ControllerSearch
{
    private final Queue<BlockPos> searchQueue;
    private final Set<BlockPos> searchDiscovered;
    private final int range;
    
    public ControllerSearch(final int range) {
        this.searchQueue = new LinkedList<BlockPos>();
        this.searchDiscovered = new HashSet<BlockPos>();
        this.range = range;
    }
    
    public BlockPos search(final TileEntity tile) {
        final BlockPos root = tile.func_174877_v();
        this.searchQueue.clear();
        this.searchQueue.add(root);
        this.searchDiscovered.clear();
        this.searchDiscovered.add(root);
        final World world = tile.func_145831_w();
        while (!this.searchQueue.isEmpty()) {
            final BlockPos coord = this.searchQueue.remove();
            final int depth = this.maxAxisDistance(coord, root);
            if (depth > this.range) {
                continue;
            }
            final Block block = world.func_180495_p(coord).func_177230_c();
            if (!(block instanceof INetworked)) {
                continue;
            }
            if (block instanceof BlockController) {
                return coord;
            }
            final BlockPos[] array;
            final BlockPos[] neighbors = array = new BlockPos[] { coord.func_177976_e(), coord.func_177974_f(), coord.func_177968_d(), coord.func_177978_c(), coord.func_177984_a(), coord.func_177977_b() };
            for (final BlockPos n : array) {
                if (!this.searchDiscovered.contains(n)) {
                    this.searchQueue.add(n);
                    this.searchDiscovered.add(n);
                }
            }
        }
        return null;
    }
    
    private int maxAxisDistance(final BlockPos coord1, final BlockPos coord2) {
        return Math.max(Math.max(Math.abs(coord1.func_177958_n() - coord2.func_177958_n()), Math.abs(coord1.func_177956_o() - coord2.func_177956_o())), Math.abs(coord1.func_177952_p() - coord2.func_177952_p()));
    }
}
