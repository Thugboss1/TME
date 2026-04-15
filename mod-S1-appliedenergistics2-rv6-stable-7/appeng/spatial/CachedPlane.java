// 
// Decompiled by Procyon v0.6.0
// 

package appeng.spatial;

import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import appeng.core.worlddata.WorldData;
import appeng.api.util.AEPartLocation;
import appeng.api.movable.IMovableHandler;
import java.util.Iterator;
import appeng.core.AELog;
import net.minecraft.util.ITickable;
import appeng.util.Platform;
import java.util.Collection;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import net.minecraft.block.Block;
import appeng.api.AEApi;
import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import appeng.api.util.WorldCoord;
import appeng.api.movable.IMovableRegistry;
import net.minecraft.world.World;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.world.chunk.Chunk;

public class CachedPlane
{
    private final int x_size;
    private final int z_size;
    private final int cx_size;
    private final int cz_size;
    private final int x_offset;
    private final int y_offset;
    private final int z_offset;
    private final int y_size;
    private final Chunk[][] myChunks;
    private final Column[][] myColumns;
    private final List<TileEntity> tiles;
    private final List<NextTickListEntry> ticks;
    private final World world;
    private final IMovableRegistry reg;
    private final List<WorldCoord> updates;
    private int verticalBits;
    private final IBlockState matrixBlockState;
    
    public CachedPlane(final World w, final int minX, final int minY, final int minZ, final int maxX, final int maxY, final int maxZ) {
        this.tiles = new ArrayList<TileEntity>();
        this.ticks = new ArrayList<NextTickListEntry>();
        this.reg = AEApi.instance().registries().movable();
        this.updates = new ArrayList<WorldCoord>();
        final Block matrixFrameBlock = AEApi.instance().definitions().blocks().matrixFrame().maybeBlock().orElse(null);
        if (matrixFrameBlock != null) {
            this.matrixBlockState = matrixFrameBlock.func_176223_P();
        }
        else {
            this.matrixBlockState = null;
        }
        this.world = w;
        this.x_size = maxX - minX + 1;
        this.y_size = maxY - minY + 1;
        this.z_size = maxZ - minZ + 1;
        this.x_offset = minX;
        this.y_offset = minY;
        this.z_offset = minZ;
        final int minCX = minX >> 4;
        final int minCY = minY >> 4;
        final int minCZ = minZ >> 4;
        final int maxCX = maxX >> 4;
        final int maxCY = maxY >> 4;
        final int maxCZ = maxZ >> 4;
        this.cx_size = maxCX - minCX + 1;
        final int cy_size = maxCY - minCY + 1;
        this.cz_size = maxCZ - minCZ + 1;
        this.myChunks = new Chunk[this.cx_size][this.cz_size];
        this.myColumns = new Column[this.x_size][this.z_size];
        this.verticalBits = 0;
        for (int cy = 0; cy < cy_size; ++cy) {
            this.verticalBits |= 1 << minCY + cy;
        }
        for (int x = 0; x < this.x_size; ++x) {
            for (int z = 0; z < this.z_size; ++z) {
                this.myColumns[x][z] = new Column(w.func_72964_e(minX + x >> 4, minZ + z >> 4), minX + x & 0xF, minZ + z & 0xF, minCY, cy_size);
            }
        }
        final IMovableRegistry mr = AEApi.instance().registries().movable();
        for (int cx = 0; cx < this.cx_size; ++cx) {
            for (int cz = 0; cz < this.cz_size; ++cz) {
                final List<Map.Entry<BlockPos, TileEntity>> rawTiles = new ArrayList<Map.Entry<BlockPos, TileEntity>>();
                final List<BlockPos> deadTiles = new ArrayList<BlockPos>();
                final Chunk c = w.func_72964_e(minCX + cx, minCZ + cz);
                this.myChunks[cx][cz] = c;
                rawTiles.addAll(((HashMap)c.func_177434_r()).entrySet());
                for (final Map.Entry<BlockPos, TileEntity> tx : rawTiles) {
                    final BlockPos cp = tx.getKey();
                    final TileEntity te = tx.getValue();
                    final BlockPos tePOS = te.func_174877_v();
                    if (tePOS.func_177958_n() >= minX && tePOS.func_177958_n() <= maxX && tePOS.func_177956_o() >= minY && tePOS.func_177956_o() <= maxY && tePOS.func_177952_p() >= minZ && tePOS.func_177952_p() <= maxZ) {
                        if (mr.askToMove(te)) {
                            this.tiles.add(te);
                            deadTiles.add(cp);
                        }
                        else {
                            final BlockStorageData details = new BlockStorageData();
                            this.myColumns[tePOS.func_177958_n() - minX][tePOS.func_177952_p() - minZ].fillData(tePOS.func_177956_o(), details);
                            if (details.state != null && details.state.func_177230_c() == Platform.AIR_BLOCK && details.state.func_185904_a().func_76222_j()) {
                                w.func_175698_g(tePOS);
                            }
                            else {
                                this.myColumns[tePOS.func_177958_n() - minX][tePOS.func_177952_p() - minZ].setSkip(tePOS.func_177956_o());
                            }
                        }
                    }
                }
                for (final BlockPos cp2 : deadTiles) {
                    c.func_177434_r().remove(cp2);
                }
                final long k = this.getWorld().func_82737_E();
                final List<NextTickListEntry> list = this.getWorld().func_72920_a(c, false);
                if (list != null) {
                    for (final NextTickListEntry entry : list) {
                        final BlockPos tePOS2 = entry.field_180282_a;
                        if (tePOS2.func_177958_n() >= minX && tePOS2.func_177958_n() <= maxX && tePOS2.func_177956_o() >= minY && tePOS2.func_177956_o() <= maxY && tePOS2.func_177952_p() >= minZ && tePOS2.func_177952_p() <= maxZ) {
                            final NextTickListEntry newEntry = new NextTickListEntry(tePOS2, entry.func_151351_a());
                            newEntry.field_77180_e = entry.field_77180_e - k;
                            this.ticks.add(newEntry);
                        }
                    }
                }
            }
        }
        for (final TileEntity te2 : this.tiles) {
            try {
                this.getWorld().field_147482_g.remove(te2);
                if (!(te2 instanceof ITickable)) {
                    continue;
                }
                this.getWorld().field_175730_i.remove(te2);
            }
            catch (final Exception e) {
                AELog.debug(e);
            }
        }
    }
    
    private IMovableHandler getHandler(final TileEntity te) {
        final IMovableRegistry mr = AEApi.instance().registries().movable();
        return mr.getHandler(te);
    }
    
    void swap(final CachedPlane dst) {
        final IMovableRegistry mr = AEApi.instance().registries().movable();
        if (dst.x_size == this.x_size && dst.y_size == this.y_size && dst.z_size == this.z_size) {
            AELog.info("Block Copy Scale: " + this.x_size + ", " + this.y_size + ", " + this.z_size, new Object[0]);
            long startTime = System.nanoTime();
            final BlockStorageData aD = new BlockStorageData();
            final BlockStorageData bD = new BlockStorageData();
            for (int x = 0; x < this.x_size; ++x) {
                for (int z = 0; z < this.z_size; ++z) {
                    final Column a = this.myColumns[x][z];
                    final Column b = dst.myColumns[x][z];
                    for (int y = 0; y < this.y_size; ++y) {
                        final int src_y = y + this.y_offset;
                        final int dst_y = y + dst.y_offset;
                        if (a.doNotSkip(src_y) && b.doNotSkip(dst_y)) {
                            a.fillData(src_y, aD);
                            b.fillData(dst_y, bD);
                            a.setBlockIDWithMetadata(src_y, bD);
                            b.setBlockIDWithMetadata(dst_y, aD);
                        }
                        else {
                            this.markForUpdate(x + this.x_offset, src_y, z + this.z_offset);
                            dst.markForUpdate(x + dst.x_offset, dst_y, z + dst.z_offset);
                        }
                    }
                }
            }
            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            AELog.info("Block Copy Time: " + duration, new Object[0]);
            for (final TileEntity te : this.tiles) {
                final BlockPos tePOS = te.func_174877_v();
                dst.addTile(tePOS.func_177958_n() - this.x_offset, tePOS.func_177956_o() - this.y_offset, tePOS.func_177952_p() - this.z_offset, te, this, mr);
            }
            for (final TileEntity te : dst.tiles) {
                final BlockPos tePOS = te.func_174877_v();
                this.addTile(tePOS.func_177958_n() - dst.x_offset, tePOS.func_177956_o() - dst.y_offset, tePOS.func_177952_p() - dst.z_offset, te, dst, mr);
            }
            for (final NextTickListEntry entry : this.ticks) {
                final BlockPos tePOS = entry.field_180282_a;
                dst.addTick(tePOS.func_177958_n() - this.x_offset, tePOS.func_177956_o() - this.y_offset, tePOS.func_177952_p() - this.z_offset, entry);
            }
            for (final NextTickListEntry entry : dst.ticks) {
                final BlockPos tePOS = entry.field_180282_a;
                this.addTick(tePOS.func_177958_n() - dst.x_offset, tePOS.func_177956_o() - dst.y_offset, tePOS.func_177952_p() - dst.z_offset, entry);
            }
            startTime = System.nanoTime();
            this.updateChunks();
            dst.updateChunks();
            endTime = System.nanoTime();
            duration = endTime - startTime;
            AELog.info("Update Time: " + duration, new Object[0]);
        }
    }
    
    private void markForUpdate(final int x, final int y, final int z) {
        this.updates.add(new WorldCoord(x, y, z));
        for (final AEPartLocation d : AEPartLocation.SIDE_LOCATIONS) {
            this.updates.add(new WorldCoord(x + d.xOffset, y + d.yOffset, z + d.zOffset));
        }
    }
    
    private void addTick(final int x, final int y, final int z, final NextTickListEntry entry) {
        this.world.func_175684_a(new BlockPos(x + this.x_offset, y + this.y_offset, z + this.z_offset), entry.func_151351_a(), (int)entry.field_77180_e);
    }
    
    private void addTile(final int x, final int y, final int z, final TileEntity te, final CachedPlane alternateDestination, final IMovableRegistry mr) {
        try {
            final Column c = this.myColumns[x][z];
            if (c.doNotSkip(y + this.y_offset) || alternateDestination == null) {
                final IMovableHandler handler = this.getHandler(te);
                try {
                    handler.moveTile(te, this.world, new BlockPos(x + this.x_offset, y + this.y_offset, z + this.z_offset));
                }
                catch (final Throwable e) {
                    AELog.debug(e);
                    final BlockPos pos = new BlockPos(x, y, z);
                    te.func_145834_a(this.world);
                    te.func_174878_a(pos);
                    c.c.func_177426_a(new BlockPos(c.x, y + y, c.z), te);
                    if (c.c.func_177410_o()) {
                        this.world.func_175700_a(te);
                        this.world.func_184138_a(pos, this.world.func_180495_p(pos), this.world.func_180495_p(pos), z);
                    }
                }
                mr.doneMoving(te);
            }
            else {
                alternateDestination.addTile(x, y, z, te, null, mr);
            }
        }
        catch (final Throwable e2) {
            AELog.debug(e2);
        }
    }
    
    private void updateChunks() {
        for (int x = 0; x < this.cx_size; ++x) {
            for (int z = 0; z < this.cz_size; ++z) {
                final Chunk c = this.myChunks[x][z];
                c.func_76613_n();
                c.func_76603_b();
                c.func_177427_f(true);
            }
        }
        for (int x = 0; x < this.cx_size; ++x) {
            for (int z = 0; z < this.cz_size; ++z) {
                final Chunk c = this.myChunks[x][z];
                for (int y = 1; y < 255; y += 32) {
                    WorldData.instance().compassData().service().updateArea(this.getWorld(), c.field_76635_g << 4, y, c.field_76647_h << 4);
                }
                Platform.sendChunk(c, this.verticalBits);
            }
        }
    }
    
    List<WorldCoord> getUpdates() {
        return this.updates;
    }
    
    World getWorld() {
        return this.world;
    }
    
    private static class BlockStorageData
    {
        public IBlockState state;
        public int light;
    }
    
    private class Column
    {
        private final int x;
        private final int z;
        private final Chunk c;
        private List<Integer> skipThese;
        
        public Column(final Chunk chunk, final int x, final int z, final int chunkY, final int chunkHeight) {
            this.skipThese = null;
            this.x = x;
            this.z = z;
            this.c = chunk;
            final ExtendedBlockStorage[] storage = this.c.func_76587_i();
            for (int ay = 0; ay < chunkHeight; ++ay) {
                final int by = ay + chunkY;
                ExtendedBlockStorage extendedblockstorage = storage[by];
                if (extendedblockstorage == null) {
                    final ExtendedBlockStorage[] array = storage;
                    final int n = by;
                    final ExtendedBlockStorage extendedBlockStorage = new ExtendedBlockStorage(by << 4, this.c.func_177412_p().field_73011_w.func_191066_m());
                    array[n] = extendedBlockStorage;
                    extendedblockstorage = extendedBlockStorage;
                }
            }
        }
        
        private void setBlockIDWithMetadata(final int y, final BlockStorageData data) {
            if (data.state == CachedPlane.this.matrixBlockState) {
                data.state = Platform.AIR_BLOCK.func_176223_P();
            }
            final ExtendedBlockStorage[] storage = this.c.func_76587_i();
            final ExtendedBlockStorage extendedBlockStorage = storage[y >> 4];
            extendedBlockStorage.func_177484_a(this.x, y & 0xF, this.z, data.state);
            extendedBlockStorage.func_76677_d(this.x, y & 0xF, this.z, data.light);
        }
        
        private void fillData(final int y, final BlockStorageData data) {
            final ExtendedBlockStorage[] storage = this.c.func_76587_i();
            final ExtendedBlockStorage extendedblockstorage = storage[y >> 4];
            data.state = extendedblockstorage.func_177485_a(this.x, y & 0xF, this.z);
            data.light = extendedblockstorage.func_76674_d(this.x, y & 0xF, this.z);
        }
        
        private boolean doNotSkip(final int y) {
            final ExtendedBlockStorage[] storage = this.c.func_76587_i();
            final ExtendedBlockStorage extendedblockstorage = storage[y >> 4];
            return !CachedPlane.this.reg.isBlacklisted(extendedblockstorage.func_177485_a(this.x, y & 0xF, this.z).func_177230_c()) && (this.skipThese == null || !this.skipThese.contains(y));
        }
        
        private void setSkip(final int yCoord) {
            if (this.skipThese == null) {
                this.skipThese = new ArrayList<Integer>();
            }
            this.skipThese.add(yCoord);
        }
    }
}
