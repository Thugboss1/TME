// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;

public class TilePlatform extends TileCamo
{
    public boolean onWanded(final EntityPlayer player) {
        if (player != null) {
            if (this.camoState == null || player.func_70093_af()) {
                this.swapSelfAndPass(this, true);
            }
            else {
                this.swapSurroudings(this, false);
            }
            return true;
        }
        return false;
    }
    
    void swapSelfAndPass(final TilePlatform tile, final boolean empty) {
        this.swap(tile, empty);
        this.swapSurroudings(tile, empty);
    }
    
    void swapSurroudings(final TilePlatform tile, final boolean empty) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final BlockPos pos = tile.func_174877_v().func_177972_a(dir);
            final TileEntity tileAt = this.field_145850_b.func_175625_s(pos);
            Label_0096: {
                if (tileAt != null && tileAt instanceof TilePlatform) {
                    final TilePlatform platform = (TilePlatform)tileAt;
                    if (empty) {
                        if (platform.camoState == null) {
                            break Label_0096;
                        }
                    }
                    else if (platform.camoState != null) {
                        break Label_0096;
                    }
                    this.swapSelfAndPass(platform, empty);
                }
            }
        }
    }
    
    void swap(final TilePlatform tile, final boolean empty) {
        tile.camoState = (empty ? null : this.camoState);
        this.field_145850_b.func_184138_a(tile.func_174877_v(), this.field_145850_b.func_180495_p(tile.func_174877_v()), this.field_145850_b.func_180495_p(tile.func_174877_v()), 8);
    }
}
