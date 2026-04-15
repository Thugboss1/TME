// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gen;

import net.minecraft.util.EnumFacing;
import forestry.core.utils.VectUtil;
import net.minecraft.util.math.Vec3i;
import forestry.core.worldgen.WorldGenHelper;
import net.minecraft.util.math.BlockPos;
import forestry.arboriculture.worldgen.ITreeBlockType;
import net.minecraft.world.World;
import java.util.Random;

public class WorldGenUtils
{
    public static int randBetween(final Random rand, final int a, final int b) {
        return a + rand.nextInt(b - a);
    }
    
    public static float randBetween(final Random rand, final float a, final float b) {
        return a + rand.nextFloat() * (b - a);
    }
    
    public static void generateCylinderFromTreeStartPos(final World world, final Random rand, final ITreeBlockType block, final BlockPos startPos, final int girth, final float radius, final int height, final float bushiness, final WorldGenHelper.EnumReplaceMode replace) {
        generateCylinderFromPos(world, rand, block, startPos.func_177982_a(girth / 2, 0, girth / 2), radius, height, bushiness, replace);
    }
    
    public static void generateCylinderFromPos(final World world, final Random rand, final ITreeBlockType block, final BlockPos center, final float radius, final int height, final float bushiness, final WorldGenHelper.EnumReplaceMode replace) {
        final BlockPos start = new BlockPos((double)(center.func_177958_n() - radius), (double)center.func_177956_o(), (double)(center.func_177952_p() - radius));
        for (int x = 0; x < radius * 2.0f + 1.0f; ++x) {
            for (int y = height - 1; y >= 0; --y) {
                for (int z = 0; z < radius * 2.0f + 1.0f; ++z) {
                    final BlockPos position = start.func_177982_a(x, y, z);
                    final Vec3i treeCenter = new Vec3i(center.func_177958_n(), position.func_177956_o(), center.func_177952_p());
                    if (position.func_177951_i(treeCenter) <= radius * radius + 0.01 && (position.func_177951_i(treeCenter) < radius * radius - 0.25f || rand.nextFloat() >= bushiness)) {
                        final EnumFacing direction = VectUtil.direction((Vec3i)position, treeCenter);
                        block.setDirection(direction);
                        WorldGenHelper.addBlock(world, position, block, replace);
                    }
                }
            }
        }
    }
}
