// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import forestry.farming.logic.crops.CropRubber;
import forestry.core.utils.ItemStackUtil;
import java.util.Stack;
import forestry.api.farming.ICrop;
import java.util.Collection;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.NonNullList;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import forestry.core.utils.ModUtil;
import net.minecraft.item.ItemStack;
import forestry.core.utils.Log;
import forestry.plugins.PluginTechReborn;
import forestry.plugins.PluginIC2;
import java.util.HashMap;
import forestry.api.farming.IFarmProperties;
import net.minecraft.util.math.BlockPos;
import java.util.Map;

public class FarmLogicRubber extends FarmLogic
{
    private boolean active;
    private final Map<BlockPos, Integer> lastExtents;
    
    public FarmLogicRubber(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
        this.active = true;
        this.lastExtents = new HashMap<BlockPos, Integer>();
        if ((PluginIC2.rubberWood == null || PluginIC2.resin == null) && PluginTechReborn.rubberItemsSuccess()) {
            Log.warning("Failed to init a farm logic {} since IC2 rubber wood or resin were not found", this.getClass().getName());
            this.active = false;
        }
    }
    
    @Override
    public ItemStack getIconItemStack() {
        if (ModUtil.isModLoaded("ic2")) {
            return PluginIC2.resin;
        }
        if (ModUtil.isModLoaded("techreborn")) {
            return PluginTechReborn.sap;
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public String getUnlocalizedName() {
        return "for.farm.rubber";
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 40;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(5.0f * hydrationModifier);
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
        if (!this.active) {
            return null;
        }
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
    
    private Collection<ICrop> getHarvestBlocks(final World world, final BlockPos position) {
        final Stack<ICrop> crops = new Stack<ICrop>();
        for (int j = 0; j < 10; ++j) {
            final BlockPos candidate = position.func_177982_a(0, j, 0);
            if (!world.func_175667_e(candidate)) {
                return crops;
            }
            final IBlockState blockState = world.func_180495_p(candidate);
            final Block block = blockState.func_177230_c();
            if (PluginIC2.rubberWood != null && !ItemStackUtil.equals(block, PluginIC2.rubberWood) && PluginTechReborn.RUBBER_WOOD != null && !ItemStackUtil.equals(block, PluginTechReborn.RUBBER_WOOD)) {
                break;
            }
            if (CropRubber.hasRubberToHarvest(blockState)) {
                crops.push(new CropRubber(world, blockState, candidate));
                break;
            }
        }
        return crops;
    }
}
