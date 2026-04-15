// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import WayofTime.bloodmagic.soul.IDemonWillConduit;
import WayofTime.bloodmagic.tile.base.TileTicking;

public class TileDemonPylon extends TileTicking implements IDemonWillConduit
{
    public final int maxWill = 100;
    public final double drainRate = 1.0;
    public DemonWillHolder holder;
    
    public TileDemonPylon() {
        this.holder = new DemonWillHolder();
    }
    
    @Override
    public void onUpdate() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            final double currentAmount = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, type);
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final BlockPos offsetPos = this.field_174879_c.func_177967_a(side, 16);
                final double sideAmount = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), offsetPos, type);
                if (sideAmount > currentAmount) {
                    final double drainAmount = Math.min((sideAmount - currentAmount) / 2.0, 1.0);
                    final double drain = WorldDemonWillHandler.drainWill(this.func_145831_w(), offsetPos, type, drainAmount, true);
                    WorldDemonWillHandler.fillWill(this.func_145831_w(), this.field_174879_c, type, drain, true);
                }
            }
        }
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        this.holder.readFromNBT(tag, "Will");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        this.holder.writeToNBT(tag, "Will");
        return tag;
    }
    
    @Override
    public int getWeight() {
        return 10;
    }
    
    @Override
    public double fillDemonWill(final EnumDemonWillType type, final double amount, final boolean doFill) {
        if (amount <= 0.0) {
            return 0.0;
        }
        if (!this.canFill(type)) {
            return 0.0;
        }
        if (!doFill) {
            return Math.min(100.0 - this.holder.getWill(type), amount);
        }
        return this.holder.addWill(type, amount, 100.0);
    }
    
    @Override
    public double drainDemonWill(final EnumDemonWillType type, final double amount, final boolean doDrain) {
        double drained = amount;
        final double current = this.holder.getWill(type);
        if (current < drained) {
            drained = current;
        }
        if (doDrain) {
            return this.holder.drainWill(type, amount);
        }
        return drained;
    }
    
    @Override
    public boolean canFill(final EnumDemonWillType type) {
        return true;
    }
    
    @Override
    public boolean canDrain(final EnumDemonWillType type) {
        return true;
    }
    
    @Override
    public double getCurrentWill(final EnumDemonWillType type) {
        return this.holder.getWill(type);
    }
}
