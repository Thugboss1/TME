// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import net.minecraft.tileentity.TileEntity;
import appeng.block.networking.BlockCableBus;

public class TileCableBusTESR extends TileCableBus
{
    @Override
    protected void updateTileSetting() {
        if (!this.getCableBus().isRequiresDynamicRender()) {
            try {
                final TileCableBus tcb = (TileCableBus)BlockCableBus.getNoTesrTile().newInstance();
                tcb.copyFrom(this);
                this.func_145831_w().func_175690_a(this.field_174879_c, (TileEntity)tcb);
            }
            catch (final Throwable t) {}
        }
    }
}
