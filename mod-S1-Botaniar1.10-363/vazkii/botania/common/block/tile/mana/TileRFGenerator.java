// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.common.block.tile.TileMod;

public class TileRFGenerator extends TileMod implements IManaReceiver, ITickable
{
    private static final int MANA_TO_FE = 10;
    private static final int MAX_ENERGY = 12800;
    private static final String TAG_MANA = "mana";
    int energy;
    private final IEnergyStorage energyHandler;
    
    public TileRFGenerator() {
        this.energy = 0;
        this.energyHandler = (IEnergyStorage)new IEnergyStorage() {
            public int getEnergyStored() {
                return TileRFGenerator.this.energy;
            }
            
            public int getMaxEnergyStored() {
                return 12800;
            }
            
            public boolean canExtract() {
                return false;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return 0;
            }
            
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return 0;
            }
            
            public boolean canReceive() {
                return false;
            }
        };
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> cap, @Nullable final EnumFacing side) {
        return cap == CapabilityEnergy.ENERGY || super.hasCapability((Capability)cap, side);
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> cap, @Nullable final EnumFacing side) {
        if (cap == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.energyHandler);
        }
        return (T)super.getCapability((Capability)cap, side);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            final int transfer = Math.min(this.energy, 1600);
            this.energy -= transfer;
            this.energy += this.transmitEnergy(transfer);
        }
    }
    
    private int transmitEnergy(int energy) {
        for (final EnumFacing e : EnumFacing.field_82609_l) {
            final BlockPos neighbor = this.func_174877_v().func_177972_a(e);
            if (this.field_145850_b.func_175667_e(neighbor)) {
                final TileEntity te = this.field_145850_b.func_175625_s(neighbor);
                if (te != null) {
                    IEnergyStorage storage = null;
                    if (te.hasCapability(CapabilityEnergy.ENERGY, e.func_176734_d())) {
                        storage = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, e.func_176734_d());
                    }
                    else if (te.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
                        storage = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
                    }
                    if (storage != null) {
                        energy -= storage.receiveEnergy(energy, false);
                        if (energy <= 0) {
                            return 0;
                        }
                    }
                }
            }
        }
        return energy;
    }
    
    public int getCurrentMana() {
        return this.energy / 10;
    }
    
    @Override
    public boolean isFull() {
        return this.energy >= 12800;
    }
    
    @Override
    public void recieveMana(final int mana) {
        this.energy = Math.min(12800, this.energy + mana * 10);
    }
    
    @Override
    public boolean canRecieveManaFromBursts() {
        return true;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.energy);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.energy = cmp.func_74762_e("mana");
    }
}
