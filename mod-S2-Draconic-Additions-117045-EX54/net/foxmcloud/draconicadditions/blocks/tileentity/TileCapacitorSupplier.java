// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import scala.Int;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.foxmcloud.draconicadditions.items.Hermal;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.IChangeListener;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.redstoneflux.api.IEnergyProvider;
import com.brandon3055.brandonscore.blocks.TileEnergyInventoryBase;

public class TileCapacitorSupplier extends TileEnergyInventoryBase implements IEnergyProvider, IEnergyReceiver, ITickable, IChangeListener
{
    private int energyToExtract;
    public final ManagedBool active;
    public final ManagedBool powered;
    public final ManagedInt capacityBackup;
    public final ManagedInt energyBackup;
    public final ManagedInt rateBackup;
    public final ManagedBool isHermal;
    
    public TileCapacitorSupplier() {
        this.energyToExtract = 0;
        this.active = (ManagedBool)this.register("active", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.powered = (ManagedBool)this.register("powered", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.capacityBackup = (ManagedInt)this.register("capacityBackup", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().finish();
        this.energyBackup = (ManagedInt)this.register("energyBackup", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().finish();
        this.rateBackup = (ManagedInt)this.register("rateBackup", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().finish();
        this.isHermal = (ManagedBool)this.register("isHermal", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.setInventorySize(1);
        this.setEnergySyncMode().syncViaContainer();
        this.setCapacityAndTransfer(0, 0, 0);
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (this.getMaxEnergyStored() == 0 && this.capacityBackup.value > 0) {
            this.setCapacityAndTransfer(this.capacityBackup.value, this.rateBackup.value, this.rateBackup.value);
            this.energyStorage.setEnergyStored(this.energyBackup.value);
        }
        if (this.func_70301_a(0).func_190926_b() && this.active.value) {
            this.active.value = false;
        }
        else if (!this.func_70301_a(0).func_190926_b() && !this.active.value) {
            this.active.value = true;
        }
        if (this.isHermal.value) {
            this.energyStorage.setEnergyStored(this.capacityBackup.value);
        }
        this.sendEnergyToAll();
        this.backupValues();
    }
    
    public int sendEnergyToAll() {
        if (this.getEnergyStored() <= 0) {
            return 0;
        }
        for (final EnumFacing direction : EnumFacing.field_82609_l) {
            this.energyStorage.modifyEnergyStored(-this.sendEnergyTo(direction));
        }
        return 0;
    }
    
    public ItemStack insertItem(ItemStack stack) {
        if (!stack.func_190926_b()) {
            final ItemStack stackInClaws = this.func_70301_a(0);
            if (stackInClaws.func_190926_b() && (EnergyHelper.canExtractEnergy(stack) || ItemNBTHelper.getInteger(stack, "Energy", -1) >= 0)) {
                this.isHermal.value = (stack.func_77973_b() instanceof Hermal);
                final IEnergyContainerItem item = (IEnergyContainerItem)stack.func_77973_b();
                final int currentEnergy = item.getEnergyStored(stack);
                final int maxEnergy = item.getMaxEnergyStored(stack);
                final int transferRate = Math.max(item.extractEnergy(stack, Int.MaxValue(), true), item.receiveEnergy(stack, Int.MaxValue(), true));
                this.setCapacityAndTransfer(maxEnergy, transferRate, transferRate);
                this.energyStorage.setEnergyStored(currentEnergy);
                ItemNBTHelper.setInteger(stack, "Energy", 0);
                this.func_70299_a(0, stack.func_77946_l());
                stack = ItemStack.field_190927_a;
                this.backupValues();
                this.func_70296_d();
                this.updateBlock();
            }
        }
        return stack;
    }
    
    public ItemStack extractItem() {
        ItemStack stack = ItemStack.field_190927_a;
        final ItemStack stackInClaws = this.func_70301_a(0);
        if (!stackInClaws.func_190926_b()) {
            if (this.isHermal.value) {
                ItemNBTHelper.setInteger(stackInClaws, "Energy", ((Hermal)stackInClaws.func_77973_b()).getCapacity(stackInClaws));
            }
            else {
                ItemNBTHelper.setInteger(stackInClaws, "Energy", this.energyStorage.getEnergyStored());
            }
            this.energyStorage.setEnergyStored(0);
            this.setCapacityAndTransfer(0, 0, 0);
            stack = this.func_70304_b(0);
            this.backupValues();
            this.func_70296_d();
            this.updateBlock();
        }
        return stack;
    }
    
    protected void backupValues() {
        this.energyBackup.value = this.getEnergyStored();
        this.capacityBackup.value = this.getMaxEnergyStored();
        this.rateBackup.value = this.energyStorage.getMaxExtract();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return index == 0 && stack.func_77973_b() instanceof IEnergyContainerItem;
    }
    
    public void onNeighborChange(final BlockPos neighbor) {
        this.powered.value = this.field_145850_b.func_175640_z(this.field_174879_c);
    }
}
