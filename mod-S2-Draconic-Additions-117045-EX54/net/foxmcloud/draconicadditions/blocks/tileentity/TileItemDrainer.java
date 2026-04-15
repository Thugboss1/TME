// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import scala.Int;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.IChangeListener;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyProvider;

public class TileItemDrainer extends TileChaosHolderBase implements IEnergyProvider, ITickable, IChangeListener
{
    private int cooldownRatio;
    private boolean clientPlayedSound;
    public final ManagedInt cooldownTime;
    public final ManagedInt cooldownTimeRemaining;
    public final ManagedInt fakeCapacity;
    public final ManagedBool active;
    public final ManagedBool powered;
    
    public TileItemDrainer() {
        this.cooldownRatio = 100000;
        this.clientPlayedSound = true;
        this.cooldownTime = (ManagedInt)this.register("cooldownTime", (IManagedData)new ManagedInt(1)).saveToTile().saveToItem().syncViaContainer().finish();
        this.cooldownTimeRemaining = (ManagedInt)this.register("cooldownTimeRemaining", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaContainer().finish();
        this.fakeCapacity = (ManagedInt)this.register("fakeCapacity", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaContainer().finish();
        this.active = (ManagedBool)this.register("active", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.powered = (ManagedBool)this.register("powered", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.setInventorySize(1);
        this.setEnergySyncMode().syncViaContainer();
        this.setCapacityAndTransfer(Int.MaxValue(), 0, 1000000);
        this.setShouldRefreshOnBlockChange();
        this.setMaxChaos(0);
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            if (this.active.value && !this.clientPlayedSound) {
                this.field_145850_b.func_184134_a(this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() + 0.5, DESoundHandler.boom, SoundCategory.BLOCKS, 1.0f, 2.0f, false);
                this.clientPlayedSound = true;
            }
            else if (!this.active.value && this.clientPlayedSound) {
                this.clientPlayedSound = false;
            }
            return;
        }
        this.active.value = (this.cooldownTimeRemaining.value > 2);
        if (this.cooldownTimeRemaining.value > 0) {
            final ManagedInt cooldownTimeRemaining = this.cooldownTimeRemaining;
            --cooldownTimeRemaining.value;
        }
        if (this.cooldownTimeRemaining.value == 0 && this.cooldownTime.value > 0) {
            this.cooldownTime.value = 0;
        }
        if (this.cooldownTimeRemaining.value <= 0 && this.getEnergyStored() == 0 && !this.powered.value) {
            this.extractEnergy();
        }
        this.energyStorage.modifyEnergyStored(-this.sendEnergyToAll());
        if (this.energyStorage.getEnergyStored() == 0 && this.fakeCapacity.value > 0) {
            this.fakeCapacity.value = 0;
        }
    }
    
    public void extractEnergy() {
        if (this.cooldownTimeRemaining.value > 0 || this.getEnergyStored() > 0) {
            return;
        }
        final ItemStack stack = this.func_70301_a(0);
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof IEnergyContainerItem && ItemNBTHelper.getInteger(stack, "Energy", 0) > 0) {
            final int energyToExtract = ItemNBTHelper.getInteger(stack, "Energy", 0);
            this.cooldownTime.value = energyToExtract / this.cooldownRatio;
            this.cooldownTimeRemaining.value = this.cooldownTime.value;
            this.fakeCapacity.value = energyToExtract;
            this.energyStorage.modifyEnergyStored(energyToExtract);
            ItemNBTHelper.setInteger(stack, "Energy", 0);
        }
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
