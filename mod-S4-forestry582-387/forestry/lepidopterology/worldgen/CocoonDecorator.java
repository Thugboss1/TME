// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.worldgen;

import net.minecraftforge.common.util.EnumHelper;
import forestry.core.utils.BlockUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.lepidopterology.tiles.TileCocoon;
import net.minecraft.block.Block;
import java.util.Set;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.util.math.BlockPos;
import forestry.lepidopterology.ModuleLepidopterology;
import java.util.Iterator;
import forestry.api.lepidopterology.IButterfly;
import java.util.List;
import java.util.Collections;
import forestry.api.lepidopterology.ButterflyManager;
import net.minecraftforge.event.terraingen.TerrainGen;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;

public abstract class CocoonDecorator
{
    private static final PopulateChunkEvent.Populate.EventType EVENT_TYPE;
    
    public static void decorateCocoons(final IChunkGenerator chunkProvider, final World world, final Random rand, final int chunkX, final int chunkZ, final boolean hasVillageGenerated) {
        if (!TerrainGen.populate(chunkProvider, world, rand, chunkX, chunkZ, hasVillageGenerated, CocoonDecorator.EVENT_TYPE)) {
            return;
        }
        decorateCocoons(world, rand, chunkX, chunkZ);
    }
    
    public static void decorateCocoons(final World world, final Random rand, final int chunkX, final int chunkZ) {
        final List<IButterfly> butterflys = ButterflyManager.butterflyRoot.getIndividualTemplates();
        Collections.shuffle(butterflys, rand);
        for (final IButterfly butterfly : butterflys) {
            if (genCocoon(world, rand, chunkX, chunkZ, butterfly)) {
                return;
            }
        }
    }
    
    public static boolean genCocoon(final World world, final Random rand, final int chunkX, final int chunkZ, final IButterfly butterfly) {
        if (butterfly.getGenome().getPrimary().getRarity() * ModuleLepidopterology.getGenerateCocoonsAmount() < rand.nextFloat() * 100.0f) {
            return false;
        }
        final int worldX = chunkX * 16;
        final int worldZ = chunkZ * 16;
        final Biome biome = world.func_180494_b(new BlockPos(worldX, 0, worldZ));
        final Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
        final Set<BiomeDictionary.Type> speciesTypes = butterfly.getGenome().getPrimary().getSpawnBiomes();
        boolean biomeTypesGood = false;
        for (final BiomeDictionary.Type type : types) {
            if (speciesTypes.isEmpty() || speciesTypes.contains(type)) {
                biomeTypesGood = true;
            }
        }
        if (!biomeTypesGood) {
            return false;
        }
        for (int tries = 0; tries < 4; ++tries) {
            final int x = worldX + rand.nextInt(16);
            final int z = worldZ + rand.nextInt(16);
            if (tryGenCocoon(world, x, z, butterfly)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean tryGenCocoon(final World world, final int x, final int z, final IButterfly butterfly) {
        final int y = getYForCocoon(world, x, z);
        return y >= 0 && isValidLocation(world, new BlockPos(x, y, z)) && setCocoon(world, new BlockPos(x, y, z), butterfly);
    }
    
    private static boolean setCocoon(final World world, final BlockPos pos, final IButterfly butterfly) {
        final Block cocoonBlock = ModuleLepidopterology.getBlocks().solidCocoon;
        final boolean placed = world.func_180501_a(pos, cocoonBlock.func_176223_P(), 2);
        if (!placed) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (!Block.func_149680_a(cocoonBlock, state.func_177230_c())) {
            return false;
        }
        final TileCocoon cocoon = TileUtil.getTile((IBlockAccess)world, pos, TileCocoon.class);
        if (cocoon != null) {
            cocoon.setCaterpillar(butterfly);
            cocoonBlock.func_176213_c(world, pos, state);
            world.func_175704_b(pos, pos);
            return true;
        }
        return false;
    }
    
    private static int getYForCocoon(final World world, final int x, final int z) {
        final int y = world.func_175645_m(new BlockPos(x, 0, z)).func_177956_o() - 1;
        BlockPos pos = new BlockPos(x, y, z);
        IBlockState blockState = world.func_180495_p(pos);
        if (!blockState.func_177230_c().isLeaves(blockState, (IBlockAccess)world, pos)) {
            return -1;
        }
        do {
            pos = pos.func_177977_b();
            blockState = world.func_180495_p(pos);
        } while (blockState.func_177230_c().isLeaves(blockState, (IBlockAccess)world, pos));
        return y;
    }
    
    public static boolean isValidLocation(final World world, final BlockPos pos) {
        final BlockPos posAbove = pos.func_177984_a();
        final IBlockState blockStateAbove = world.func_180495_p(posAbove);
        final Block blockAbove = blockStateAbove.func_177230_c();
        if (!blockAbove.isLeaves(blockStateAbove, (IBlockAccess)world, posAbove)) {
            return false;
        }
        final BlockPos posBelow = pos.func_177977_b();
        final IBlockState blockStateBelow = world.func_180495_p(posBelow);
        return BlockUtil.canReplace(blockStateBelow, world, posBelow);
    }
    
    static {
        EVENT_TYPE = (PopulateChunkEvent.Populate.EventType)EnumHelper.addEnum((Class)PopulateChunkEvent.Populate.EventType.class, "FORESTRY_COCOONS", new Class[0], new Object[0]);
    }
}
