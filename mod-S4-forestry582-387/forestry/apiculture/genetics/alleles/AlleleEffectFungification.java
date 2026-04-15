// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics.alleles;

import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.utils.VectUtil;
import net.minecraft.util.math.Vec3i;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.core.genetics.EffectData;
import forestry.api.genetics.IEffectData;

public class AlleleEffectFungification extends AlleleEffectThrottled
{
    private static final int MAX_BLOCK_FIND_TRIES = 10;
    private static final int ENTITY_THROTTLE = 6;
    
    public AlleleEffectFungification() {
        super("mycophilic", true, 20, false, false);
    }
    
    @Override
    public IEffectData validateStorage(final IEffectData storedData) {
        if (storedData instanceof EffectData && ((EffectData)storedData).getIntSize() == 2) {
            return storedData;
        }
        return new EffectData(2, 0);
    }
    
    public IEffectData doEffectThrottled(final IBeeGenome genome, final IEffectData storedData, final IBeeHousing housing) {
        this.doBlockEffect(genome, housing);
        int entityThrottle = storedData.getInteger(1);
        if (entityThrottle >= 6) {
            doEntityEffect(genome, housing);
            entityThrottle = 0;
        }
        else {
            ++entityThrottle;
        }
        storedData.setInteger(1, entityThrottle);
        return storedData;
    }
    
    private void doBlockEffect(final IBeeGenome genome, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        final BlockPos housingCoordinates = housing.getCoordinates();
        final Vec3i area = AlleleEffect.getModifiedArea(genome, housing);
        final Vec3i halfArea = new Vec3i(area.func_177958_n() / 2, area.func_177956_o() / 2, area.func_177952_p() / 2);
        for (int attempt = 0; attempt < 10; ++attempt) {
            final BlockPos pos = VectUtil.getRandomPositionInArea(world.field_73012_v, area).func_177973_b(halfArea).func_177971_a((Vec3i)housingCoordinates);
            if (world.func_175667_e(pos)) {
                final IBlockState blockState = world.func_180495_p(pos);
                if (convertToMycelium(world, blockState, pos)) {
                    return;
                }
                if (growGiantMushroom(world, blockState, pos)) {
                    return;
                }
            }
        }
    }
    
    private static void doEntityEffect(final IBeeGenome genome, final IBeeHousing housing) {
        final List<EntityCow> cows = AlleleEffect.getEntitiesInRange(genome, housing, EntityCow.class);
        for (final EntityCow cow : cows) {
            if (convertCowToMooshroom(cow)) {
                return;
            }
        }
    }
    
    private static boolean convertToMycelium(final World world, final IBlockState blockState, final BlockPos pos) {
        final Block block = blockState.func_177230_c();
        if (block == Blocks.field_150349_c || (block == Blocks.field_150346_d && world.func_175710_j(pos))) {
            world.func_175656_a(pos, Blocks.field_150391_bh.func_176223_P());
            return true;
        }
        return false;
    }
    
    private static boolean growGiantMushroom(final World world, final IBlockState blockState, final BlockPos pos) {
        final Block block = blockState.func_177230_c();
        if (block instanceof BlockMushroom) {
            final BlockMushroom mushroom = (BlockMushroom)block;
            mushroom.func_176485_d(world, pos, blockState, world.field_73012_v);
            return true;
        }
        return false;
    }
    
    private static boolean convertCowToMooshroom(final EntityCow cow) {
        if (cow instanceof EntityMooshroom) {
            return false;
        }
        final World world = cow.field_70170_p;
        cow.func_70106_y();
        final EntityMooshroom mooshroom = new EntityMooshroom(world);
        mooshroom.func_70012_b(cow.field_70165_t, cow.field_70163_u, cow.field_70161_v, cow.field_70177_z, cow.field_70125_A);
        mooshroom.func_70606_j(cow.func_110143_aJ());
        mooshroom.field_70761_aq = cow.field_70761_aq;
        world.func_72838_d((Entity)mooshroom);
        world.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, cow.field_70165_t, cow.field_70163_u + cow.field_70131_O / 2.0f, cow.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        return true;
    }
}
