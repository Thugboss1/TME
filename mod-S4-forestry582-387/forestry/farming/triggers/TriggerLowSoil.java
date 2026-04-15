// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.triggers;

import java.util.stream.Stream;
import net.minecraft.inventory.IInventory;
import forestry.api.farming.IFarmInventory;
import forestry.api.multiblock.IFarmController;
import net.minecraft.item.ItemStack;
import forestry.core.utils.ItemStackUtil;
import forestry.core.utils.InventoryUtil;
import forestry.farming.multiblock.MultiblockLogicFarm;
import forestry.farming.tiles.TileFarmHatch;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerLowSoil extends Trigger
{
    private final int threshold;
    
    public TriggerLowSoil(final int threshold) {
        super("lowSoil." + threshold, "lowSoil", "low_soil");
        this.threshold = threshold;
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " < " + this.threshold;
    }
    
    @Override
    public int maxParameters() {
        return 1;
    }
    
    public boolean isTriggerActive(final TileEntity tile, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        IStatementParameter parameter = null;
        if (parameters.length > 0) {
            parameter = parameters[0];
        }
        if (!(tile instanceof TileFarmHatch)) {
            return false;
        }
        final TileFarmHatch tileHatch = (TileFarmHatch)tile;
        final IFarmController farmController = tileHatch.getMultiblockLogic().getController();
        final IFarmInventory farmInventory = farmController.getFarmInventory();
        final IInventory resourcesInventory = farmInventory.getResourcesInventory();
        Stream<ItemStack> stackStream = InventoryUtil.getStacks(resourcesInventory).stream();
        if (parameter != null && !parameter.getItemStack().func_190926_b()) {
            final ItemStack filter = parameter.getItemStack();
            stackStream = stackStream.filter(s -> ItemStackUtil.areItemStacksEqualIgnoreCount(filter, s));
        }
        return stackStream.mapToInt(ItemStack::func_190916_E).sum() < this.threshold;
    }
}
