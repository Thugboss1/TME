// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.tiles.devices;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.common.world.aura.AuraHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import thaumcraft.common.lib.utils.BlockStateUtils;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.ITickable;
import thaumcraft.common.tiles.TileThaumcraft;

public class TileVisGenerator extends TileThaumcraft implements ITickable, IEnergyStorage
{
    protected int energy;
    protected final int capacity = 1000;
    protected final int maxExtract = 20;
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && BlockStateUtils.isEnabled(this.func_145832_p())) {
            this.recharge();
            final EnumFacing face = BlockStateUtils.getFacing(this.func_145832_p());
            final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v().func_177972_a(face));
            final Block block = state.func_177230_c();
            if (block.hasTileEntity(state)) {
                final TileEntity tileentity = this.func_145831_w().func_175625_s(this.func_174877_v().func_177972_a(face));
                if (tileentity != null && tileentity.hasCapability(CapabilityEnergy.ENERGY, face.func_176734_d())) {
                    final IEnergyStorage capability = (IEnergyStorage)tileentity.getCapability(CapabilityEnergy.ENERGY, face.func_176734_d());
                    if (capability.canReceive()) {
                        int energyExtracted = Math.min(this.energy, 20);
                        energyExtracted = capability.receiveEnergy(energyExtracted, false);
                        if (energyExtracted > 0) {
                            this.energy -= energyExtracted;
                            this.func_70296_d();
                            if (this.energy == 0) {
                                this.syncTile(false);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void recharge() {
        if (this.energy == 0) {
            final float vis = AuraHandler.drainVis(this.func_145831_w(), this.func_174877_v(), 1.0f, false);
            this.energy = (int)(vis * 1000.0f);
            this.func_70296_d();
            this.syncTile(false);
        }
    }
    
    @Override
    public void readSyncNBT(final NBTTagCompound nbt) {
        this.energy = nbt.func_74762_e("energy");
    }
    
    @Override
    public NBTTagCompound writeSyncNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("energy", this.energy);
        return nbt;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        final EnumFacing face = BlockStateUtils.getFacing(this.func_145832_p());
        return (face == facing && capability == CapabilityEnergy.ENERGY) || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        final EnumFacing face = BlockStateUtils.getFacing(this.func_145832_p());
        if (face == facing && capability == CapabilityEnergy.ENERGY) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return this.energy;
    }
    
    public int getMaxEnergyStored() {
        return 1000;
    }
    
    public boolean canExtract() {
        return true;
    }
    
    public boolean canReceive() {
        return false;
    }
}
