// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import com.google.common.collect.ImmutableSet;
import forestry.core.utils.BlockUtil;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import forestry.farming.logic.crops.CropDestroy;
import net.minecraft.init.Blocks;
import java.util.Stack;
import java.util.Collections;
import forestry.api.farming.ICrop;
import java.util.Collection;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import forestry.farming.logic.farmables.FarmableChorus;
import java.util.HashMap;
import forestry.api.farming.IFarmProperties;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import forestry.api.farming.IFarmable;
import net.minecraft.util.EnumFacing;
import java.util.Set;

public class FarmLogicEnder extends FarmLogicHomogeneous
{
    private static final Set<EnumFacing> VALID_DIRECTIONS;
    private final IFarmable chorusFarmable;
    private final Map<BlockPos, Integer> lastExtentsHarvest;
    
    public FarmLogicEnder(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
        this.lastExtentsHarvest = new HashMap<BlockPos, Integer>();
        this.chorusFarmable = FarmableChorus.INSTANCE;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.ender";
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack(Items.field_151061_bv);
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 20;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return 0;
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
        if (!world.func_175667_e(position) || world.func_175623_d(position)) {
            return (Collection<ICrop>)Collections.emptySet();
        }
        final ICrop crop = this.getCrop(world, position);
        if (crop != null) {
            return Collections.singleton(crop);
        }
        final Stack<ICrop> crops = new Stack<ICrop>();
        final Stack<ICrop> plants = new Stack<ICrop>();
        this.harvestBlock(world, position, EnumFacing.DOWN, plants, crops);
        if (!crops.isEmpty()) {
            return crops;
        }
        return plants;
    }
    
    private boolean harvestBlock(final World world, final BlockPos pos, final EnumFacing from, final Stack<ICrop> plants, final Stack<ICrop> flowers) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (blockState.func_177230_c() == Blocks.field_185766_cS) {
            final ICrop crop = this.chorusFarmable.getCropAt(world, pos, blockState);
            if (crop != null) {
                flowers.push(crop);
                return false;
            }
            return false;
        }
        else {
            if (blockState.func_177230_c() == Blocks.field_185765_cR) {
                boolean canHarvest = true;
                for (final EnumFacing facing : FarmLogicEnder.VALID_DIRECTIONS) {
                    if (facing == from) {
                        continue;
                    }
                    canHarvest &= this.harvestBlock(world, pos.func_177972_a(facing), facing.func_176734_d(), plants, flowers);
                }
                if (canHarvest) {
                    plants.push(new CropDestroy(world, Blocks.field_185765_cR.func_176223_P(), pos, null));
                }
                return canHarvest;
            }
            return true;
        }
    }
    
    @Override
    protected boolean maintainGermlings(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos, direction, i);
            final IBlockState state = world.func_180495_p(position);
            if (world.func_175623_d(position) || BlockUtil.isReplaceableBlock(state, world, position)) {
                final BlockPos soilPos = position.func_177977_b();
                final IBlockState blockState = world.func_180495_p(soilPos);
                if (this.isAcceptedSoil(blockState)) {
                    if (this.trySetCrop(world, farmHousing, position, direction)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    static {
        VALID_DIRECTIONS = (Set)ImmutableSet.of((Object)EnumFacing.UP, (Object)EnumFacing.NORTH, (Object)EnumFacing.SOUTH, (Object)EnumFacing.WEST, (Object)EnumFacing.EAST);
    }
}
