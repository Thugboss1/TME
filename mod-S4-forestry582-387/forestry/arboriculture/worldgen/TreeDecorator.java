// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import java.util.HashMap;
import java.util.ArrayList;
import forestry.api.arboriculture.IGrowthProvider;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.arboriculture.TreeManager;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.AlleleManager;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import forestry.core.utils.BlockUtil;
import java.util.Iterator;
import net.minecraft.world.biome.Biome;
import forestry.arboriculture.commands.TreeGenHelper;
import java.util.HashSet;
import net.minecraft.util.math.BlockPos;
import forestry.arboriculture.TreeConfig;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import forestry.api.arboriculture.ITree;
import java.util.Set;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import java.util.List;

public class TreeDecorator
{
    private static final List<IAlleleTreeSpecies> SPECIES;
    private static final Map<ResourceLocation, Set<ITree>> biomeCache;
    
    @SubscribeEvent
    public void decorateTrees(final DecorateBiomeEvent.Decorate event) {
        if (event.getType() == DecorateBiomeEvent.Decorate.EventType.TREE) {
            decorateTrees(event.getWorld(), event.getRand(), event.getPos().func_177958_n() + 8, event.getPos().func_177952_p() + 8);
        }
    }
    
    public static void decorateTrees(final World world, final Random rand, final int worldX, final int worldZ) {
        final float globalRarity = TreeConfig.getSpawnRarity(null);
        if (globalRarity <= 0.0f || !TreeConfig.isValidDimension(null, world.field_73011_w.getDimension())) {
            return;
        }
        if (TreeDecorator.biomeCache.isEmpty()) {
            generateBiomeCache(world, rand);
        }
        for (int tries = 0; tries < 4 + rand.nextInt(2); ++tries) {
            final int x = worldX + rand.nextInt(16);
            final int z = worldZ + rand.nextInt(16);
            BlockPos pos = new BlockPos(x, 0, z);
            final Biome biome = world.func_180494_b(pos);
            final Set<ITree> trees = TreeDecorator.biomeCache.computeIfAbsent(biome.getRegistryName(), k -> new HashSet());
            for (final ITree tree : trees) {
                final String treeUID = tree.getGenome().getPrimary().getUID();
                if (!TreeConfig.isValidDimension(treeUID, world.field_73011_w.getDimension())) {
                    continue;
                }
                final IAlleleTreeSpecies species = tree.getGenome().getPrimary();
                if (TreeConfig.getSpawnRarity(species.getUID()) * globalRarity < rand.nextFloat()) {
                    continue;
                }
                pos = getValidPos(world, x, z, tree);
                if (pos == null) {
                    continue;
                }
                if (species.getGrowthProvider().canSpawn(tree, world, pos) && TreeGenHelper.generateTree(tree, world, pos)) {
                    return;
                }
            }
        }
    }
    
    @Nullable
    private static BlockPos getValidPos(final World world, final int x, final int z, final ITree tree) {
        final BlockPos topPos = world.func_175645_m(new BlockPos(x, 0, z));
        if (topPos.func_177956_o() == 0) {
            return null;
        }
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(topPos);
        for (IBlockState blockState = world.func_180495_p((BlockPos)pos); BlockUtil.canReplace(blockState, world, (BlockPos)pos); blockState = world.func_180495_p((BlockPos)pos)) {
            pos.func_189536_c(EnumFacing.DOWN);
            if (pos.func_177956_o() <= 0) {
                return null;
            }
        }
        IBlockState blockState;
        if (tree instanceof IPlantable && blockState.func_177230_c().canSustainPlant(blockState, (IBlockAccess)world, (BlockPos)pos, EnumFacing.UP, (IPlantable)tree)) {
            return pos.func_177984_a();
        }
        return null;
    }
    
    private static List<IAlleleTreeSpecies> getSpecies() {
        if (!TreeDecorator.SPECIES.isEmpty()) {
            return TreeDecorator.SPECIES;
        }
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles(EnumTreeChromosome.SPECIES)) {
            if (allele instanceof IAlleleTreeSpecies) {
                final IAlleleTreeSpecies alleleTreeSpecies = (IAlleleTreeSpecies)allele;
                if (alleleTreeSpecies.getRarity() <= 0.0f) {
                    continue;
                }
                TreeDecorator.SPECIES.add(alleleTreeSpecies);
            }
        }
        return TreeDecorator.SPECIES;
    }
    
    private static void generateBiomeCache(final World world, final Random rand) {
        for (final IAlleleTreeSpecies species : getSpecies()) {
            final IAllele[] template = TreeManager.treeRoot.getTemplate(species);
            final ITreeGenome genome = TreeManager.treeRoot.templateAsGenome(template);
            final ITree tree = TreeManager.treeRoot.getTree(world, genome);
            final String treeUID = genome.getPrimary().getUID();
            final IGrowthProvider growthProvider = species.getGrowthProvider();
            for (final Biome biome : Biome.field_185377_q) {
                final Set<ITree> trees = TreeDecorator.biomeCache.computeIfAbsent(biome.getRegistryName(), k -> new HashSet());
                if (growthProvider.isBiomeValid(tree, biome) && TreeConfig.isValidBiome(treeUID, biome)) {
                    trees.add(tree);
                }
            }
        }
    }
    
    static {
        SPECIES = new ArrayList<IAlleleTreeSpecies>();
        biomeCache = new HashMap<ResourceLocation, Set<ITree>>();
    }
}
