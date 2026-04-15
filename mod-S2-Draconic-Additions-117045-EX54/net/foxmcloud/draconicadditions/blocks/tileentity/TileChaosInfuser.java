// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.blocks.tileentity;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import net.minecraft.item.ItemStack;
import net.foxmcloud.draconicadditions.items.IChaosContainer;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.IChangeListener;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyReceiver;

public class TileChaosInfuser extends TileChaosHolderBase implements IEnergyReceiver, ITickable, IChangeListener
{
    private int chargeRate;
    public int maxCharge;
    public final ManagedBool active;
    public final ManagedBool powered;
    
    public TileChaosInfuser() {
        this.chargeRate = 1000000;
        this.maxCharge = 200;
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
                final float beamPitch = (float)(0.5 + Math.random() * 0.10000000149011612);
                this.field_145850_b.func_184134_a(this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p() + 0.5, DESoundHandler.beam, SoundCategory.BLOCKS, 0.2f, beamPitch, false);
            }
        }
        else {
            final ItemStack stack = this.func_70301_a(0);
            if (!stack.func_190926_b() && this.func_94041_b(0, stack) && this.chaos.value > 0) {
                final IChaosContainer chaosItem = (IChaosContainer)stack.func_77973_b();
                if (chaosItem.getMaxChaos(stack) > 0 && chaosItem.getChaos(stack) < chaosItem.getMaxChaos(stack) && this.energyStorage.getEnergyStored() >= this.chargeRate) {
                    this.active.value = true;
                    this.energyStorage.modifyEnergyStored(-this.chargeRate);
                    final ManagedInt chaos = this.chaos;
                    chaos.value += chaosItem.addChaos(stack, 1) - 1;
                }
                else {
                    this.active.value = false;
                }
            }
            else {
                this.active.value = false;
            }
        }
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return stack.func_77973_b() instanceof IChaosContainer;
    }
    
    public void onNeighborChange(final BlockPos neighbor) {
        this.powered.value = this.field_145850_b.func_175640_z(this.field_174879_c);
    }
}
