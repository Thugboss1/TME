// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.structures;

import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;

public class DungeonTester
{
    public static void testDungeonGeneration(final WorldServer world, final BlockPos pos) {
    }
    
    public static void testDungeonElementWithOutput(final WorldServer world, final BlockPos pos) {
        Dungeon.placeStructureAtPosition(new Random(), world, pos);
    }
}
