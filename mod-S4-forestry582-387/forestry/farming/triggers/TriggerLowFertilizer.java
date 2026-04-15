// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.triggers;

import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import forestry.farming.multiblock.MultiblockLogicFarm;
import forestry.farming.tiles.TileFarmHatch;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerLowFertilizer extends Trigger
{
    private final float threshold;
    
    public TriggerLowFertilizer(final String tag, final float threshold) {
        super(tag, "lowFertilizer", "low_fertilizer");
        this.threshold = threshold;
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " < " + this.threshold * 100.0f + "%";
    }
    
    public boolean isTriggerActive(final TileEntity tile, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        if (!(tile instanceof TileFarmHatch)) {
            return false;
        }
        final TileFarmHatch tileHatch = (TileFarmHatch)tile;
        final IInventory fertilizerInventory = tileHatch.getMultiblockLogic().getController().getFarmInventory().getFertilizerInventory();
        return !InventoryUtil.containsPercent(fertilizerInventory, this.threshold);
    }
}
