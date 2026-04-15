// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.inversion;

import java.util.Collection;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.util.BMLog;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import java.util.Map;

public class InversionPillarHandler
{
    public static final double farthestDistanceSquared = 256.0;
    public static Map<Integer, Map<EnumDemonWillType, List<BlockPos>>> pillarMap;
    public static Map<Integer, Map<EnumDemonWillType, Map<BlockPos, List<BlockPos>>>> nearPillarMap;
    
    public static boolean addPillarToMap(final World world, final EnumDemonWillType type, final BlockPos pos) {
        final int dim = world.field_73011_w.getDimension();
        if (!InversionPillarHandler.pillarMap.containsKey(dim)) {
            final Map<EnumDemonWillType, List<BlockPos>> willMap = new HashMap<EnumDemonWillType, List<BlockPos>>();
            final List<BlockPos> posList = new ArrayList<BlockPos>();
            posList.add(pos);
            willMap.put(type, posList);
            InversionPillarHandler.pillarMap.put(dim, willMap);
            onPillarAdded(world, type, pos);
            return true;
        }
        final Map<EnumDemonWillType, List<BlockPos>> willMap = InversionPillarHandler.pillarMap.get(dim);
        if (!willMap.containsKey(type)) {
            final List<BlockPos> posList = new ArrayList<BlockPos>();
            posList.add(pos);
            willMap.put(type, posList);
            onPillarAdded(world, type, pos);
            return true;
        }
        if (!willMap.get(type).contains(pos)) {
            willMap.get(type).add(pos);
            onPillarAdded(world, type, pos);
            return true;
        }
        return false;
    }
    
    public static boolean removePillarFromMap(final World world, final EnumDemonWillType type, final BlockPos pos) {
        final int dim = world.field_73011_w.getDimension();
        if (!InversionPillarHandler.pillarMap.containsKey(dim)) {
            return false;
        }
        final Map<EnumDemonWillType, List<BlockPos>> willMap = InversionPillarHandler.pillarMap.get(dim);
        if (!willMap.containsKey(type)) {
            return false;
        }
        if (willMap.get(type).contains(pos)) {
            onPillarRemoved(world, type, pos);
            return willMap.get(type).remove(pos);
        }
        return false;
    }
    
    private static void onPillarAdded(final World world, final EnumDemonWillType type, final BlockPos pos) {
        BMLog.DEBUG.info("Adding...", new Object[0]);
        final List<BlockPos> closePosList = new ArrayList<BlockPos>();
        final int dim = world.field_73011_w.getDimension();
        if (InversionPillarHandler.pillarMap.containsKey(dim)) {
            final Map<EnumDemonWillType, List<BlockPos>> willMap = InversionPillarHandler.pillarMap.get(dim);
            if (willMap.containsKey(type)) {
                final List<BlockPos> otherPosList = willMap.get(type);
                for (final BlockPos closePos : otherPosList) {
                    if (!closePos.equals((Object)pos) && closePos.func_177951_i((Vec3i)pos) <= 256.0) {
                        closePosList.add(closePos);
                    }
                }
            }
        }
        if (InversionPillarHandler.nearPillarMap.containsKey(dim)) {
            final Map<EnumDemonWillType, Map<BlockPos, List<BlockPos>>> willMap2 = InversionPillarHandler.nearPillarMap.get(dim);
            if (willMap2.containsKey(type)) {
                final Map<BlockPos, List<BlockPos>> posMap = willMap2.get(type);
                for (final BlockPos closePos : closePosList) {
                    List<BlockPos> posList = posMap.get(closePos);
                    if (posList != null && !posList.contains(pos)) {
                        posList.add(pos);
                    }
                    else {
                        posList = new ArrayList<BlockPos>();
                        posList.add(pos);
                        posMap.put(closePos, posList);
                    }
                }
                posMap.put(pos, closePosList);
            }
            else {
                final Map<BlockPos, List<BlockPos>> posMap = new HashMap<BlockPos, List<BlockPos>>();
                posMap.put(pos, closePosList);
                willMap2.put(type, posMap);
            }
        }
        else {
            final Map<EnumDemonWillType, Map<BlockPos, List<BlockPos>>> willMap2 = new HashMap<EnumDemonWillType, Map<BlockPos, List<BlockPos>>>();
            final Map<BlockPos, List<BlockPos>> posMap = new HashMap<BlockPos, List<BlockPos>>();
            posMap.put(pos, closePosList);
            willMap2.put(type, posMap);
            InversionPillarHandler.nearPillarMap.put(dim, willMap2);
        }
    }
    
    private static void onPillarRemoved(final World world, final EnumDemonWillType type, final BlockPos pos) {
        BMLog.DEBUG.info("Removing...", new Object[0]);
        final int dim = world.field_73011_w.getDimension();
        if (InversionPillarHandler.nearPillarMap.containsKey(dim)) {
            final Map<EnumDemonWillType, Map<BlockPos, List<BlockPos>>> willMap = InversionPillarHandler.nearPillarMap.get(dim);
            if (willMap.containsKey(type)) {
                final Map<BlockPos, List<BlockPos>> posMap = willMap.get(type);
                final List<BlockPos> posList = posMap.get(pos);
                if (posList != null) {
                    for (final BlockPos checkPos : posList) {
                        final List<BlockPos> checkPosList = posMap.get(checkPos);
                        if (checkPosList != null) {
                            checkPosList.remove(pos);
                        }
                    }
                    posMap.remove(pos);
                }
            }
        }
    }
    
    public static List<BlockPos> getNearbyPillars(final World world, final EnumDemonWillType type, final BlockPos pos) {
        final int dim = world.field_73011_w.getDimension();
        if (InversionPillarHandler.nearPillarMap.containsKey(dim)) {
            final Map<EnumDemonWillType, Map<BlockPos, List<BlockPos>>> willMap = InversionPillarHandler.nearPillarMap.get(dim);
            if (willMap.containsKey(type)) {
                final Map<BlockPos, List<BlockPos>> posMap = willMap.get(type);
                final List<BlockPos> posList = posMap.get(pos);
                if (posList != null) {
                    return posList;
                }
            }
        }
        return new ArrayList<BlockPos>();
    }
    
    public static List<BlockPos> getAllConnectedPillars(final World world, final EnumDemonWillType type, final BlockPos pos) {
        final List<BlockPos> checkedPosList = new ArrayList<BlockPos>();
        List<BlockPos> uncheckedPosList = new ArrayList<BlockPos>();
        uncheckedPosList.add(pos);
        final int dim = world.field_73011_w.getDimension();
        if (InversionPillarHandler.nearPillarMap.containsKey(dim)) {
            final Map<EnumDemonWillType, Map<BlockPos, List<BlockPos>>> willMap = InversionPillarHandler.nearPillarMap.get(dim);
            if (willMap.containsKey(type)) {
                final Map<BlockPos, List<BlockPos>> posMap = willMap.get(type);
                while (!uncheckedPosList.isEmpty()) {
                    final List<BlockPos> newPosList = new ArrayList<BlockPos>();
                    for (final BlockPos checkPos : uncheckedPosList) {
                        final List<BlockPos> posList = posMap.get(checkPos);
                        if (posList != null) {
                            for (final BlockPos testPos : posList) {
                                if (!checkedPosList.contains(testPos) && !uncheckedPosList.contains(testPos) && !newPosList.contains(testPos)) {
                                    newPosList.add(testPos);
                                }
                            }
                        }
                    }
                    checkedPosList.addAll(uncheckedPosList);
                    uncheckedPosList = newPosList;
                }
            }
        }
        return checkedPosList;
    }
    
    static {
        InversionPillarHandler.pillarMap = new HashMap<Integer, Map<EnumDemonWillType, List<BlockPos>>>();
        InversionPillarHandler.nearPillarMap = new HashMap<Integer, Map<EnumDemonWillType, Map<BlockPos, List<BlockPos>>>>();
    }
}
