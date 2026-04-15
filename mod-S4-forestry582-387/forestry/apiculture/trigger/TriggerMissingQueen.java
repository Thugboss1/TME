// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.trigger;

import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.api.core.IErrorLogicSource;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerMissingQueen extends Trigger
{
    public TriggerMissingQueen() {
        super("missingQueen", "missing_queen");
    }
    
    public boolean isTriggerActive(final TileEntity tile, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        if (!(tile instanceof IErrorLogicSource)) {
            return false;
        }
        final IErrorLogicSource apiary = (IErrorLogicSource)tile;
        return apiary.getErrorLogic().contains(EnumErrorCode.NO_QUEEN);
    }
}
