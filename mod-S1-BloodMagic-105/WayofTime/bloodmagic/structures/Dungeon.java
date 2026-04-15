// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import java.util.Iterator;
import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.util.math.Vec3i;
import java.util.Collections;
import java.util.Map;
import java.util.Collection;
import net.minecraft.block.Block;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.Rotation;
import net.minecraft.util.Mirror;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import org.apache.commons.lang3.tuple.Pair;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import java.util.Random;

public class Dungeon
{
    public static boolean placeStructureAtPosition(final Random rand, final WorldServer world, final BlockPos pos) {
        final long startTime = System.nanoTime();
        final Map<EnumFacing, List<BlockPos>> availableDoorMap = new HashMap<EnumFacing, List<BlockPos>>();
        final List<AreaDescriptor> descriptorList = new ArrayList<AreaDescriptor>();
        final Map<BlockPos, Pair<DungeonRoom, PlacementSettings>> roomMap = new HashMap<BlockPos, Pair<DungeonRoom, PlacementSettings>>();
        final PlacementSettings settings = new PlacementSettings();
        final Mirror mir = Mirror.NONE;
        settings.func_186214_a(mir);
        final Rotation rot = Rotation.NONE;
        settings.func_186220_a(rot);
        settings.func_186222_a(true);
        settings.func_186218_a((ChunkPos)null);
        settings.func_186225_a((Block)null);
        settings.func_186226_b(false);
        DungeonRoom room = getRandomRoom(rand);
        roomMap.put(pos, (Pair<DungeonRoom, PlacementSettings>)Pair.of((Object)room, (Object)settings.func_186217_a()));
        descriptorList.addAll(room.getAreaDescriptors(settings, pos));
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (availableDoorMap.containsKey(facing)) {
                final List<BlockPos> doorList = availableDoorMap.get(facing);
                doorList.addAll(room.getDoorOffsetsForFacing(settings, facing, pos));
            }
            else {
                final List<BlockPos> doorList = room.getDoorOffsetsForFacing(settings, facing, pos);
                availableDoorMap.put(facing, doorList);
            }
        }
        for (int i = 0; i < 100; ++i) {
            final List<EnumFacing> facingList = new ArrayList<EnumFacing>();
            for (final Map.Entry<EnumFacing, List<BlockPos>> entry : availableDoorMap.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().isEmpty()) {
                    facingList.add(entry.getKey());
                }
            }
            Collections.shuffle(facingList);
            Pair<EnumFacing, BlockPos> removedDoor1 = null;
            Pair<EnumFacing, BlockPos> removedDoor2 = null;
            BlockPos roomLocation = null;
        Label_0688:
            for (final EnumFacing doorFacing : facingList) {
                final EnumFacing oppositeDoorFacing = doorFacing.func_176734_d();
                final List<BlockPos> availableDoorList = availableDoorMap.get(doorFacing);
                Collections.shuffle(availableDoorList);
                settings.func_186220_a(Rotation.values()[rand.nextInt(Rotation.values().length)]);
                final DungeonRoom testingRoom = getRandomRoom(rand);
                final List<BlockPos> otherDoorList = testingRoom.getDoorOffsetsForFacing(settings, oppositeDoorFacing, BlockPos.field_177992_a);
                if (otherDoorList != null && !otherDoorList.isEmpty()) {
                    Collections.shuffle(otherDoorList);
                    final BlockPos testDoor = otherDoorList.get(0);
                    for (final BlockPos availableDoor : availableDoorList) {
                        roomLocation = availableDoor.func_177973_b((Vec3i)testDoor).func_177971_a(doorFacing.func_176730_m());
                        final List<AreaDescriptor> descriptors = testingRoom.getAreaDescriptors(settings, roomLocation);
                        for (final AreaDescriptor testDesc : descriptors) {
                            for (final AreaDescriptor currentDesc : descriptorList) {
                                if (testDesc.intersects(currentDesc)) {
                                    break Label_0688;
                                }
                            }
                        }
                        roomMap.put(roomLocation, (Pair<DungeonRoom, PlacementSettings>)Pair.of((Object)testingRoom, (Object)settings.func_186217_a()));
                        descriptorList.addAll(descriptors);
                        removedDoor1 = (Pair<EnumFacing, BlockPos>)Pair.of((Object)doorFacing, (Object)availableDoor);
                        removedDoor2 = (Pair<EnumFacing, BlockPos>)Pair.of((Object)oppositeDoorFacing, (Object)testDoor.func_177971_a((Vec3i)roomLocation));
                        room = testingRoom;
                    }
                    break;
                }
            }
            if (removedDoor1 != null) {
                for (final EnumFacing facing2 : EnumFacing.field_82609_l) {
                    if (availableDoorMap.containsKey(facing2)) {
                        final List<BlockPos> doorList2 = availableDoorMap.get(facing2);
                        doorList2.addAll(room.getDoorOffsetsForFacing(settings, facing2, roomLocation));
                    }
                    else {
                        final List<BlockPos> doorList2 = room.getDoorOffsetsForFacing(settings, facing2, roomLocation);
                        availableDoorMap.put(facing2, doorList2);
                    }
                }
                final EnumFacing face = (EnumFacing)removedDoor1.getKey();
                if (availableDoorMap.containsKey(face)) {
                    availableDoorMap.get(face).remove(removedDoor1.getRight());
                }
            }
            if (removedDoor2 != null) {
                final EnumFacing face = (EnumFacing)removedDoor2.getKey();
                if (availableDoorMap.containsKey(face)) {
                    availableDoorMap.get(face).remove(removedDoor2.getRight());
                }
            }
        }
        final long endTime = System.nanoTime();
        final long duration = endTime - startTime;
        BMLog.DEBUG.info("Duration: " + duration + "(ns), " + duration / 1000000L + "(ms)", new Object[0]);
        for (final Map.Entry<BlockPos, Pair<DungeonRoom, PlacementSettings>> entry2 : roomMap.entrySet()) {
            final BlockPos placementPos = entry2.getKey();
            final DungeonRoom placedRoom = (DungeonRoom)entry2.getValue().getKey();
            final PlacementSettings placementSettings = (PlacementSettings)entry2.getValue().getValue();
            placedRoom.placeStructureAtPosition(rand, placementSettings, world, placementPos);
        }
        return false;
    }
    
    public static DungeonRoom getRandomRoom(final Random rand) {
        return DungeonRoomRegistry.getRandomDungeonRoom(rand);
    }
}
