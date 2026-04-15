// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import net.minecraft.world.IBlockAccess;
import java.util.Stack;
import java.util.HashSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockOldLog;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import forestry.api.farming.ICrop;
import java.util.Collection;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import forestry.farming.logic.farmables.FarmableCocoa;
import forestry.api.farming.IFarmProperties;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import forestry.api.farming.IFarmable;

public class FarmLogicCocoa extends FarmLogic
{
    private final IFarmable cocoa;
    private final Map<BlockPos, Integer> lastExtentsCultivation;
    private final Map<BlockPos, Integer> lastExtentsHarvest;
    
    public FarmLogicCocoa(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
        this.cocoa = new FarmableCocoa();
        this.lastExtentsCultivation = new HashMap<BlockPos, Integer>();
        this.lastExtentsHarvest = new HashMap<BlockPos, Integer>();
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack(Items.field_151100_aR, 1, 3);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.cocoa";
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 120;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(20.0f * hydrationModifier);
    }
    
    @Override
    public boolean isAcceptedResource(final ItemStack itemstack) {
        return false;
    }
    
    @Override
    public boolean isAcceptedGermling(final ItemStack itemstack) {
        return this.cocoa.isGermling(itemstack);
    }
    
    @Override
    public boolean isAcceptedWindfall(final ItemStack stack) {
        return false;
    }
    
    @Override
    public NonNullList<ItemStack> collect(final World world, final IFarmHousing farmHousing) {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public boolean cultivate(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        if (!this.lastExtentsCultivation.containsKey(pos)) {
            this.lastExtentsCultivation.put(pos, 0);
        }
        int lastExtent = this.lastExtentsCultivation.get(pos);
        if (lastExtent > extent) {
            lastExtent = 0;
        }
        final BlockPos position = this.translateWithOffset(pos.func_177984_a(), direction, lastExtent);
        final boolean result = this.tryPlantingCocoa(world, farmHousing, position, direction);
        ++lastExtent;
        this.lastExtentsCultivation.put(pos, lastExtent);
        return result;
    }
    
    @Override
    public Collection<ICrop> harvest(final World world, final BlockPos pos, final FarmDirection direction, final int extent) {
        if (!this.lastExtentsHarvest.containsKey(pos)) {
            this.lastExtentsHarvest.put(pos, 0);
        }
        int lastExtent = this.lastExtentsHarvest.get(pos);
        if (lastExtent > extent) {
            lastExtent = 0;
        }
        final BlockPos position = this.translateWithOffset(pos.func_177984_a(), direction, lastExtent);
        final Collection<ICrop> crops = this.getHarvestBlocks(world, position);
        ++lastExtent;
        this.lastExtentsHarvest.put(pos, lastExtent);
        return crops;
    }
    
    private boolean tryPlantingCocoa(final World world, final IFarmHousing farmHousing, final BlockPos position, final FarmDirection farmDirection) {
        final BlockPos.MutableBlockPos current = new BlockPos.MutableBlockPos(position);
        for (IBlockState blockState = world.func_180495_p((BlockPos)current); isJungleTreeTrunk(blockState); blockState = world.func_180495_p((BlockPos)current)) {
            for (final EnumFacing direction : EnumFacing.field_176754_o) {
                final BlockPos candidate = new BlockPos(current.func_177958_n() + direction.func_82601_c(), current.func_177956_o(), current.func_177952_p() + direction.func_82599_e());
                if (world.func_175667_e(candidate) && world.func_175623_d(candidate)) {
                    return farmHousing.plantGermling(this.cocoa, world, candidate, farmDirection);
                }
            }
            current.func_189536_c(EnumFacing.UP);
            if (current.func_177956_o() - position.func_177956_o() > 1) {
                break;
            }
        }
        return false;
    }
    
    private static boolean isJungleTreeTrunk(final IBlockState blockState) {
        final Block block = blockState.func_177230_c();
        return block == Blocks.field_150364_r && blockState.func_177229_b((IProperty)BlockOldLog.field_176301_b) == BlockPlanks.EnumType.JUNGLE;
    }
    
    private Collection<ICrop> getHarvestBlocks(final World world, final BlockPos position) {
        final Set<BlockPos> seen = new HashSet<BlockPos>();
        final Stack<ICrop> crops = new Stack<ICrop>();
        final IBlockState blockState = world.func_180495_p(position);
        final Block block = blockState.func_177230_c();
        ICrop crop = null;
        if (!block.isWood((IBlockAccess)world, position)) {
            crop = this.cocoa.getCropAt(world, position, blockState);
            if (crop == null) {
                return crops;
            }
        }
        if (crop != null) {
            crops.add(crop);
        }
        final List<BlockPos> candidates = this.processHarvestBlock(world, crops, seen, position, position);
        final List<BlockPos> temp = new ArrayList<BlockPos>();
        while (!candidates.isEmpty() && crops.size() < 20) {
            for (final BlockPos candidate : candidates) {
                temp.addAll(this.processHarvestBlock(world, crops, seen, position, candidate));
            }
            candidates.clear();
            candidates.addAll(temp);
            temp.clear();
        }
        return crops;
    }
    
    private List<BlockPos> processHarvestBlock(final World world, final Stack<ICrop> crops, final Set<BlockPos> seen, final BlockPos start, final BlockPos position) {
        final List<BlockPos> candidates = new ArrayList<BlockPos>();
        for (int i = -1; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                for (int k = -1; k < 2; ++k) {
                    final BlockPos candidate = position.func_177982_a(i, j, k);
                    if (!candidate.equals((Object)position)) {
                        if (Math.abs(candidate.func_177958_n() - start.func_177958_n()) <= 5) {
                            if (Math.abs(candidate.func_177952_p() - start.func_177952_p()) <= 5) {
                                if (!seen.contains(candidate)) {
                                    if (world.func_175667_e(candidate)) {
                                        final IBlockState blockState = world.func_180495_p(candidate);
                                        final ICrop crop = this.cocoa.getCropAt(world, candidate, blockState);
                                        if (crop != null) {
                                            crops.push(crop);
                                            candidates.add(candidate);
                                            seen.add(candidate);
                                        }
                                        else if (blockState.func_177230_c().isWood((IBlockAccess)world, candidate)) {
                                            candidates.add(candidate);
                                            seen.add(candidate);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return candidates;
    }
}
