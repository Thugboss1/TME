// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Map;

public class DungeonRoomRegistry
{
    public static Map<DungeonRoom, Integer> dungeonWeightMap;
    private static int totalWeight;
    
    public static void registerDungeonRoom(final DungeonRoom room, final int weight) {
        DungeonRoomRegistry.dungeonWeightMap.put(room, weight);
        DungeonRoomRegistry.totalWeight += weight;
    }
    
    public static DungeonRoom getRandomDungeonRoom(final Random rand) {
        int wantedWeight = rand.nextInt(DungeonRoomRegistry.totalWeight);
        for (final Map.Entry<DungeonRoom, Integer> entry : DungeonRoomRegistry.dungeonWeightMap.entrySet()) {
            wantedWeight -= entry.getValue();
            if (wantedWeight < 0) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    static {
        DungeonRoomRegistry.dungeonWeightMap = new HashMap<DungeonRoom, Integer>();
        DungeonRoomRegistry.totalWeight = 0;
    }
}
