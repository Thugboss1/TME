// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.demonAura;

import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.world.chunk.Chunk;
import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;

public class WorldDemonWillHandler
{
    public static ConcurrentHashMap<Integer, CopyOnWriteArrayList<PosXY>> dirtyChunks;
    static ConcurrentHashMap<Integer, WillWorld> containedWills;
    
    @Nullable
    public static DemonWillHolder getWillHolder(final int dim, final int x, final int y) {
        final WillChunk chunk = getWillChunk(dim, x, y);
        if (chunk != null) {
            return chunk.getCurrentWill();
        }
        return null;
    }
    
    public static DemonWillHolder getWillHolder(final World world, final BlockPos pos) {
        return getWillHolder(world.field_73011_w.getDimension(), pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
    }
    
    public static WillWorld getWillWorld(final int dim) {
        return WorldDemonWillHandler.containedWills.get(dim);
    }
    
    @Nullable
    public static WillChunk getWillChunk(final int dim, final int x, final int y) {
        if (!WorldDemonWillHandler.containedWills.containsKey(dim)) {
            addWillWorld(dim);
        }
        return WorldDemonWillHandler.containedWills.get(dim).getWillChunkAt(x, y);
    }
    
    public static void addWillWorld(final int dim) {
        if (!WorldDemonWillHandler.containedWills.containsKey(dim)) {
            WorldDemonWillHandler.containedWills.put(dim, new WillWorld(dim));
            BMLog.DEBUG.info("Creating demon will cache for world {}", dim);
        }
    }
    
    public static void removeWillWorld(final int dim) {
        WorldDemonWillHandler.containedWills.remove(dim);
        BMLog.DEBUG.info("Removing demon will cache for world {}", dim);
    }
    
    public static void addWillChunk(final int dim, final Chunk chunk, final short base, final DemonWillHolder currentWill) {
        WillWorld aw = WorldDemonWillHandler.containedWills.get(dim);
        if (aw == null) {
            aw = new WillWorld(dim);
        }
        aw.getWillChunks().put(new PosXY(chunk.field_76635_g, chunk.field_76647_h), new WillChunk(chunk, base, currentWill));
        WorldDemonWillHandler.containedWills.put(dim, aw);
    }
    
    public static void removeWillChunk(final int dim, final int x, final int y) {
        final WillWorld aw = WorldDemonWillHandler.containedWills.get(dim);
        if (aw != null) {
            final WillChunk chunk = aw.getWillChunks().remove(new PosXY(x, y));
            if (chunk != null) {
                markChunkAsDirty(chunk, dim);
            }
        }
    }
    
    public static EnumDemonWillType getHighestDemonWillType(final World world, final BlockPos pos) {
        double currentMax = 0.0;
        EnumDemonWillType currentHighest = EnumDemonWillType.DEFAULT;
        final WillChunk willChunk = getWillChunk(world, pos);
        final DemonWillHolder currentWill = willChunk.getCurrentWill();
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            if (currentWill.getWill(type) > currentMax) {
                currentMax = currentWill.getWill(type);
                currentHighest = type;
            }
        }
        return currentHighest;
    }
    
    public static double drainWill(final World world, final BlockPos pos, final EnumDemonWillType type, final double amount, final boolean doDrain) {
        final WillChunk willChunk = getWillChunk(world, pos);
        final DemonWillHolder currentWill = willChunk.getCurrentWill();
        double drain = Math.min(currentWill.getWill(type), amount);
        if (!doDrain) {
            return drain;
        }
        drain = currentWill.drainWill(type, drain);
        markChunkAsDirty(willChunk, world.field_73011_w.getDimension());
        return drain;
    }
    
    public static double fillWillToMaximum(final World world, final BlockPos pos, final EnumDemonWillType type, final double amount, final double max, final boolean doFill) {
        final WillChunk willChunk = getWillChunk(world, pos);
        final DemonWillHolder currentWill = willChunk.getCurrentWill();
        double fill = Math.min(amount, max - currentWill.getWill(type));
        if (!doFill || fill <= 0.0) {
            return (fill > 0.0) ? fill : 0.0;
        }
        fill = currentWill.addWill(type, amount, max);
        markChunkAsDirty(willChunk, world.field_73011_w.getDimension());
        return fill;
    }
    
    public static double fillWill(final World world, final BlockPos pos, final EnumDemonWillType type, final double amount, final boolean doFill) {
        final WillChunk willChunk = getWillChunk(world, pos);
        final DemonWillHolder currentWill = willChunk.getCurrentWill();
        if (!doFill) {
            return amount;
        }
        currentWill.addWill(type, amount);
        markChunkAsDirty(willChunk, world.field_73011_w.getDimension());
        return amount;
    }
    
    public static WillChunk getWillChunk(final World world, final BlockPos pos) {
        WillChunk willChunk = getWillChunk(world.field_73011_w.getDimension(), pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
        if (willChunk == null) {
            final Chunk chunk = world.func_175726_f(pos);
            generateWill(chunk);
            willChunk = getWillChunk(world.field_73011_w.getDimension(), pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
        }
        return willChunk;
    }
    
    public static double getCurrentWill(final World world, final BlockPos pos, final EnumDemonWillType type) {
        final WillChunk willChunk = getWillChunk(world, pos);
        if (willChunk == null) {
            return 0.0;
        }
        final DemonWillHolder currentWill = willChunk.getCurrentWill();
        return currentWill.getWill(type);
    }
    
    private static void markChunkAsDirty(final WillChunk chunk, final int dim) {
        if (chunk.isModified()) {
            return;
        }
        final PosXY pos = new PosXY(chunk.loc.x, chunk.loc.y);
        if (!WorldDemonWillHandler.dirtyChunks.containsKey(dim)) {
            WorldDemonWillHandler.dirtyChunks.put(dim, new CopyOnWriteArrayList<PosXY>());
        }
        final CopyOnWriteArrayList<PosXY> dc = WorldDemonWillHandler.dirtyChunks.get(dim);
        if (!dc.contains(pos)) {
            dc.add(pos);
        }
    }
    
    public static void generateWill(final Chunk chunk) {
        addWillChunk(chunk.func_177412_p().field_73011_w.getDimension(), chunk, (short)1, new DemonWillHolder());
    }
    
    static {
        WorldDemonWillHandler.dirtyChunks = new ConcurrentHashMap<Integer, CopyOnWriteArrayList<PosXY>>();
        WorldDemonWillHandler.containedWills = new ConcurrentHashMap<Integer, WillWorld>();
    }
}
