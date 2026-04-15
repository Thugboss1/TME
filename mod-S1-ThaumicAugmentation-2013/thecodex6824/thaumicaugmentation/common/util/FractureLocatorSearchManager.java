// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

import java.util.Collection;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.util.math.BlockPos;
import java.util.HashSet;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import java.util.WeakHashMap;

public final class FractureLocatorSearchManager
{
    private static WeakHashMap<EntityPlayer, Long> locationRequestTimes;
    private static HashMap<Integer, HashSet<BlockPos>> locations;
    
    private FractureLocatorSearchManager() {
    }
    
    public static boolean canPlayerRequestLocation(final EntityPlayer player) {
        final Long lastRequest = FractureLocatorSearchManager.locationRequestTimes.get(player);
        return lastRequest == null || lastRequest < System.currentTimeMillis() - TAConfig.fractureLocatorUpdateInterval.getValue();
    }
    
    public static void resetPlayerLocationTime(final EntityPlayer player) {
        FractureLocatorSearchManager.locationRequestTimes.put(player, System.currentTimeMillis());
    }
    
    @Nullable
    private static BlockPos findNearest(final BlockPos point, final HashSet<BlockPos> choices) {
        long minDist = Long.MAX_VALUE;
        BlockPos ret = null;
        for (final BlockPos pos : choices) {
            final long dist = (long)point.func_177951_i((Vec3i)pos);
            if (dist < minDist) {
                minDist = dist;
                ret = pos;
            }
        }
        return ret;
    }
    
    @Nullable
    public static BlockPos findNearestFracture(final World world, final BlockPos pos) {
        if (FractureLocatorSearchManager.locations.containsKey(world.field_73011_w.getDimension())) {
            return findNearest(pos, FractureLocatorSearchManager.locations.get(world.field_73011_w.getDimension()));
        }
        return null;
    }
    
    public static void addFractureLocation(final World world, final BlockPos pos) {
        if (!FractureLocatorSearchManager.locations.containsKey(world.field_73011_w.getDimension())) {
            FractureLocatorSearchManager.locations.put(world.field_73011_w.getDimension(), new HashSet<BlockPos>());
        }
        FractureLocatorSearchManager.locations.get(world.field_73011_w.getDimension()).add(pos);
    }
    
    public static void addFractureLocations(final World world, final Collection<BlockPos> pos) {
        if (!FractureLocatorSearchManager.locations.containsKey(world.field_73011_w.getDimension())) {
            FractureLocatorSearchManager.locations.put(world.field_73011_w.getDimension(), new HashSet<BlockPos>());
        }
        FractureLocatorSearchManager.locations.get(world.field_73011_w.getDimension()).addAll(pos);
    }
    
    public static void removeFractureLocations(final World world, final BlockPos pos) {
        if (FractureLocatorSearchManager.locations.containsKey(world.field_73011_w.getDimension())) {
            FractureLocatorSearchManager.locations.get(world.field_73011_w.getDimension()).remove(pos);
        }
    }
    
    public static void removeFractureLocations(final World world, final Collection<BlockPos> pos) {
        if (FractureLocatorSearchManager.locations.containsKey(world.field_73011_w.getDimension())) {
            FractureLocatorSearchManager.locations.get(world.field_73011_w.getDimension()).removeAll(pos);
        }
    }
    
    static {
        FractureLocatorSearchManager.locationRequestTimes = new WeakHashMap<EntityPlayer, Long>();
        FractureLocatorSearchManager.locations = new HashMap<Integer, HashSet<BlockPos>>();
    }
}
