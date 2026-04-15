// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.energy;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import li.cil.scannable.common.config.Settings;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagInt;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.energy.EnergyStorage;

public final class EnergyStorageScanner extends EnergyStorage implements INBTSerializable<NBTTagInt>
{
    private static final String TAG_ENERGY = "energy";
    private final ItemStack container;
    
    public EnergyStorageScanner(final ItemStack container) {
        super(Settings.getEnergyCapacityScanner());
        this.container = container;
    }
    
    public void updateFromNBT() {
        final NBTTagCompound nbt = this.container.func_77978_p();
        if (nbt != null && nbt.func_150297_b("energy", 3)) {
            this.deserializeNBT((NBTTagInt)nbt.func_74781_a("energy"));
        }
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        if (!Settings.useEnergy()) {
            return 0;
        }
        final int energyReceived = super.receiveEnergy(maxReceive, simulate);
        if (!simulate && energyReceived != 0) {
            this.container.func_77983_a("energy", (NBTBase)this.serializeNBT());
        }
        return energyReceived;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        if (!Settings.useEnergy()) {
            return 0;
        }
        final int energyExtracted = super.extractEnergy(maxExtract, simulate);
        if (!simulate && energyExtracted != 0) {
            this.container.func_77983_a("energy", (NBTBase)this.serializeNBT());
        }
        return energyExtracted;
    }
    
    public NBTTagInt serializeNBT() {
        return new NBTTagInt(this.energy);
    }
    
    public void deserializeNBT(final NBTTagInt nbt) {
        this.energy = nbt.func_150287_d();
    }
}
