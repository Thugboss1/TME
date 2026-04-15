// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.IGrowable;
import java.util.Random;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;

public class AlleleEffectFertile extends AlleleEffectThrottled
{
    private static final int MAX_BLOCK_FIND_TRIES = 5;
    
    public AlleleEffectFertile() {
        super("fertile", false, 6, true, false);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final BlockPos housingCoordinates = housing.getCoordinates();
        final Vec3i area = AlleleEffect.getModifiedArea(genome, housing);
        int blockX = getRandomOffset(world.field_73012_v, housingCoordinates.func_177958_n(), area.func_177958_n());
        int blockZ = getRandomOffset(world.field_73012_v, housingCoordinates.func_177952_p(), area.func_177952_p());
        final int blockMaxY = housingCoordinates.func_177956_o() + area.func_177956_o() / 2 + 1;
        final int blockMinY = housingCoordinates.func_177956_o() - area.func_177956_o() / 2 - 1;
        for (int attempt = 0; attempt < 5; ++attempt) {
            if (world.func_72863_F().func_186026_b(blockX >> 4, blockZ >> 4) != null) {
                if (tryTickColumn(world, blockX, blockZ, blockMaxY, blockMinY)) {
                    break;
                }
                blockX = getRandomOffset(world.field_73012_v, housingCoordinates.func_177958_n(), area.func_177958_n());
                blockZ = getRandomOffset(world.field_73012_v, housingCoordinates.func_177952_p(), area.func_177952_p());
            }
        }
        return storedData;
    }
    
    private static int getRandomOffset(final Random random, final int centrePos, final int offset) {
        return centrePos + random.nextInt(offset) - offset / 2;
    }
    
    private static boolean tryTickColumn(final World world, final int x, final int z, final int maxY, final int minY) {
        for (int y = maxY; y >= minY; --y) {
            final Block block = world.func_180495_p(new BlockPos(x, y, z)).func_177230_c();
            if (block.func_149653_t() && (block instanceof IGrowable || block instanceof IPlantable)) {
                world.func_175684_a(new BlockPos(x, y, z), block, 5);
                return true;
            }
        }
        return false;
    }
}
