// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.ParticleRender;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockSnow;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import forestry.core.utils.VectUtil;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;

public class AlleleEffectSnowing extends AlleleEffectThrottled
{
    public AlleleEffectSnowing() {
        super("snowing", false, 20, true, true);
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
                final Vec3i area = AlleleEffect.getModifiedArea(genome, housing);
                final Vec3i offset = (Vec3i)VectUtil.scale(area, -0.5f);
                for (int i = 0; i < 1; ++i) {
                    final BlockPos randomPos = VectUtil.getRandomPositionInArea(world.field_73012_v, area);
                    final BlockPos posBlock = randomPos.func_177971_a((Vec3i)housing.getCoordinates()).func_177971_a(offset);
                    if (world.func_175667_e(posBlock) && world.isSideSolid(posBlock.func_177977_b(), EnumFacing.UP, false)) {
                        final IBlockState state = world.func_180495_p(posBlock);
                        final Block block = state.func_177230_c();
                        if (block == Blocks.field_150431_aC) {
                            final Integer layers = (Integer)state.func_177229_b((IProperty)BlockSnow.field_176315_a);
                            if (layers < 7) {
                                final IBlockState moreSnow = state.func_177226_a((IProperty)BlockSnow.field_176315_a, (Comparable)(layers + 1));
                                world.func_175656_a(posBlock, moreSnow);
                            }
                            else {
                                world.func_175656_a(posBlock, Blocks.field_150433_aE.func_176223_P());
                            }
                        }
                        else if (block.func_176200_f((IBlockAccess)world, posBlock)) {
                            world.func_175656_a(posBlock, Blocks.field_150431_aC.func_176223_P());
                        }
                    }
                }
                return storedData;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IEffectData doFX(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        if (housing.getWorldObj().field_73012_v.nextInt(3) == 0) {
            final Vec3i area = AlleleEffect.getModifiedArea(genome, housing);
            final Vec3i offset = (Vec3i)VectUtil.scale(area, -0.5f);
            final BlockPos coordinates = housing.getCoordinates();
            final World world = housing.getWorldObj();
            final BlockPos spawn = VectUtil.getRandomPositionInArea(world.field_73012_v, area).func_177971_a((Vec3i)coordinates).func_177971_a(offset);
            ParticleRender.addEntitySnowFX(world, spawn.func_177958_n(), spawn.func_177956_o(), spawn.func_177952_p());
            return storedData;
        }
        return super.doFX(genome, storedData, housing);
    }
}
