// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import forestry.api.core.EnumTemperature;
import java.util.Iterator;
import net.minecraft.world.biome.Biome;
import forestry.api.core.EnumHumidity;
import forestry.core.utils.Log;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Collections;
import forestry.core.config.Config;
import forestry.apiculture.ModuleApiculture;
import net.minecraftforge.event.terraingen.TerrainGen;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;
import javax.annotation.Nullable;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;

public abstract class HiveDecorator
{
    @Nullable
    private static final PopulateChunkEvent.Populate.EventType EVENT_TYPE;
    
    public static void decorateHives(final IChunkGenerator chunkProvider, final World world, final Random rand, final int chunkX, final int chunkZ, final boolean hasVillageGenerated) {
        if (!TerrainGen.populate(chunkProvider, world, rand, chunkX, chunkZ, hasVillageGenerated, HiveDecorator.EVENT_TYPE)) {
            return;
        }
        decorateHives(world, rand, chunkX, chunkZ);
    }
    
    public static void decorateHives(final World world, final Random rand, final int chunkX, final int chunkZ) {
        final List<Hive> hives = ModuleApiculture.getHiveRegistry().getHives();
        if (Config.generateBeehivesDebug) {
            decorateHivesDebug(world, rand, chunkX, chunkZ, hives);
            return;
        }
        final int worldX = (chunkX << 4) + 8;
        final int worldZ = (chunkZ << 4) + 8;
        Collections.shuffle(hives, rand);
        for (int tries = 0; tries < hives.size() / 2; ++tries) {
            final int x = worldX + rand.nextInt(16);
            final int z = worldZ + rand.nextInt(16);
            final BlockPos pos = new BlockPos(x, 0, z);
            if (!world.func_175667_e(pos)) {
                Log.error("tried to generate a hive in an unloaded area.", new Object[0]);
                return;
            }
            final Biome biome = world.func_180494_b(pos);
            final EnumHumidity humidity = EnumHumidity.getFromValue(biome.func_76727_i());
            for (final Hive hive : hives) {
                if (hive.genChance() * Config.getBeehivesAmount() * hives.size() / 8.0 >= rand.nextFloat() * 100.0f && hive.isGoodBiome(biome) && hive.isGoodHumidity(humidity) && tryGenHive(world, rand, x, z, hive)) {
                    return;
                }
            }
        }
    }
    
    private static void decorateHivesDebug(final World world, final Random rand, final int chunkX, final int chunkZ, final List<Hive> hives) {
        final int worldX = (chunkX << 4) + 8;
        final int worldZ = (chunkZ << 4) + 8;
        final Biome biome = world.func_180494_b(new BlockPos(chunkX, 0, chunkZ));
        final EnumHumidity humidity = EnumHumidity.getFromValue(biome.func_76727_i());
        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                Collections.shuffle(hives, world.field_73012_v);
                for (final Hive hive : hives) {
                    if (hive.isGoodBiome(biome)) {
                        if (!hive.isGoodHumidity(humidity)) {
                            continue;
                        }
                        tryGenHive(world, rand, worldX + x, worldZ + z, hive);
                    }
                }
            }
        }
    }
    
    public static boolean tryGenHive(final World world, final Random rand, final int x, final int z, final Hive hive) {
        final BlockPos hivePos = hive.getPosForHive(world, x, z);
        if (hivePos == null) {
            return false;
        }
        if (!hive.canReplace(world, hivePos)) {
            return false;
        }
        final Biome biome = world.func_180494_b(hivePos);
        final EnumTemperature temperature = EnumTemperature.getFromValue(biome.func_180626_a(hivePos));
        return hive.isGoodTemperature(temperature) && hive.isValidLocation(world, hivePos) && setHive(world, rand, hivePos, hive);
    }
    
    private static boolean setHive(final World world, final Random rand, final BlockPos pos, final Hive hive) {
        final IBlockState hiveState = hive.getHiveBlockState();
        final Block hiveBlock = hiveState.func_177230_c();
        final boolean placed = world.func_180501_a(pos, hiveState, 2);
        if (!placed) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block placedBlock = state.func_177230_c();
        if (!Block.func_149680_a(hiveBlock, placedBlock)) {
            return false;
        }
        hiveBlock.func_176213_c(world, pos, state);
        if (!Config.generateBeehivesDebug) {
            hive.postGen(world, rand, pos);
        }
        if (Config.logHivePlacement) {
            Log.info("Placed {} at {}", hive, pos);
        }
        return true;
    }
    
    static {
        EVENT_TYPE = (PopulateChunkEvent.Populate.EventType)EnumHelper.addEnum((Class)PopulateChunkEvent.Populate.EventType.class, "FORESTRY_HIVES", new Class[0], new Object[0]);
    }
}
