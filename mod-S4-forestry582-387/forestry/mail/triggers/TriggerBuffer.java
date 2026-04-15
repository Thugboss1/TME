// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.triggers;

import forestry.mail.tiles.TileTrader;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerBuffer extends Trigger
{
    private final float threshold;
    
    public TriggerBuffer(final String tag, final float threshold) {
        super(tag, "mailBuffer", "mail_buffer");
        this.threshold = threshold;
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " > " + this.threshold * 100.0f + "%";
    }
    
    public boolean isTriggerActive(final TileEntity tile, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        return tile instanceof TileTrader && ((TileTrader)tile).hasOutputBufMin(this.threshold);
    }
}
