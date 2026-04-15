// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.string;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.math.BlockPos;

public class TileRedStringDispenser extends TileRedStringContainer
{
    @Override
    public boolean acceptBlock(final BlockPos pos) {
        final TileEntity tile = this.field_145850_b.func_175625_s(pos);
        return tile != null && tile instanceof TileEntityDispenser;
    }
    
    public void tickDispenser() {
        final BlockPos bind = this.getBinding();
        if (bind != null) {
            final TileEntity tile = this.field_145850_b.func_175625_s(bind);
            if (tile instanceof TileEntityDispenser) {
                this.field_145850_b.func_175684_a(bind, tile.func_145838_q(), tile.func_145838_q().func_149738_a(this.field_145850_b));
            }
        }
    }
}
