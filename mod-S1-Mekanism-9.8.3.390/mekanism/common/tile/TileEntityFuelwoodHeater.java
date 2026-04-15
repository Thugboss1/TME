// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.util.HeatUtils;
import net.minecraft.util.EnumFacing;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.config.MekanismConfig;
import net.minecraft.tileentity.TileEntityFurnace;
import mekanism.common.Mekanism;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.base.IActiveState;
import mekanism.common.security.ISecurityTile;
import mekanism.api.IHeatTransfer;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityFuelwoodHeater extends TileEntityContainerBlock implements IHeatTransfer, ISecurityTile, IActiveState
{
    public double temperature;
    public double heatToAbsorb;
    public int burnTime;
    public int maxBurnTime;
    public boolean isActive;
    public boolean clientActive;
    public int updateDelay;
    public double lastEnvironmentLoss;
    public TileComponentSecurity securityComponent;
    
    public TileEntityFuelwoodHeater() {
        super("FuelwoodHeater");
        this.heatToAbsorb = 0.0;
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        if (this.field_145850_b.field_72995_K && this.updateDelay > 0) {
            --this.updateDelay;
            if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.updateDelay > 0) {
                --this.updateDelay;
                if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                    Mekanism.packetHandler.sendUpdatePacket(this);
                }
            }
            boolean burning = false;
            if (this.burnTime > 0) {
                --this.burnTime;
                burning = true;
            }
            else if (!((ItemStack)this.inventory.get(0)).func_190926_b()) {
                final int n = TileEntityFurnace.func_145952_a((ItemStack)this.inventory.get(0)) / 2;
                this.burnTime = n;
                this.maxBurnTime = n;
                if (this.burnTime > 0) {
                    final ItemStack preShrunk = ((ItemStack)this.inventory.get(0)).func_77946_l();
                    ((ItemStack)this.inventory.get(0)).func_190918_g(1);
                    if (((ItemStack)this.inventory.get(0)).func_190916_E() == 0) {
                        this.inventory.set(0, (Object)preShrunk.func_77973_b().getContainerItem(preShrunk));
                    }
                    burning = true;
                }
            }
            if (burning) {
                this.heatToAbsorb += MekanismConfig.current().general.heatPerFuelTick.val();
            }
            final double[] loss = this.simulateHeat();
            this.applyTemperatureChange();
            this.lastEnvironmentLoss = loss[1];
            this.setActive(burning);
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.temperature = nbtTags.func_74769_h("temperature");
        final boolean func_74767_n = nbtTags.func_74767_n("isActive");
        this.isActive = func_74767_n;
        this.clientActive = func_74767_n;
        this.burnTime = nbtTags.func_74762_e("burnTime");
        this.maxBurnTime = nbtTags.func_74762_e("maxBurnTime");
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74780_a("temperature", this.temperature);
        nbtTags.func_74757_a("isActive", this.isActive);
        nbtTags.func_74768_a("burnTime", this.burnTime);
        nbtTags.func_74768_a("maxBurnTime", this.maxBurnTime);
        return nbtTags;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.temperature = dataStream.readDouble();
            this.clientActive = dataStream.readBoolean();
            this.burnTime = dataStream.readInt();
            this.maxBurnTime = dataStream.readInt();
            this.lastEnvironmentLoss = dataStream.readDouble();
            if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                this.updateDelay = MekanismConfig.current().general.UPDATE_DELAY.val();
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.temperature);
        data.add((Object)this.isActive);
        data.add((Object)this.burnTime);
        data.add((Object)this.maxBurnTime);
        data.add((Object)this.lastEnvironmentLoss);
        return data;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return new int[] { 0 };
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack stack) {
        return TileEntityFurnace.func_145952_a(stack) > 0;
    }
    
    @Override
    public boolean getActive() {
        return this.isActive;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.isActive = active;
        if (this.clientActive != active && this.updateDelay == 0) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.updateDelay = 10;
            this.clientActive = active;
        }
    }
    
    @Override
    public boolean renderUpdate() {
        return false;
    }
    
    @Override
    public boolean lightUpdate() {
        return true;
    }
    
    @Override
    public double getTemp() {
        return this.temperature;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return 5.0;
    }
    
    @Override
    public double getInsulationCoefficient(final EnumFacing side) {
        return 1000.0;
    }
    
    @Override
    public void transferHeatTo(final double heat) {
        this.heatToAbsorb += heat;
    }
    
    @Override
    public double[] simulateHeat() {
        return HeatUtils.simulate(this);
    }
    
    @Override
    public double applyTemperatureChange() {
        this.temperature += this.heatToAbsorb;
        this.heatToAbsorb = 0.0;
        return this.temperature;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return true;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        final TileEntity adj = Coord4D.get(this).offset(side).getTileEntity((IBlockAccess)this.field_145850_b);
        if (CapabilityUtils.hasCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
            return CapabilityUtils.getCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.HEAT_TRANSFER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            return (T)Capabilities.HEAT_TRANSFER_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
}
