// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import WayofTime.bloodmagic.soul.IDemonWillConduit;
import WayofTime.bloodmagic.tile.base.TileTicking;

public class TileDemonCrystallizer extends TileTicking implements IDemonWillConduit
{
    public static final int maxWill = 100;
    public static final double drainRate = 1.0;
    public static final double willToFormCrystal = 99.0;
    public static final double totalFormationTime = 1000.0;
    public DemonWillHolder holder;
    public double internalCounter;
    
    public TileDemonCrystallizer() {
        this.holder = new DemonWillHolder();
        this.internalCounter = 0.0;
    }
    
    @Override
    public void onUpdate() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        final BlockPos offsetPos = this.field_174879_c.func_177972_a(EnumFacing.UP);
        if (this.func_145831_w().func_175623_d(offsetPos)) {
            final EnumDemonWillType highestType = WorldDemonWillHandler.getHighestDemonWillType(this.func_145831_w(), this.field_174879_c);
            final double amount = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, highestType);
            if (amount >= 99.0) {
                this.internalCounter += this.getCrystalFormationRate(amount);
                if (this.internalCounter >= 1000.0 && WorldDemonWillHandler.drainWill(this.func_145831_w(), this.func_174877_v(), highestType, 99.0, false) >= 99.0 && this.formCrystal(highestType, offsetPos)) {
                    WorldDemonWillHandler.drainWill(this.func_145831_w(), this.func_174877_v(), highestType, 99.0, true);
                    this.internalCounter = 0.0;
                }
            }
        }
    }
    
    public boolean formCrystal(final EnumDemonWillType type, final BlockPos position) {
        this.func_145831_w().func_175656_a(position, RegistrarBloodMagicBlocks.DEMON_CRYSTAL.func_176203_a(type.ordinal()));
        final TileEntity tile = this.func_145831_w().func_175625_s(position);
        if (tile instanceof TileDemonCrystal) {
            ((TileDemonCrystal)tile).setPlacement(EnumFacing.UP);
            return true;
        }
        return false;
    }
    
    public double getCrystalFormationRate(final double currentWill) {
        return 1.0;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        this.holder.readFromNBT(tag, "Will");
        this.internalCounter = tag.func_74769_h("internalCounter");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        this.holder.writeToNBT(tag, "Will");
        tag.func_74780_a("internalCounter", this.internalCounter);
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
