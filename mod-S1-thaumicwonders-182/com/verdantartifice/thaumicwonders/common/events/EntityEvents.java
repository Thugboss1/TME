// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.armor.ItemVoidFortressArmor;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicwonders")
public class EntityEvents
{
    @SubscribeEvent
    public static void entityHurt(final LivingHurtEvent event) {
        if (event.getSource().func_76346_g() != null && event.getSource().func_76346_g() instanceof EntityPlayer) {
            final EntityPlayer leecher = (EntityPlayer)event.getSource().func_76346_g();
            final ItemStack helm = leecher.func_184582_a(EntityEquipmentSlot.HEAD);
            if (helm != null && !helm.func_190926_b() && helm.func_77973_b() instanceof ItemVoidFortressArmor && leecher.field_70170_p.field_73012_v.nextFloat() < event.getAmount() / 12.0f) {
                leecher.func_70691_i(1.0f);
            }
        }
    }
}
