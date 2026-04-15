// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import forestry.farming.logic.crops.CropPeat;
import forestry.core.blocks.BlockBogEarth;
import java.util.Stack;
import forestry.api.farming.ICrop;
import java.util.Collection;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmProperties;

public class FarmLogicPeat extends FarmLogicWatered
{
    public FarmLogicPeat(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 2;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.peat";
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
    public Collection<ICrop> harvest(final World world, final BlockPos pos, final FarmDirection direction, final int extent) {
        final Stack<ICrop> crops = new Stack<ICrop>();
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos, direction, i);
            if (!world.func_175667_e(position)) {
                return crops;
            }
            final IBlockState blockState = world.func_180495_p(position);
            final Block block = blockState.func_177230_c();
            if (block instanceof BlockBogEarth) {
                final BlockBogEarth.SoilType soilType = BlockBogEarth.getTypeFromState(blockState);
                if (soilType == BlockBogEarth.SoilType.PEAT) {
                    crops.push(new CropPeat(world, position));
                }
            }
        }
        return crops;
    }
    
    @Override
    public ItemStack getIconItemStack() {
        return new ItemStack((Item)ModuleCore.getItems().peat);
    }
}
