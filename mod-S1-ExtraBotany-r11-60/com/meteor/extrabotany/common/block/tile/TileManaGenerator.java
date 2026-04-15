// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.tile;

import java.util.List;
import com.google.common.base.Predicates;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.mana.TileSpreader;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.IEnergyStorage;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import vazkii.botania.api.mana.IManaReceiver;
import net.minecraft.util.ITickable;
import vazkii.botania.common.block.tile.TileMod;

public class TileManaGenerator extends TileMod implements ITickable, IManaReceiver, ISparkAttachable
{
    private static final String TAG_MANA = "mana";
    private static final String TAG_ENERGY = "energy";
    int mana;
    public int energy;
    private static final int MAX_ENERGY;
    private final IEnergyStorage energyHandler;
    
    public TileManaGenerator() {
        this.energy = 0;
        this.energyHandler = (IEnergyStorage)new IEnergyStorage() {
            public int getEnergyStored() {
                return TileManaGenerator.this.energy;
            }
            
            public int getMaxEnergyStored() {
                return TileManaGenerator.MAX_ENERGY;
            }
            
            public boolean canExtract() {
                return this.getEnergyStored() > 0;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                final int available = this.getEnergyStored();
                if (!simulate) {
                    TileManaGenerator.this.energy = Math.max(this.getEnergyStored() - maxExtract, 0);
                }
                return Math.min(maxExtract, available);
            }
            
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                final int space = this.getMaxEnergyStored() - this.getEnergyStored();
                if (!simulate) {
                    TileManaGenerator.this.energy = Math.min(this.getEnergyStored() + maxReceive, this.getMaxEnergyStored());
                }
                return Math.min(space, maxReceive);
            }
            
            public boolean canReceive() {
                return this.getEnergyStored() < this.getMaxEnergyStored();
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
        if (!ConfigHandler.DISABLE_MANAGENERATOR) {
            return;
        }
        final int speed = ConfigHandler.MG_TRANSFERSPEED;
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
                        this.recieveEnergy(storage.extractEnergy(1000, false));
                    }
                    if (te instanceof TileSpreader) {
                        final TileSpreader p = (TileSpreader)te;
                        if (this.getCurrentMana() >= speed && p.getCurrentMana() < p.getMaxMana()) {
                            final int current = Math.min(speed, p.getMaxMana() - p.getCurrentMana());
                            p.recieveMana(current);
                            this.recieveMana(-current);
                        }
                    }
                }
            }
        }
        if (this.energy >= 1000) {
            this.recieveEnergy(-1000);
            this.recieveMana(ConfigHandler.MG_CONVERT);
        }
    }
    
    public boolean canRecieveManaFromBursts() {
        return true;
    }
    
    public boolean isFull() {
        return this.energy >= TileManaGenerator.MAX_ENERGY;
    }
    
    public void recieveEnergy(final int mana) {
        this.energy = Math.min(TileManaGenerator.MAX_ENERGY, this.energy + mana);
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.min(1000000, this.mana + mana);
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74768_a("energy", this.energy);
    }
    
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
        this.energy = cmp.func_74762_e("energy");
    }
    
    public boolean areIncomingTranfersDone() {
        return false;
    }
    
    public void attachSpark(final ISparkEntity arg0) {
    }
    
    public boolean canAttachSpark(final ItemStack arg0) {
        return true;
    }
    
    public ISparkEntity getAttachedSpark() {
        final List sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    public int getAvailableSpaceForMana() {
        final int space = Math.max(0, 1000000 - this.getCurrentMana());
        if (space > 0) {
            return space;
        }
        return 0;
    }
    
    static {
        MAX_ENERGY = ConfigHandler.MG_MAXENERGY;
    }
}
