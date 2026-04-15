// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Map;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Rotation;
import net.minecraft.util.Mirror;

public class DungeonUtil
{
    public static EnumFacing rotate(final Mirror mirror, final Rotation rotation, final EnumFacing original) {
        return rotation.func_185831_a(mirror.func_185803_b(original));
    }
    
    public static EnumFacing reverseRotate(final Mirror mirror, final Rotation rotation, final EnumFacing original) {
        return mirror.func_185803_b(getOppositeRotation(rotation).func_185831_a(original));
    }
    
    public static EnumFacing getFacingForSettings(final PlacementSettings settings, final EnumFacing original) {
        return rotate(settings.func_186212_b(), settings.func_186215_c(), original);
    }
    
    public static Rotation getOppositeRotation(final Rotation rotation) {
        switch (rotation) {
            case CLOCKWISE_90: {
                return Rotation.COUNTERCLOCKWISE_90;
            }
            case COUNTERCLOCKWISE_90: {
                return Rotation.CLOCKWISE_90;
            }
            default: {
                return rotation;
            }
        }
    }
    
    public static void addRoom(final Map<EnumFacing, List<BlockPos>> doorMap, final EnumFacing facing, final BlockPos offsetPos) {
        if (doorMap.containsKey(facing)) {
            doorMap.get(facing).add(offsetPos);
        }
        else {
            final List<BlockPos> doorList = new ArrayList<BlockPos>();
            doorList.add(offsetPos);
            doorMap.put(facing, doorList);
        }
    }
}
