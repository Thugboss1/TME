// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import java.util.Iterator;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.common.block.tile.TileMod;

public class TileDistributor extends TileMod implements IManaReceiver, ITickable
{
    private final List<IManaReceiver> validPools;
    
    public TileDistributor() {
        this.validPools = new ArrayList<IManaReceiver>();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.validPools.clear();
        for (final EnumFacing dir : EnumFacing.field_176754_o) {
            final BlockPos pos = this.field_174879_c.func_177972_a(dir);
            if (this.field_145850_b.func_175667_e(pos)) {
                final TileEntity tileAt = this.field_145850_b.func_175625_s(pos);
                if (tileAt instanceof IManaPool && !tileAt.func_145837_r()) {
                    final IManaReceiver receiver = (IManaReceiver)tileAt;
                    if (!receiver.isFull()) {
                        this.validPools.add(receiver);
                    }
                }
            }
        }
    }
    
    public int getCurrentMana() {
        return 0;
    }
    
    @Override
    public boolean isFull() {
        return this.validPools.isEmpty();
    }
    
    @Override
    public void recieveMana(final int mana) {
        final int tiles = this.validPools.size();
        if (tiles != 0) {
            final int manaForEach = mana / tiles;
            for (final IManaReceiver pool : this.validPools) {
                pool.recieveMana(manaForEach);
                final TileEntity tile = (TileEntity)pool;
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, tile.func_174877_v());
            }
        }
    }
    
    @Override
    public boolean canRecieveManaFromBursts() {
        return !this.isFull();
    }
}
