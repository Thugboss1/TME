// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.Stack;
import java.util.Collections;
import forestry.api.farming.ICrop;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import forestry.api.farming.IFarmProperties;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import javax.annotation.Nullable;
import forestry.api.farming.IFarmable;
import java.util.List;

public class FarmLogicArboreal extends FarmLogicHomogeneous
{
    @Nullable
    private List<IFarmable> farmables;
    private final Map<BlockPos, Integer> lastExtentsHarvest;
    
    public FarmLogicArboreal(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
        this.lastExtentsHarvest = new HashMap<BlockPos, Integer>();
    }
    
    public List<IFarmable> getFarmables() {
        if (this.farmables == null) {
            this.farmables = new ArrayList<IFarmable>(this.properties.getFarmables());
        }
        return this.farmables;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.arboretum";
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack(Blocks.field_150345_g);
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 10;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(10.0f * hydrationModifier);
    }
    
    @Override
    public NonNullList<ItemStack> collect(final World world, final IFarmHousing farmHousing) {
        final NonNullList<ItemStack> products = this.produce;
        this.produce = this.collectEntityItems(world, farmHousing, true);
        return products;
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
        final Collection<ICrop> crops = this.harvestBlocks(world, position);
        ++lastExtent;
        this.lastExtentsHarvest.put(pos, lastExtent);
        return crops;
    }
    
    private Collection<ICrop> harvestBlocks(final World world, final BlockPos position) {
        final IFarmable farmable = getFarmableForBlock(world, position, this.getFarmables());
        if (farmable == null) {
            return (Collection<ICrop>)Collections.emptyList();
        }
        final Stack<BlockPos> knownCropPositions = new Stack<BlockPos>();
        knownCropPositions.add(position);
        final Set<BlockPos> checkedBlocks = new HashSet<BlockPos>();
        final Stack<ICrop> crops = new Stack<ICrop>();
        while (!knownCropPositions.empty()) {
            final BlockPos knownCropPos = knownCropPositions.pop();
            for (final BlockPos candidate : BlockPos.func_177980_a(knownCropPos.func_177982_a(-1, -1, -1), knownCropPos.func_177982_a(1, 1, 1))) {
                if (!world.func_175667_e(candidate)) {
                    return crops;
                }
                if (checkedBlocks.contains(candidate)) {
                    continue;
                }
                checkedBlocks.add(candidate);
                final IBlockState blockState = world.func_180495_p(candidate);
                final ICrop crop = farmable.getCropAt(world, candidate, blockState);
                if (crop == null) {
                    continue;
                }
                crops.push(crop);
                knownCropPositions.push(candidate);
            }
        }
        return crops;
    }
    
    @Nullable
    private static IFarmable getFarmableForBlock(final World world, final BlockPos position, final Collection<IFarmable> farmables) {
        if (world.func_175623_d(position)) {
            return null;
        }
        final IBlockState blockState = world.func_180495_p(position);
        for (final IFarmable farmable : farmables) {
            final ICrop crop = farmable.getCropAt(world, position, blockState);
            if (crop != null) {
                return farmable;
            }
        }
        return null;
    }
    
    @Override
    protected boolean maintainGermlings(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos, direction, i);
            if (world.func_175623_d(position)) {
                final BlockPos soilPosition = position.func_177977_b();
                final IBlockState soilState = world.func_180495_p(soilPosition);
                if (this.isAcceptedSoil(soilState)) {
                    return this.plantSapling(world, farmHousing, position, direction);
                }
            }
        }
        return false;
    }
    
    private boolean plantSapling(final World world, final IFarmHousing farmHousing, final BlockPos position, final FarmDirection direction) {
        Collections.shuffle(this.getFarmables());
        for (final IFarmable candidate : this.getFarmables()) {
            if (farmHousing.plantGermling(candidate, world, position, direction)) {
                return true;
            }
        }
        return false;
    }
}
