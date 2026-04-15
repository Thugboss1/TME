// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import java.util.Objects;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import mekanism.common.Upgrade;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentUpgrade;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.base.IUpgradeTile;

public abstract class TileEntityMachine extends TileEntityEffectsBlock implements IUpgradeTile, IRedstoneControl, ISecurityTile
{
    public double prevEnergy;
    public double BASE_ENERGY_PER_TICK;
    public double energyPerTick;
    private RedstoneControl controlType;
    public TileComponentUpgrade upgradeComponent;
    public TileComponentSecurity securityComponent;
    
    public TileEntityMachine(final String sound, final BlockStateMachine.MachineType type, final int upgradeSlot) {
        super(sound, type.getBlockName(), type.getStorage());
        this.controlType = RedstoneControl.DISABLED;
        this.securityComponent = new TileComponentSecurity(this);
        final double usage = type.getUsage();
        this.BASE_ENERGY_PER_TICK = usage;
        this.energyPerTick = usage;
        (this.upgradeComponent = new TileComponentUpgrade(this, upgradeSlot)).setSupported(Upgrade.MUFFLING);
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public boolean renderUpdate() {
        return true;
    }
    
    @Override
    public boolean lightUpdate() {
        return true;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            this.energyPerTick = dataStream.readDouble();
            this.maxEnergy = dataStream.readDouble();
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.controlType.ordinal());
        data.add((Object)this.energyPerTick);
        data.add((Object)this.maxEnergy);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        return nbtTags;
    }
    
    @Override
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(@Nonnull final RedstoneControl type) {
        this.controlType = Objects.requireNonNull(type);
        MekanismUtils.saveChunk(this);
    }
    
    @Override
    public boolean canPulse() {
        return false;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
    }
    
    @Override
    public void recalculateUpgradables(final Upgrade upgrade) {
        super.recalculateUpgradables(upgrade);
        if (upgrade == Upgrade.ENERGY) {
            this.maxEnergy = MekanismUtils.getMaxEnergy(this, this.BASE_MAX_ENERGY);
            this.energyPerTick = MekanismUtils.getBaseEnergyPerTick(this, this.BASE_ENERGY_PER_TICK);
            this.setEnergy(Math.min(this.getMaxEnergy(), this.getEnergy()));
        }
    }
}
