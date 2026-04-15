// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityFurnace;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.IChangeListener;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyProvider;
import com.brandon3055.brandonscore.blocks.TileEnergyInventoryBase;

public class TileGenerator extends TileEnergyInventoryBase implements IEnergyProvider, ITickable, IChangeListener
{
    private int burnSpeed;
    private int EPBT;
    public final ManagedInt burnTime;
    public final ManagedInt burnTimeRemaining;
    public final ManagedBool active;
    public final ManagedBool powered;
    
    public TileGenerator() {
        this.burnSpeed = 6;
        this.EPBT = 14;
        this.burnTime = (ManagedInt)this.register("burnTime", (IManagedData)new ManagedInt(1)).saveToTile().saveToItem().syncViaContainer().finish();
        this.burnTimeRemaining = (ManagedInt)this.register("burnTimeRemaining", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaContainer().finish();
        this.active = (ManagedBool)this.register("active", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.powered = (ManagedBool)this.register("powered", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.setInventorySize(1);
        this.setEnergySyncMode().syncViaContainer();
        this.setCapacityAndTransfer(100000, 0, 1000);
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.active.value = (this.burnTimeRemaining.value > 0 && this.getEnergyStored() < this.getMaxEnergyStored());
        if (this.burnTimeRemaining.value > 0 && this.getEnergyStored() < this.getMaxEnergyStored()) {
            final ManagedInt burnTimeRemaining = this.burnTimeRemaining;
            burnTimeRemaining.value -= this.burnSpeed;
            this.energyStorage.modifyEnergyStored(this.burnSpeed * this.EPBT);
        }
        if (this.burnTimeRemaining.value <= 0 && this.getEnergyStored() < this.getMaxEnergyStored() && !this.powered.value) {
            this.tryRefuel();
        }
        this.energyStorage.modifyEnergyStored(-this.sendEnergyToAll());
    }
    
    public void tryRefuel() {
        if (this.burnTimeRemaining.value > 0 || this.getEnergyStored() >= this.getMaxEnergyStored()) {
            return;
        }
        ItemStack stack = this.func_70301_a(0);
        if (!stack.func_190926_b()) {
            final int itemBurnTime = TileEntityFurnace.func_145952_a(stack);
            if (itemBurnTime > 0) {
                if (stack.func_190916_E() == 1) {
                    stack = stack.func_77973_b().getContainerItem(stack);
                }
                else {
                    stack.func_190918_g(1);
                }
                this.func_70299_a(0, stack);
                this.burnTime.value = itemBurnTime;
                this.burnTimeRemaining.value = itemBurnTime;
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
        return TileEntityFurnace.func_145952_a(stack) > 0;
    }
    
    public void onNeighborChange(final BlockPos neighbor) {
        this.powered.value = this.field_145850_b.func_175640_z(this.field_174879_c);
    }
}
