// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.LangUtils;
import mekanism.common.tier.InductionCellTier;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.tile.prefab.TileEntityBasicBlock;

public class TileEntityInductionCell extends TileEntityBasicBlock implements IStrictEnergyStorage
{
    public InductionCellTier tier;
    public double electricityStored;
    
    public TileEntityInductionCell() {
        this.tier = InductionCellTier.BASIC;
    }
    
    @Override
    public void onUpdate() {
    }
    
    public String getName() {
        return LangUtils.localize(this.func_145838_q().func_149739_a() + ".InductionCell" + this.tier.getBaseTier().getSimpleName() + ".name");
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final InductionCellTier prevTier = this.tier;
            this.tier = InductionCellTier.values()[dataStream.readInt()];
            super.handlePacketData(dataStream);
            this.electricityStored = dataStream.readDouble();
            if (prevTier != this.tier) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        data.add((Object)this.tier.ordinal());
        super.getNetworkedData(data);
        data.add((Object)this.electricityStored);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.tier = InductionCellTier.values()[nbtTags.func_74762_e("tier")];
        this.electricityStored = nbtTags.func_74769_h("electricityStored");
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        nbtTags.func_74780_a("electricityStored", this.electricityStored);
        return nbtTags;
    }
    
    @Override
    public double getEnergy() {
        return this.electricityStored;
    }
    
    @Override
    public void setEnergy(final double energy) {
        this.electricityStored = Math.min(energy, this.getMaxEnergy());
    }
    
    @Override
    public double getMaxEnergy() {
        return this.tier.getMaxEnergy();
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.ENERGY_STORAGE_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.ENERGY_STORAGE_CAPABILITY) {
            return (T)Capabilities.ENERGY_STORAGE_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, facing);
    }
}
