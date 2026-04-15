// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward;

import javax.annotation.Nullable;
import com.google.common.collect.MultimapBuilder;
import java.util.Map;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import java.util.UUID;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.google.common.collect.Multimap;

public final class WardSyncManager
{
    private static Multimap<DimensionalChunkPos, WardUpdateEntry> entries;
    
    private WardSyncManager() {
    }
    
    public static void markChunkForFullSync(final World world, final BlockPos pos) {
        markPosForNewOwner(world, pos, null);
    }
    
    public static void markPosForClear(final World world, final BlockPos pos) {
        markPosForNewOwner(world, pos, IWardStorageServer.NIL_UUID);
    }
    
    public static void markPosForNewOwner(final World world, final BlockPos pos, final UUID newOwner) {
        WardSyncManager.entries.put((Object)new DimensionalChunkPos(world.field_73011_w.getDimension(), pos.func_177958_n() >> 4, pos.func_177952_p() >> 4), (Object)new WardUpdateEntry(pos.func_185334_h(), newOwner));
    }
    
    public static Collection<Map.Entry<DimensionalChunkPos, WardUpdateEntry>> getEntries() {
        return WardSyncManager.entries.entries();
    }
    
    public static void clearEntries() {
        WardSyncManager.entries.clear();
    }
    
    static {
        WardSyncManager.entries = (Multimap<DimensionalChunkPos, WardUpdateEntry>)MultimapBuilder.hashKeys().arrayListValues(16).build();
    }
    
    public static class DimensionalChunkPos
    {
        public final int dim;
        public final int x;
        public final int z;
        
        public DimensionalChunkPos(final int dim, final int x, final int z) {
            this.dim = dim;
            this.x = x;
            this.z = z;
        }
    }
    
    public static class WardUpdateEntry
    {
        public final BlockPos pos;
        @Nullable
        public final UUID update;
        
        public WardUpdateEntry(final BlockPos p, final UUID data) {
            this.pos = p;
            this.update = data;
        }
    }
}
