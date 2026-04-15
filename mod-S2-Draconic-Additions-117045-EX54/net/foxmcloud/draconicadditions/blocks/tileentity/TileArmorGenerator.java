// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor;
import cofh.redstoneflux.api.IEnergyContainerItem;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedDouble;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.IChangeListener;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyProvider;

public class TileArmorGenerator extends TileChaosHolderBase implements IEnergyProvider, ITickable, IChangeListener
{
    private int burnSpeed;
    private int baseRFMult;
    public final ManagedInt burnTime;
    public final ManagedInt burnTimeRemaining;
    public final ManagedDouble burnSpeedMultiplier;
    public final ManagedBool active;
    public final ManagedBool powered;
    
    public TileArmorGenerator() {
        this.burnSpeed = 50;
        this.baseRFMult = 40;
        this.burnTime = (ManagedInt)this.register("burnTime", (IManagedData)new ManagedInt(1)).saveToTile().saveToItem().syncViaContainer().finish();
        this.burnTimeRemaining = (ManagedInt)this.register("burnTimeRemaining", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaContainer().finish();
        this.burnSpeedMultiplier = (ManagedDouble)this.register("burnSpeedMultiplier", (IManagedData)new ManagedDouble(1.0)).saveToTile().saveToItem().syncViaContainer().finish();
        this.active = (ManagedBool)this.register("active", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.powered = (ManagedBool)this.register("powered", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.setInventorySize(1);
        this.setEnergySyncMode().syncViaContainer();
        this.setCapacityAndTransfer(10000000, 0, 50000);
        this.setShouldRefreshOnBlockChange();
        this.setMaxChaos(0);
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.active.value = (this.burnTimeRemaining.value > 0 && this.getEnergyStored() < this.getMaxEnergyStored());
        if (this.burnTimeRemaining.value > 0 && this.getEnergyStored() < this.getMaxEnergyStored()) {
            int energyGen = (int)(this.burnSpeed * this.burnSpeedMultiplier.value);
            if (this.burnTimeRemaining.value < energyGen) {
                energyGen = this.burnTimeRemaining.value;
            }
            final ManagedInt burnTimeRemaining = this.burnTimeRemaining;
            burnTimeRemaining.value -= energyGen;
            this.energyStorage.modifyEnergyStored(energyGen);
        }
        if (this.burnTimeRemaining.value <= 0 && this.getEnergyStored() < this.getMaxEnergyStored() && !this.powered.value) {
            this.refuel();
        }
        this.energyStorage.modifyEnergyStored(-this.sendEnergyToAll());
    }
    
    public void refuel() {
        if (this.burnTimeRemaining.value > 0 || this.getEnergyStored() >= this.getMaxEnergyStored()) {
            return;
        }
        ItemStack stack = this.func_70301_a(0);
        if (!stack.func_190926_b() && !(stack.func_77973_b() instanceof IEnergyContainerItem)) {
            if (!(stack.func_77973_b() instanceof ItemArmor)) {
                throw new Error("There was a non-armor item in a Armor Generator!  This should never happen...");
            }
            final ItemArmor item = (ItemArmor)stack.func_77973_b();
            int itemBurnTime = item.field_77879_b * (item.getMaxDamage(stack) - item.getDamage(stack) + 1) * this.baseRFMult;
            this.burnSpeedMultiplier.value = Math.round((item.field_189415_e > 0.0f) ? (1.0f + item.field_189415_e) : 1.0f);
            if (stack.func_77948_v()) {
                final NBTTagList list = stack.func_77986_q();
                if (list != null) {
                    double lvls = 1.0;
                    for (int i = 0; i < list.func_74745_c(); ++i) {
                        final NBTTagCompound compound = list.func_150305_b(i);
                        lvls += compound.func_74765_d("lvl") / 5.0;
                    }
                    itemBurnTime *= (int)lvls;
                    this.burnSpeedMultiplier.value *= lvls;
                }
            }
            if (itemBurnTime > 0) {
                if (stack.func_190916_E() == 1) {
                    stack = stack.func_77973_b().getContainerItem(stack);
                }
                else {
                    stack.func_190918_g(1);
                }
                this.func_70299_a(0, stack);
                final ManagedDouble burnSpeedMultiplier = this.burnSpeedMultiplier;
                burnSpeedMultiplier.value *= 1.0 + this.chaos.value / 80.0;
                this.burnTime.value = (int)(itemBurnTime * (1.0 + this.chaos.value / 80.0));
                this.burnTimeRemaining.value = this.burnTime.value;
                if (this.chaos.value > 0) {
                    final ManagedInt chaos = this.chaos;
                    chaos.value -= (int)Math.floor(Math.random() * (this.chaos.value / 100));
                }
            }
        }
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return super.extractEnergy(from, maxExtract, simulate);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return super.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return super.getMaxEnergyStored();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return index == 0 && stack.func_77973_b() instanceof ItemArmor;
    }
    
    public void onNeighborChange(final BlockPos neighbor) {
        this.powered.value = this.field_145850_b.func_175640_z(this.field_174879_c);
    }
}
