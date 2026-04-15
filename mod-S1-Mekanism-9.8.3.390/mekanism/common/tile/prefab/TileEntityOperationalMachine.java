// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.util.MekanismUtils;
import mekanism.common.Upgrade;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.base.IComparatorSupport;

public abstract class TileEntityOperationalMachine extends TileEntityMachine implements IComparatorSupport
{
    public int operatingTicks;
    public int BASE_TICKS_REQUIRED;
    public int ticksRequired;
    
    protected TileEntityOperationalMachine(final String sound, final BlockStateMachine.MachineType type, final int upgradeSlot, final int baseTicksRequired) {
        super(sound, type, upgradeSlot);
        this.BASE_TICKS_REQUIRED = baseTicksRequired;
        this.ticksRequired = baseTicksRequired;
    }
    
    public double getScaledProgress() {
        return this.operatingTicks / (double)this.ticksRequired;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.operatingTicks = dataStream.readInt();
            this.ticksRequired = dataStream.readInt();
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.operatingTicks);
        data.add((Object)this.ticksRequired);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.operatingTicks = nbtTags.func_74762_e("operatingTicks");
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("operatingTicks", this.operatingTicks);
        return nbtTags;
    }
    
    @Override
    public void recalculateUpgradables(final Upgrade upgrade) {
        super.recalculateUpgradables(upgrade);
        switch (upgrade) {
            case ENERGY: {
                this.energyPerTick = MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK);
                break;
            }
            case SPEED: {
                this.ticksRequired = MekanismUtils.getTicks(this, this.BASE_TICKS_REQUIRED);
                this.energyPerTick = MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK);
                break;
            }
        }
    }
    
    @Override
    public int getRedstoneLevel() {
        return Container.func_94526_b((IInventory)this);
    }
}
