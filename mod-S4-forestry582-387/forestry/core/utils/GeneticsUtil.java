// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import forestry.api.genetics.IMutation;
import forestry.api.genetics.IAllele;
import java.util.Set;
import java.util.HashSet;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.ISpeciesType;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.TreeManager;
import forestry.core.genetics.ItemGE;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import forestry.api.genetics.AlleleManager;
import forestry.api.arboriculture.ITree;
import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.ISpeciesRootPollinatable;
import forestry.api.genetics.IPollinatable;
import forestry.api.genetics.ICheckPollinatable;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.lepidopterology.IButterflyNursery;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.lepidopterology.IButterfly;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.arboriculture.ArboricultureCapabilities;
import forestry.api.core.IArmorNaturalist;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;

public class GeneticsUtil
{
    public static boolean hasNaturalistEye(final EntityPlayer player) {
        final ItemStack armorItemStack = player.func_184582_a(EntityEquipmentSlot.HEAD);
        if (armorItemStack.func_190926_b()) {
            return false;
        }
        final Item armorItem = armorItemStack.func_77973_b();
        IArmorNaturalist armorNaturalist;
        if (armorItem instanceof IArmorNaturalist) {
            armorNaturalist = (IArmorNaturalist)armorItem;
        }
        else {
            if (!armorItemStack.hasCapability((Capability)ArboricultureCapabilities.ARMOR_NATURALIST, (EnumFacing)null)) {
                return false;
            }
            armorNaturalist = (IArmorNaturalist)armorItemStack.getCapability((Capability)ArboricultureCapabilities.ARMOR_NATURALIST, (EnumFacing)null);
        }
        return armorNaturalist != null && armorNaturalist.canSeePollination(player, armorItemStack, true);
    }
    
    public static boolean canNurse(final IButterfly butterfly, final World world, final BlockPos pos) {
        final IButterflyNursery tile = TileUtil.getTile((IBlockAccess)world, pos, IButterflyNursery.class);
        return tile != null && tile.canNurse(butterfly);
    }
    
    @Nullable
    public static ICheckPollinatable getCheckPollinatable(final World world, final BlockPos pos) {
        final IPollinatable tile = TileUtil.getTile((IBlockAccess)world, pos, IPollinatable.class);
        if (tile != null) {
            return tile;
        }
        final IIndividual pollen = getPollen(world, pos);
        if (pollen != null) {
            final ISpeciesRoot root = pollen.getGenome().getSpeciesRoot();
            if (root instanceof ISpeciesRootPollinatable) {
                return ((ISpeciesRootPollinatable)root).createPollinatable(pollen);
            }
        }
        return null;
    }
    
    @Nullable
    public static IPollinatable getOrCreatePollinatable(@Nullable final GameProfile owner, final World world, final BlockPos pos, final boolean convertVanilla) {
        IPollinatable pollinatable = TileUtil.getTile((IBlockAccess)world, pos, IPollinatable.class);
        if (pollinatable == null && convertVanilla) {
            final IIndividual pollen = getPollen(world, pos);
            if (pollen != null) {
                final ISpeciesRoot root = pollen.getGenome().getSpeciesRoot();
                if (root instanceof ISpeciesRootPollinatable) {
                    final ISpeciesRootPollinatable rootPollinatable = (ISpeciesRootPollinatable)root;
                    pollinatable = rootPollinatable.tryConvertToPollinatable(owner, world, pos, pollen);
                }
            }
        }
        return pollinatable;
    }
    
    @Nullable
    public static IButterflyNursery getOrCreateNursery(@Nullable final GameProfile gameProfile, final World world, final BlockPos pos, final boolean convertVanilla) {
        IButterflyNursery nursery = getNursery(world, pos);
        if (nursery == null && convertVanilla) {
            final IIndividual pollen = getPollen(world, pos);
            if (pollen instanceof ITree) {
                final ITree treeLeave = (ITree)pollen;
                if (treeLeave.setLeaves(world, gameProfile, pos)) {
                    nursery = getNursery(world, pos);
                }
            }
        }
        return nursery;
    }
    
    public static boolean canCreateNursery(final World world, final BlockPos pos) {
        final IIndividual pollen = getPollen(world, pos);
        return pollen != null && pollen instanceof ITree;
    }
    
    @Nullable
    public static IButterflyNursery getNursery(final World world, final BlockPos pos) {
        return TileUtil.getTile((IBlockAccess)world, pos, IButterflyNursery.class);
    }
    
    @Nullable
    public static IIndividual getPollen(final World world, final BlockPos pos) {
        if (!world.func_175667_e(pos)) {
            return null;
        }
        final ICheckPollinatable checkPollinatable = TileUtil.getTile((IBlockAccess)world, pos, ICheckPollinatable.class);
        if (checkPollinatable != null) {
            return checkPollinatable.getPollen();
        }
        final IBlockState blockState = world.func_180495_p(pos);
        for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
            final IIndividual individual = root.translateMember(blockState);
            if (individual != null) {
                return individual;
            }
        }
        return null;
    }
    
    @Nullable
    public static IIndividual getGeneticEquivalent(final ItemStack itemStack) {
        final Item item = itemStack.func_77973_b();
        if (item instanceof ItemGE) {
            return ((ItemGE)item).getIndividual(itemStack);
        }
        for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
            final IIndividual individual = root.translateMember(itemStack);
            if (individual != null) {
                return individual;
            }
        }
        return null;
    }
    
    public static ItemStack convertToGeneticEquivalent(final ItemStack foreign) {
        if (AlleleManager.alleleRegistry.getSpeciesRoot(foreign) == null) {
            final IIndividual individual = getGeneticEquivalent(foreign);
            if (individual != null) {
                final ItemStack equivalent = TreeManager.treeRoot.getMemberStack(individual, EnumGermlingType.SAPLING);
                equivalent.func_190920_e(foreign.func_190916_E());
                return equivalent;
            }
        }
        return foreign;
    }
    
    public static int getResearchComplexity(final IAlleleSpecies species, final IChromosomeType speciesChromosome) {
        return 1 + getGeneticAdvancement(species, new HashSet<IAlleleSpecies>(), speciesChromosome);
    }
    
    private static int getGeneticAdvancement(final IAlleleSpecies species, final Set<IAlleleSpecies> exclude, final IChromosomeType speciesChromosome) {
        int highest = 0;
        exclude.add(species);
        for (final IMutation mutation : species.getRoot().getPaths(species, speciesChromosome)) {
            highest = getHighestAdvancement(mutation.getAllele0(), highest, exclude, speciesChromosome);
            highest = getHighestAdvancement(mutation.getAllele1(), highest, exclude, speciesChromosome);
        }
        return 1 + highest;
    }
    
    private static int getHighestAdvancement(final IAlleleSpecies mutationSpecies, final int highest, final Set<IAlleleSpecies> exclude, final IChromosomeType speciesChromosome) {
        if (exclude.contains(mutationSpecies) || AlleleManager.alleleRegistry.isBlacklisted(mutationSpecies.getUID())) {
            return highest;
        }
        final int otherAdvance = getGeneticAdvancement(mutationSpecies, exclude, speciesChromosome);
        return (otherAdvance > highest) ? otherAdvance : highest;
    }
}
