// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import com.brandon3055.brandonscore.lib.IChangeListener;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyReceiver;

public class TileChaosLiquefier extends TileChaosHolderBase implements IEnergyReceiver, ITickable, IChangeListener
{
    private int chargeRate;
    public int maxCharge;
    public final ManagedInt charge;
    public final ManagedInt chargeTo;
    public final ManagedBool active;
    public final ManagedBool powered;
    
    public TileChaosLiquefier() {
        this.chargeRate = 10000000;
        this.maxCharge = 200;
        this.charge = (ManagedInt)this.register("charge", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.chargeTo = (ManagedInt)this.register("chargeTo", (IManagedData)new ManagedInt(this.maxCharge)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.active = (ManagedBool)this.register("active", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.powered = (ManagedBool)this.register("powered", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().trigerUpdate().finish();
        this.setInventorySize(1);
        this.setEnergySyncMode().syncViaContainer();
        this.setCapacityAndTransfer(2000000000, 20000000, 20000000);
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        super.update();
        if (this.field_145850_b.field_72995_K) {
            if (this.active.value) {
                if (this.charge.value >= 0 && this.charge.value < this.chargeTo.value - 1) {
                    final float beamPitch = 1.5f * this.charge.value / this.maxCharge + 0.5f;
                    this.field_145850_b.func_184134_a(this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() + 0.5, DESoundHandler.beam, SoundCategory.BLOCKS, 0.2f, beamPitch, false);
                }
                else {
                    this.field_145850_b.func_184134_a(this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() + 0.5, DESoundHandler.boom, SoundCategory.BLOCKS, 1.0f, 2.0f, false);
                }
            }
        }
        else {
            this.active.value = (this.charge.value > 0);
            final ItemStack stack = this.func_70301_a(0);
            if (!stack.func_190926_b() && this.func_94041_b(0, stack) && this.chaos.value < this.getMaxChaos()) {
                final int finalCharge = this.calcCharge(stack);
                if (finalCharge != this.chargeTo.value) {
                    this.chargeTo.value = finalCharge;
                }
                if (this.energyStorage.getEnergyStored() >= this.chargeRate) {
                    final ManagedInt charge = this.charge;
                    ++charge.value;
                    this.energyStorage.modifyEnergyStored(-this.chargeRate);
                    if (this.charge.value >= this.chargeTo.value) {
                        this.discharge();
                    }
                }
                else if (this.charge.value > 0) {
                    final ManagedInt charge2 = this.charge;
                    --charge2.value;
                }
            }
            else if (this.charge.value > 0) {
                final ManagedInt charge3 = this.charge;
                --charge3.value;
            }
        }
    }
    
    public void discharge() {
        ItemStack stack = this.func_70301_a(0);
        final ManagedInt chaos = this.chaos;
        chaos.value += this.calcChaos(stack);
        if (this.chaos.value > this.getMaxChaos()) {
            this.chaos.value = this.getMaxChaos();
        }
        stack.func_190918_g(1);
        if (stack.func_190916_E() == 0) {
            stack = ItemStack.field_190927_a;
        }
        this.charge.value = 0;
    }
    
    public int calcChaos(final ItemStack stack) {
        if (!this.func_94041_b(0, stack)) {
            return 0;
        }
        switch (stack.func_77973_b().getMetadata(stack)) {
            case 0: {
                return 1300;
            }
            case 1: {
                return 150;
            }
            case 2: {
                return 17;
            }
            case 3: {
                return 2;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int calcCharge(final ItemStack stack) {
        if (!this.func_94041_b(0, stack)) {
            return 0;
        }
        switch (stack.func_77973_b().getMetadata(stack)) {
            case 0: {
                return this.maxCharge;
            }
            case 1: {
                return this.maxCharge / 2;
            }
            case 2: {
                return this.maxCharge / 4;
            }
            case 3: {
                return this.maxCharge / 8;
            }
            default: {
                return this.maxCharge;
            }
        }
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return stack.func_77973_b() == Item.func_111206_d("draconicevolution:chaos_shard") || stack.func_77973_b() == Item.func_111206_d("draconicadditions:chaos_heart");
    }
    
    public void onNeighborChange(final BlockPos neighbor) {
        this.powered.value = this.field_145850_b.func_175640_z(this.field_174879_c);
    }
}
