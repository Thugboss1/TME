// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import net.minecraft.block.Block;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.Vec3i;
import forestry.core.utils.VectUtil;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;

public class AlleleEffectGlacial extends AlleleEffectThrottled
{
    public AlleleEffectGlacial() {
        super("glacial", false, 200, true, false);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final EnumTemperature temp = housing.getTemperature();
        switch (temp) {
            case HELLISH:
            case HOT:
            case WARM: {
                return storedData;
            }
            default: {
                final Vec3i area = genome.getTerritory();
                final Vec3i offset = (Vec3i)VectUtil.scale(area, -0.5f);
                final BlockPos housingCoords = housing.getCoordinates();
                for (int i = 0; i < 10; ++i) {
                    final BlockPos randomPos = VectUtil.getRandomPositionInArea(world.field_73012_v, area);
                    final BlockPos posBlock = VectUtil.add((Vec3i)randomPos, (Vec3i)housingCoords, offset);
                    if (world.func_175667_e(posBlock)) {
                        final Block block = world.func_180495_p(posBlock).func_177230_c();
                        if (block == Blocks.field_150355_j && world.func_175623_d(new BlockPos(posBlock.func_177958_n(), posBlock.func_177956_o() + 1, posBlock.func_177952_p()))) {
                            world.func_175656_a(posBlock, Blocks.field_150432_aD.func_176223_P());
                        }
                    }
                }
                return storedData;
            }
        }
    }
}
