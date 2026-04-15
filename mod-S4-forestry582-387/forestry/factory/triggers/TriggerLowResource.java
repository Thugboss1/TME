// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.triggers;

import forestry.core.tiles.TilePowered;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerLowResource extends Trigger
{
    private float threshold;
    
    public TriggerLowResource(final String tag, final float threshold) {
        super(tag, "lowResources", "low_resources");
        this.threshold = 0.25f;
        this.threshold = threshold;
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " < " + this.threshold * 100.0f + "%";
    }
    
    public boolean isTriggerActive(final TileEntity tile, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        return tile instanceof TilePowered && !((TilePowered)tile).hasResourcesMin(this.threshold);
    }
}
