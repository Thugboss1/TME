// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;

public class InertiaCancelRing extends EnergyBauble
{
    @Override
    protected int getCapacity(final ItemStack stack) {
        return BaubleStats.INERTIA_RING_BASE_CAPACITY;
    }
    
    @Override
    protected int getMaxReceive(final ItemStack stack) {
        return BaubleStats.INERTIA_RING_MAX_RECIEVE;
    }
    
    @Override
    public BaubleType getBaubleType(final ItemStack stack) {
        return BaubleType.RING;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        final EntityPlayer player = (EntityPlayer)entity;
        final InertiaCancelRing ring = (InertiaCancelRing)stack.func_77973_b();
        if (player.field_71075_bZ.field_75100_b && ring.getEnergyStored(stack) >= BaubleStats.INERTIA_RING_RF_USAGE) {
            ring.modifyEnergy(stack, -BaubleStats.INERTIA_RING_RF_USAGE);
            if (player.field_191988_bg == 0.0f && player.field_70702_br == 0.0f) {
                final EntityPlayer entityPlayer = player;
                entityPlayer.field_70159_w *= 0.5;
                final EntityPlayer entityPlayer2 = player;
                entityPlayer2.field_70179_y *= 0.5;
            }
        }
    }
}
