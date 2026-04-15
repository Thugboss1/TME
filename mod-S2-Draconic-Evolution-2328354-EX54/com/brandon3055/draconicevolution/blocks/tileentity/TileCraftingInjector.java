// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.machines.CraftingInjector;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.EnergyHandlerWrapper;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.brandonscore.lib.Vec3I;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.brandonscore.lib.datamanager.ManagedLong;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.draconicevolution.api.IExtendedRFStorage;
import com.brandon3055.draconicevolution.api.fusioncrafting.ICraftingInjector;
import cofh.redstoneflux.api.IEnergyReceiver;
import com.brandon3055.brandonscore.blocks.TileInventoryBase;

public class TileCraftingInjector extends TileInventoryBase implements IEnergyReceiver, ICraftingInjector, IExtendedRFStorage
{
    public final ManagedByte facing;
    private final ManagedLong energy;
    private final ManagedVec3I lastCorePos;
    public final ManagedBool singleItem;
    public IFusionCraftingInventory currentCraftingInventory;
    private int chargeSpeedModifier;
    
    public TileCraftingInjector() {
        this.facing = (ManagedByte)this.register("facing", (IManagedData)new ManagedByte(0)).syncViaTile().saveToTile().trigerUpdate().finish();
        this.energy = (ManagedLong)this.register("energy", (IManagedData)new ManagedLong(0L)).syncViaTile().saveToTile().finish();
        this.lastCorePos = (ManagedVec3I)this.register("lastCorePos", (IManagedData)new ManagedVec3I(new Vec3I(0, 0, 0))).syncViaTile().saveToTile().finish();
        this.singleItem = (ManagedBool)this.register("singleItem", (IManagedData)new ManagedBool(DEConfig.injectorSingleItemDefault)).syncViaTile().saveToTile().finish();
        this.currentCraftingInventory = null;
        this.chargeSpeedModifier = 300;
        this.setInventorySize(1);
        this.setShouldRefreshOnBlockChange();
    }
    
    public void updateBlock() {
        super.updateBlock();
        super.update();
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        this.validateCraftingInventory();
        if (this.currentCraftingInventory != null) {
            final long maxRFPerTick = this.currentCraftingInventory.getIngredientEnergyCost() / this.chargeSpeedModifier;
            final long maxAccept = Math.min(maxReceive, Math.min(this.currentCraftingInventory.getIngredientEnergyCost() - this.energy.value, maxRFPerTick));
            if (!simulate) {
                final ManagedLong energy = this.energy;
                energy.value += maxAccept;
            }
            super.update();
            return (int)maxAccept;
        }
        return 0;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return (int)Math.min(2147483647L, this.getExtendedStorage());
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return (int)Math.min(2147483647L, this.getExtendedCapacity());
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return from != EnumFacing.func_82600_a((int)this.facing.value);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new EnergyHandlerWrapper((TileEntity)this, facing));
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public int getPedestalTier() {
        final String tier = (String)this.getState((Block)DEFeatures.craftingInjector).func_177229_b((IProperty)CraftingInjector.TIER);
        return CraftingInjector.TIER.toMeta(tier);
    }
    
    public ItemStack getStackInPedestal() {
        return this.func_70301_a(0);
    }
    
    public void setStackInPedestal(final ItemStack stack) {
        this.func_70299_a(0, stack);
    }
    
    public boolean setCraftingInventory(final IFusionCraftingInventory craftingInventory) {
        if (craftingInventory == null) {
            this.currentCraftingInventory = null;
            return false;
        }
        if (this.validateCraftingInventory() && !this.field_145850_b.field_72995_K) {
            return false;
        }
        this.currentCraftingInventory = craftingInventory;
        this.lastCorePos.vec = new Vec3I(((TileEntity)craftingInventory).func_174877_v());
        this.chargeSpeedModifier = 300 - this.getPedestalTier() * 80;
        return true;
    }
    
    public EnumFacing getDirection() {
        return EnumFacing.func_82600_a((int)this.facing.value);
    }
    
    public long getInjectorCharge() {
        return this.energy.value;
    }
    
    private boolean validateCraftingInventory() {
        if (!this.getStackInPedestal().func_190926_b() && this.currentCraftingInventory != null && this.currentCraftingInventory.craftingInProgress() && !((TileEntity)this.currentCraftingInventory).func_145837_r()) {
            return true;
        }
        this.currentCraftingInventory = null;
        return false;
    }
    
    public void onCraft() {
        if (this.currentCraftingInventory != null) {
            this.energy.value = 0L;
        }
    }
    
    public int func_70297_j_() {
        return this.singleItem.value ? 1 : 64;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.inventoryStacks.set(index, (Object)stack);
        this.func_70296_d();
        final TileEntity tile = this.field_145850_b.func_175625_s(this.lastCorePos.vec.getPos());
        if (tile instanceof IFusionCraftingInventory) {
            this.field_145850_b.func_175685_c(tile.func_174877_v(), tile.func_145838_q(), true);
        }
        this.updateBlock();
    }
    
    public long getExtendedStorage() {
        return this.energy.value;
    }
    
    public long getExtendedCapacity() {
        this.validateCraftingInventory();
        if (this.currentCraftingInventory != null) {
            this.currentCraftingInventory.getIngredientEnergyCost();
        }
        return 0L;
    }
}
