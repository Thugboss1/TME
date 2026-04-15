// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services;

import java.util.concurrent.TimeUnit;
import java.util.Optional;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.Block;
import appeng.api.AEApi;
import java.util.Iterator;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import appeng.util.Platform;
import net.minecraftforge.event.world.WorldEvent;
import java.util.concurrent.Future;
import appeng.services.compass.ICompassCallback;
import appeng.api.util.DimensionalCoord;
import java.util.concurrent.Executors;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.concurrent.ThreadFactory;
import javax.annotation.Nonnull;
import java.io.File;
import java.util.concurrent.ExecutorService;
import appeng.services.compass.CompassReader;
import net.minecraft.world.World;
import java.util.Map;

public final class CompassService
{
    private static final int CHUNK_SIZE = 16;
    private final Map<World, CompassReader> worldSet;
    private final ExecutorService executor;
    private final File worldCompassFolder;
    private int jobSize;
    
    public CompassService(@Nonnull final File worldCompassFolder, @Nonnull final ThreadFactory factory) {
        this.worldSet = new HashMap<World, CompassReader>(10);
        Preconditions.checkNotNull((Object)worldCompassFolder);
        this.worldCompassFolder = worldCompassFolder;
        this.executor = Executors.newSingleThreadExecutor(factory);
        this.jobSize = 0;
    }
    
    public Future<?> getCompassDirection(final DimensionalCoord coord, final int maxRange, final ICompassCallback cc) {
        ++this.jobSize;
        return this.executor.submit(new CMDirectionRequest(coord, maxRange, cc));
    }
    
    @SubscribeEvent
    public void unloadWorld(final WorldEvent.Unload event) {
        if (Platform.isServer() && this.worldSet.containsKey(event.getWorld())) {
            final CompassReader compassReader = this.worldSet.remove(event.getWorld());
            compassReader.close();
        }
    }
    
    private int jobSize() {
        return this.jobSize;
    }
    
    private void cleanUp() {
        for (final CompassReader cr : this.worldSet.values()) {
            cr.close();
        }
    }
    
    public void updateArea(final World w, final int chunkX, final int chunkZ) {
        final int x = chunkX << 4;
        final int z = chunkZ << 4;
        this.updateArea(w, x, 16, z);
        this.updateArea(w, x, 48, z);
        this.updateArea(w, x, 80, z);
        this.updateArea(w, x, 112, z);
        this.updateArea(w, x, 144, z);
        this.updateArea(w, x, 176, z);
        this.updateArea(w, x, 208, z);
        this.updateArea(w, x, 240, z);
    }
    
    public Future<?> updateArea(final World w, final int x, final int y, final int z) {
        ++this.jobSize;
        final int cx = x >> 4;
        final int cdy = y >> 5;
        final int cz = z >> 4;
        final int low_y = cdy << 5;
        final int hi_y = low_y + 32;
        final Chunk c = w.func_72964_e(cx, cz);
        final Optional<Block> maybeBlock = AEApi.instance().definitions().blocks().skyStoneBlock().maybeBlock();
        if (maybeBlock.isPresent()) {
            final Block skyStoneBlock = maybeBlock.get();
            for (int i = 0; i < 16; ++i) {
                for (int j = 0; j < 16; ++j) {
                    for (int k = low_y; k < hi_y; ++k) {
                        final Block blk = c.func_186032_a(i, k, j).func_177230_c();
                        if (blk == skyStoneBlock) {
                            return this.executor.submit(new CMUpdatePost(w, cx, cz, cdy, true));
                        }
                    }
                }
            }
        }
        return this.executor.submit(new CMUpdatePost(w, cx, cz, cdy, false));
    }
    
    public void kill() {
        this.executor.shutdown();
        try {
            this.executor.awaitTermination(6L, TimeUnit.MINUTES);
            this.jobSize = 0;
            for (final CompassReader cr : this.worldSet.values()) {
                cr.close();
            }
            this.worldSet.clear();
        }
        catch (final InterruptedException ex) {}
    }
    
    private CompassReader getReader(final World w) {
        CompassReader cr = this.worldSet.get(w);
        if (cr == null) {
            cr = new CompassReader(w.field_73011_w.getDimension(), this.worldCompassFolder);
            this.worldSet.put(w, cr);
        }
        return cr;
    }
    
    private int dist(final int ax, final int az, final int bx, final int bz) {
        final int up = (bz - az) * 16;
        final int side = (bx - ax) * 16;
        return up * up + side * side;
    }
    
    private double rad(final int ax, final int az, final int bx, final int bz) {
        final int up = bz - az;
        final int side = bx - ax;
        return Math.atan2(-up, side) - 1.5707963267948966;
    }
    
    private class CMUpdatePost implements Runnable
    {
        public final World world;
        public final int chunkX;
        public final int chunkZ;
        public final int doubleChunkY;
        public final boolean value;
        
        public CMUpdatePost(final World w, final int cx, final int cz, final int dcy, final boolean val) {
            this.world = w;
            this.chunkX = cx;
            this.doubleChunkY = dcy;
            this.chunkZ = cz;
            this.value = val;
        }
        
        @Override
        public void run() {
            CompassService.this.jobSize--;
            final CompassReader cr = CompassService.this.getReader(this.world);
            cr.setHasBeacon(this.chunkX, this.chunkZ, this.doubleChunkY, this.value);
            if (CompassService.this.jobSize() < 2) {
                CompassService.this.cleanUp();
            }
        }
    }
    
    private class CMDirectionRequest implements Runnable
    {
        public final int maxRange;
        public final DimensionalCoord coord;
        public final ICompassCallback callback;
        
        public CMDirectionRequest(final DimensionalCoord coord, final int getMaxRange, final ICompassCallback cc) {
            this.coord = coord;
            this.maxRange = getMaxRange;
            this.callback = cc;
        }
        
        @Override
        public void run() {
            CompassService.this.jobSize--;
            final int cx = this.coord.x >> 4;
            final int cz = this.coord.z >> 4;
            final CompassReader cr = CompassService.this.getReader(this.coord.getWorld());
            if (cr.hasBeacon(cx, cz)) {
                this.callback.calculatedDirection(true, true, -999.0, 0.0);
                if (CompassService.this.jobSize() < 2) {
                    CompassService.this.cleanUp();
                }
                return;
            }
            for (int offset = 1; offset < this.maxRange; ++offset) {
                final int minX = cx - offset;
                final int minZ = cz - offset;
                final int maxX = cx + offset;
                final int maxZ = cz + offset;
                int closest = Integer.MAX_VALUE;
                int chosen_x = cx;
                int chosen_z = cz;
                for (int z = minZ; z <= maxZ; ++z) {
                    if (cr.hasBeacon(minX, z)) {
                        final int closeness = CompassService.this.dist(cx, cz, minX, z);
                        if (closeness < closest) {
                            closest = closeness;
                            chosen_x = minX;
                            chosen_z = z;
                        }
                    }
                    if (cr.hasBeacon(maxX, z)) {
                        final int closeness = CompassService.this.dist(cx, cz, maxX, z);
                        if (closeness < closest) {
                            closest = closeness;
                            chosen_x = maxX;
                            chosen_z = z;
                        }
                    }
                }
                for (int x = minX + 1; x < maxX; ++x) {
                    if (cr.hasBeacon(x, minZ)) {
                        final int closeness = CompassService.this.dist(cx, cz, x, minZ);
                        if (closeness < closest) {
                            closest = closeness;
                            chosen_x = x;
                            chosen_z = minZ;
                        }
                    }
                    if (cr.hasBeacon(x, maxZ)) {
                        final int closeness = CompassService.this.dist(cx, cz, x, maxZ);
                        if (closeness < closest) {
                            closest = closeness;
                            chosen_x = x;
                            chosen_z = maxZ;
                        }
                    }
                }
                if (closest < Integer.MAX_VALUE) {
                    this.callback.calculatedDirection(true, false, CompassService.this.rad(cx, cz, chosen_x, chosen_z), CompassService.this.dist(cx, cz, chosen_x, chosen_z));
                    if (CompassService.this.jobSize() < 2) {
                        CompassService.this.cleanUp();
                    }
                    return;
                }
            }
            this.callback.calculatedDirection(false, true, -999.0, 999.0);
            if (CompassService.this.jobSize() < 2) {
                CompassService.this.cleanUp();
            }
        }
    }
}
