// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import javax.annotation.Nullable;
import forestry.farming.logic.crops.CropFruit;
import com.google.common.collect.UnmodifiableIterator;
import forestry.api.farming.IFarmable;
import forestry.core.tiles.TileUtil;
import forestry.api.genetics.IFruitBearer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import java.util.ArrayList;
import net.minecraft.world.IBlockAccess;
import java.util.Collections;
import java.util.Stack;
import java.util.HashSet;
import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import forestry.api.farming.ICrop;
import java.util.Collection;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;
import net.minecraft.block.Block;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;

public class FarmLogicOrchard extends FarmLogic
{
    private final HashMap<BlockPos, Integer> lastExtents;
    private final ImmutableList<Block> traversalBlocks;
    
    public FarmLogicOrchard(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
        this.lastExtents = new HashMap<BlockPos, Integer>();
        final ImmutableList.Builder<Block> traversalBlocksBuilder = (ImmutableList.Builder<Block>)ImmutableList.builder();
        this.traversalBlocks = (ImmutableList<Block>)traversalBlocksBuilder.build();
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 10;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(40.0f * hydrationModifier);
    }
    
    @Override
    public boolean isAcceptedResource(final ItemStack itemstack) {
        return false;
    }
    
    @Override
    public boolean isAcceptedGermling(final ItemStack itemstack) {
        return false;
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
        return false;
    }
    
    @Override
    public Collection<ICrop> harvest(final World world, final BlockPos pos, final FarmDirection direction, final int extent) {
        if (!this.lastExtents.containsKey(pos)) {
            this.lastExtents.put(pos, 0);
        }
        int lastExtent = this.lastExtents.get(pos);
        if (lastExtent > extent) {
            lastExtent = 0;
        }
        final BlockPos position = this.translateWithOffset(pos.func_177984_a(), direction, lastExtent);
        final Collection<ICrop> crops = this.getHarvestBlocks(world, position);
        ++lastExtent;
        this.lastExtents.put(pos, lastExtent);
        return crops;
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack((Item)ModuleCore.getItems().fruits);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.orchard";
    }
    
    private Collection<ICrop> getHarvestBlocks(final World world, final BlockPos position) {
        final Set<BlockPos> seen = new HashSet<BlockPos>();
        final Stack<ICrop> crops = new Stack<ICrop>();
        if (!world.func_175667_e(position)) {
            return (Collection<ICrop>)Collections.emptyList();
        }
        final IBlockState blockState = world.func_180495_p(position);
        final Block block = blockState.func_177230_c();
        if (!block.isWood((IBlockAccess)world, position) && !isBlockTraversable(blockState, this.traversalBlocks) && !this.isFruitBearer(world, position, blockState)) {
            return crops;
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
        for (int i = -2; i < 3; ++i) {
            for (int j = 0; j < 2; ++j) {
                for (int k = -1; k < 2; ++k) {
                    final BlockPos candidate = position.func_177982_a(i, j, k);
                    if (Math.abs(candidate.func_177958_n() - start.func_177958_n()) <= 5) {
                        if (Math.abs(candidate.func_177952_p() - start.func_177952_p()) <= 5) {
                            if (!seen.contains(candidate)) {
                                if (world.func_175667_e(candidate)) {
                                    if (!world.func_175623_d(candidate)) {
                                        final IBlockState blockState = world.func_180495_p(candidate);
                                        final Block block = blockState.func_177230_c();
                                        if (block.isWood((IBlockAccess)world, candidate) || isBlockTraversable(blockState, this.traversalBlocks)) {
                                            candidates.add(candidate);
                                            seen.add(candidate);
                                        }
                                        if (this.isFruitBearer(world, candidate, blockState)) {
                                            candidates.add(candidate);
                                            seen.add(candidate);
                                            final ICrop crop = this.getCropAt(world, candidate);
                                            if (crop != null) {
                                                crops.push(crop);
                                            }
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
    
    private boolean isFruitBearer(final World world, final BlockPos position, final IBlockState blockState) {
        final IFruitBearer tile = TileUtil.getTile((IBlockAccess)world, position, IFruitBearer.class);
        if (tile != null) {
            return true;
        }
        for (final IFarmable farmable : this.getFarmables()) {
            if (farmable.isSaplingAt(world, position, blockState)) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean isBlockTraversable(final IBlockState blockState, final ImmutableList<Block> traversalBlocks) {
        final Block candidate = blockState.func_177230_c();
        for (final Block block : traversalBlocks) {
            if (block == candidate) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    private ICrop getCropAt(final World world, final BlockPos position) {
        final IFruitBearer fruitBearer = TileUtil.getTile((IBlockAccess)world, position, IFruitBearer.class);
        if (fruitBearer == null) {
            return this.getCrop(world, position);
        }
        if (fruitBearer.hasFruit() && fruitBearer.getRipeness() >= 0.9f) {
            return new CropFruit(world, position);
        }
        return null;
    }
}
