// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.triggers;

import forestry.core.tiles.TileEngine;
import forestry.core.tiles.TilePowered;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerLowFuel extends Trigger
{
    private float threshold;
    
    public TriggerLowFuel(final String uid, final float threshold) {
        super(uid, "lowFuel", "low_fuel");
        this.threshold = 0.25f;
        this.threshold = threshold;
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " < " + this.threshold * 100.0f + "%";
    }
    
    public boolean isTriggerActive(final TileEntity tile, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        if (tile instanceof TilePowered) {
            return !((TilePowered)tile).hasFuelMin(this.threshold);
        }
        if (tile instanceof TileEngine) {
            final TileEngine tileEngine = (TileEngine)tile;
            return !tileEngine.hasFuelMin(this.threshold);
        }
        return false;
    }
}
