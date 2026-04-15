// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyReceiver;
import com.brandon3055.brandonscore.blocks.TileEnergyInventoryBase;

public class TileEnergyInfuser extends TileEnergyInventoryBase implements IEnergyReceiver, ITickable
{
    public final ManagedBool running;
    public final ManagedBool charging;
    public float rotation;
    
    public TileEnergyInfuser() {
        this.running = (ManagedBool)this.register("running", (IManagedData)new ManagedBool(false)).syncViaTile().finish();
        this.charging = (ManagedBool)this.register("charging", (IManagedData)new ManagedBool(false)).syncViaTile().finish();
        this.rotation = 0.0f;
        this.setCapacityAndTransfer(10000000, 10000000, 10000000);
        this.setInventorySize(1);
        this.setEnergySyncMode().syncViaContainer();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            this.spawnParticles();
        }
        else {
            super.update();
            final ItemStack stack = this.func_70301_a(0);
            if (EnergyHelper.canReceiveEnergy(stack)) {
                final int maxAccept = EnergyHelper.insertEnergy(stack, this.energyStorage.getMaxExtract(), true);
                this.running.value = (maxAccept > 0);
                final int transferred = this.energyStorage.extractEnergy(EnergyHelper.insertEnergy(stack, Math.min(this.energyStorage.getEnergyStored(), this.energyStorage.getMaxExtract()), false), false);
                this.charging.value = (transferred > 0);
            }
            else {
                final ManagedBool running = this.running;
                final ManagedBool charging = this.charging;
                final boolean b = false;
                charging.value = b;
                running.value = b;
            }
        }
        if (this.running.value) {
            ++this.rotation;
        }
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return EnergyHelper.canReceiveEnergy(stack);
    }
    
    @SideOnly(Side.CLIENT)
    private void spawnParticles() {
        if (this.field_145850_b.field_72995_K && this.running.value && this.charging.value) {
            for (int i = 0; i < 4; ++i) {
                final double rotation = this.rotation / 180.0f * 3.141592653589793 + i * 1.5707963267948966;
                Vec3D spawn = new Vec3D(this.field_174879_c).add(0.5, 0.5, 0.5).add(Math.sin(rotation) * 0.33, 0.3, Math.cos(rotation) * 0.33);
                final Vec3D target = new Vec3D(this.field_174879_c).add(0.5, 0.7, 0.5);
                BCEffectHandler.spawnFX(DEParticles.INFUSER, this.field_145850_b, spawn, target, new int[] { 0 });
                final double xRand = 0.4 + this.field_145850_b.field_73012_v.nextDouble() * 0.7;
                final double yRand = this.field_145850_b.field_73012_v.nextDouble() * 0.45;
                spawn = new Vec3D(this.field_174879_c).add(0.5, 0.45, 0.5).add(Math.sin(rotation) * xRand, yRand, Math.cos(rotation) * xRand);
                BCEffectHandler.spawnFX(DEParticles.INFUSER, this.field_145850_b, spawn, target, new int[] { 1 });
            }
        }
    }
    
    public boolean hasFastRenderer() {
        return false;
    }
}
