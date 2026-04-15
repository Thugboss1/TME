// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.Botania;
import vazkii.botania.api.subtile.SubTileEntity;

public class SubTileManastar extends SubTileEntity
{
    private static final int SET_STATE_EVENT = 0;
    private static final int NONE = 0;
    private static final int DECREASING = 1;
    private static final int INCREASING = 2;
    private int lastMana;
    private int state;
    
    public SubTileManastar() {
        this.lastMana = 0;
        this.state = 0;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.getWorld().field_72995_K) {
            if (this.state != 0 && Math.random() > 0.6) {
                Botania.proxy.wispFX(this.supertile.func_174877_v().func_177958_n() + 0.55 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177956_o() + 0.75 + Math.random() * 0.2 - 0.1, this.supertile.func_174877_v().func_177952_p() + 0.5, (this.state == 2) ? 0.05f : 1.0f, 0.05f, (this.state == 2) ? 1.0f : 0.05f, (float)Math.random() / 7.0f, (float)(-Math.random()) / 50.0f);
            }
        }
        else {
            int mana = 0;
            for (final EnumFacing dir : EnumFacing.field_176754_o) {
                final BlockPos pos = this.supertile.func_174877_v().func_177972_a(dir);
                if (this.getWorld().func_175667_e(pos)) {
                    final TileEntity tile = this.supertile.func_145831_w().func_175625_s(pos);
                    if (tile instanceof IManaPool) {
                        mana += ((IManaPool)tile).getCurrentMana();
                    }
                }
            }
            final int newState = (mana > this.lastMana) ? 2 : ((mana < this.lastMana) ? 1 : 0);
            if (newState != this.state) {
                this.getWorld().func_175641_c(this.getPos(), this.supertile.func_145838_q(), 0, newState);
            }
            if (this.ticksExisted % 60 == 0) {
                this.lastMana = mana;
            }
        }
    }
    
    @Override
    public boolean receiveClientEvent(final int id, final int param) {
        if (id == 0) {
            this.state = param;
            return true;
        }
        return super.receiveClientEvent(id, param);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.manastar;
    }
}
