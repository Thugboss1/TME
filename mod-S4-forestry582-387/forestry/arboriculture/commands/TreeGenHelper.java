// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.commands;

import java.util.Iterator;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.genetics.AlleleManager;
import net.minecraft.block.state.IBlockState;
import forestry.core.worldgen.WorldGenBase;
import forestry.core.utils.BlockUtil;
import net.minecraft.world.World;
import forestry.core.commands.SpeciesNotFoundException;
import forestry.api.arboriculture.ITree;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;

public final class TreeGenHelper
{
    public static WorldGenerator getWorldGen(final String treeName, final EntityPlayer player, final BlockPos pos) throws SpeciesNotFoundException {
        final ITreeGenome treeGenome = getTreeGenome(treeName);
        final ITree tree = TreeManager.treeRoot.getTree(player.field_70170_p, treeGenome);
        return tree.getTreeGenerator(player.field_70170_p, pos, true);
    }
    
    public static boolean generateTree(final WorldGenerator gen, final World world, BlockPos pos) {
        if (pos.func_177956_o() > 0 && world.func_175623_d(pos.func_177977_b())) {
            pos = BlockUtil.getNextSolidDownPos(world, pos);
        }
        else {
            pos = BlockUtil.getNextReplaceableUpPos(world, pos);
        }
        if (pos == null) {
            return false;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        if (!BlockUtil.canPlaceTree(blockState, world, pos)) {
            return false;
        }
        if (gen instanceof WorldGenBase) {
            return ((WorldGenBase)gen).generate(world, world.field_73012_v, pos, true);
        }
        return gen.func_180709_b(world, world.field_73012_v, pos);
    }
    
    public static boolean generateTree(final ITree tree, final World world, final BlockPos pos) {
        final WorldGenerator gen = tree.getTreeGenerator(world, pos, true);
        final IBlockState blockState = world.func_180495_p(pos);
        if (!BlockUtil.canPlaceTree(blockState, world, pos)) {
            return false;
        }
        if (gen instanceof WorldGenBase) {
            return ((WorldGenBase)gen).generate(world, world.field_73012_v, pos, true);
        }
        return gen.func_180709_b(world, world.field_73012_v, pos);
    }
    
    private static ITreeGenome getTreeGenome(final String speciesName) throws SpeciesNotFoundException {
        IAlleleTreeSpecies species = null;
        for (final String uid : AlleleManager.alleleRegistry.getRegisteredAlleles().keySet()) {
            if (!uid.equals(speciesName)) {
                continue;
            }
            final IAllele allele = AlleleManager.alleleRegistry.getAllele(uid);
            if (allele instanceof IAlleleTreeSpecies) {
                species = (IAlleleTreeSpecies)allele;
                break;
            }
        }
        if (species == null) {
            for (final IAllele allele2 : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
                if (allele2 instanceof IAlleleTreeSpecies && allele2.getAlleleName().replaceAll("\\s", "").equals(speciesName)) {
                    species = (IAlleleTreeSpecies)allele2;
                    break;
                }
            }
        }
        if (species == null) {
            throw new SpeciesNotFoundException(speciesName);
        }
        final IAllele[] template = TreeManager.treeRoot.getTemplate(species);
        return TreeManager.treeRoot.templateAsGenome(template);
    }
}
