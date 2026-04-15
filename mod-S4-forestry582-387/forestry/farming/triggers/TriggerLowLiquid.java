// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.triggers;

import net.minecraftforge.fluids.IFluidTank;
import forestry.core.fluids.ITankManager;
import forestry.farming.multiblock.MultiblockLogicFarm;
import forestry.farming.tiles.TileFarmHatch;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerLowLiquid extends Trigger
{
    private final float threshold;
    
    public TriggerLowLiquid(final String tag, final float threshold) {
        super(tag, "lowLiquid", "low_liquid");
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
        final ITankManager tankManager = tileHatch.getMultiblockLogic().getController().getTankManager();
        final IFluidTank tank = tankManager.getTank(0);
        return tank.getCapacity() != 0 && tank.getFluidAmount() / (float)tank.getCapacity() <= this.threshold;
    }
}
