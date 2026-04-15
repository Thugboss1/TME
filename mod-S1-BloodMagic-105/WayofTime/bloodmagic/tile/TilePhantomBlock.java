// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraft.entity.player.EntityPlayer;
import com.google.common.base.Predicate;
import WayofTime.bloodmagic.item.sigil.ItemSigilPhantomBridge;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.tile.base.TileTicking;

public class TilePhantomBlock extends TileTicking
{
    private int ticksRemaining;
    
    public TilePhantomBlock() {
        this.ticksRemaining = 10;
    }
    
    public TilePhantomBlock(final int ticksRemaining) {
        this.ticksRemaining = 10;
        this.ticksRemaining = ticksRemaining;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tagCompound) {
        this.ticksRemaining = tagCompound.func_74762_e("ticksRemaining");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tagCompound) {
        tagCompound.func_74768_a("ticksRemaining", this.ticksRemaining);
        return tagCompound;
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            final EntityPlayer player = this.field_145850_b.func_190525_a((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), 10.0, (Predicate)ItemSigilPhantomBridge.IS_PHANTOM_ACTIVE);
            if (player != null && !player.func_70093_af()) {
                return;
            }
            --this.ticksRemaining;
        }
        if (this.ticksRemaining <= 0) {
            this.field_145850_b.func_175698_g(this.func_174877_v());
            this.field_145850_b.func_175713_t(this.func_174877_v());
        }
    }
}
