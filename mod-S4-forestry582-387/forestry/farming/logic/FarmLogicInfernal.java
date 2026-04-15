// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import forestry.core.utils.BlockUtil;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import forestry.api.farming.IFarmable;
import java.util.Stack;
import forestry.api.farming.ICrop;
import java.util.Collection;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;

public class FarmLogicInfernal extends FarmLogicHomogeneous
{
    public FarmLogicInfernal(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.infernal";
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack(Items.field_151075_bm);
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
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public Collection<ICrop> harvest(final World world, final BlockPos pos, final FarmDirection direction, final int extent) {
        final Stack<ICrop> crops = new Stack<ICrop>();
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos.func_177984_a(), direction, i);
            if (!world.func_175667_e(position)) {
                break;
            }
            if (!world.func_175623_d(pos)) {
                final IBlockState blockState = world.func_180495_p(position);
                for (final IFarmable farmable : this.getFarmables()) {
                    final ICrop crop = farmable.getCropAt(world, position, blockState);
                    if (crop != null) {
                        crops.push(crop);
                        break;
                    }
                }
            }
        }
        return crops;
    }
    
    @Override
    protected boolean maintainGermlings(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos, direction, i);
            if (!world.func_175667_e(position)) {
                break;
            }
            final IBlockState blockState = world.func_180495_p(position);
            if (world.func_175623_d(position) || BlockUtil.isReplaceableBlock(blockState, world, position)) {
                final BlockPos soilPosition = position.func_177977_b();
                final IBlockState soilState = world.func_180495_p(soilPosition);
                if (this.isAcceptedSoil(soilState)) {
                    return this.trySetCrop(world, farmHousing, position, direction);
                }
            }
        }
        return false;
    }
}
