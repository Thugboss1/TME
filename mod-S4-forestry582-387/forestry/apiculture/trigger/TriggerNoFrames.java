// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.trigger;

import forestry.apiculture.inventory.InventoryApiary;
import forestry.apiculture.tiles.TileApiary;
import buildcraft.api.statements.IStatementParameter;
import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import forestry.core.triggers.Trigger;

public class TriggerNoFrames extends Trigger
{
    public TriggerNoFrames() {
        super("noFrames", "no_frames");
    }
    
    public boolean isTriggerActive(final TileEntity tile, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
        if (!(tile instanceof TileApiary)) {
            return false;
        }
        final TileApiary apiary = (TileApiary)tile;
        final InventoryApiary inventory = (InventoryApiary)apiary.getInternalInventory();
        return inventory.getFrames().isEmpty();
    }
}
