// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.block.state.IBlockState;
import forestry.core.utils.BlockUtil;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import forestry.plugins.PluginExtraUtilities;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;

public class FarmLogicRedOrchid extends FarmLogicHomogeneous
{
    public FarmLogicRedOrchid(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.orchid";
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return PluginExtraUtilities.orchidStack;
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
    protected boolean maintainGermlings(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos, direction, i);
            if (!world.func_175667_e(position)) {
                break;
            }
            final IBlockState state = world.func_180495_p(position);
            if (world.func_175623_d(position) || BlockUtil.isReplaceableBlock(state, world, position)) {
                final BlockPos soilPos = position.func_177977_b();
                final IBlockState blockState = world.func_180495_p(soilPos);
                if (this.isAcceptedSoil(blockState)) {
                    return this.trySetCrop(world, farmHousing, position, direction);
                }
            }
        }
        return false;
    }
}
