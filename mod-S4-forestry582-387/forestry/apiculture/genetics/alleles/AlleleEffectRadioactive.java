// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import forestry.core.utils.DamageSourceForestry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.core.utils.BlockUtil;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.apiculture.blocks.BlockAlveary;
import net.minecraft.util.math.Vec3i;
import forestry.core.utils.VectUtil;
import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.BeeManager;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.util.DamageSource;

public class AlleleEffectRadioactive extends AlleleEffectThrottled
{
    private static final DamageSource damageSourceBeeRadioactive;
    
    public AlleleEffectRadioactive() {
        super("radioactive", true, 40, false, true);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        this.harmEntities(genome, housing);
        return destroyEnvironment(genome, storedData, housing);
    }
    
    private void harmEntities(final IBeeGenome genome, final IBeeHousing housing) {
        final List<EntityLivingBase> entities = AlleleEffect.getEntitiesInRange(genome, housing, EntityLivingBase.class);
        for (final EntityLivingBase entity : entities) {
            int damage = 8;
            final int count = BeeManager.armorApiaristHelper.wearsItems(entity, this.getUID(), true);
            damage -= count * 2;
            if (damage <= 0) {
                continue;
            }
            entity.func_70097_a(AlleleEffectRadioactive.damageSourceBeeRadioactive, (float)damage);
        }
    }
    
    private static IEffectData destroyEnvironment(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final Random rand = world.field_73012_v;
        final Vec3i area = (Vec3i)VectUtil.scale(genome.getTerritory(), 2.0f);
        final Vec3i offset = (Vec3i)VectUtil.scale(area, -0.5f);
        final BlockPos posHousing = housing.getCoordinates();
        for (int i = 0; i < 20; ++i) {
            final BlockPos randomPos = VectUtil.getRandomPositionInArea(rand, area);
            BlockPos posBlock = randomPos.func_177971_a((Vec3i)posHousing);
            posBlock = posBlock.func_177971_a(offset);
            if (posBlock.func_177956_o() > 1) {
                if (posBlock.func_177956_o() < world.func_72940_L()) {
                    if (posBlock.func_177958_n() != posHousing.func_177958_n() || posBlock.func_177952_p() != posHousing.func_177952_p() || posBlock.func_177956_o() > posHousing.func_177956_o()) {
                        if (world.func_175667_e(posBlock)) {
                            if (!world.func_175623_d(posBlock)) {
                                final IBlockState blockState = world.func_180495_p(posBlock);
                                final Block block = blockState.func_177230_c();
                                if (!(block instanceof BlockAlveary)) {
                                    final TileEntity tile = TileUtil.getTile((IBlockAccess)world, posBlock);
                                    if (!(tile instanceof IBeeHousing)) {
                                        if (blockState.func_185887_b(world, posBlock) >= 0.0f) {
                                            BlockUtil.setBlockToAirWithSound(world, posBlock, blockState);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return storedData;
    }
    
    static {
        damageSourceBeeRadioactive = new DamageSourceForestry("bee.radioactive");
    }
}
