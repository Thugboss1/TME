// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.common.MinecraftForge;
import com.google.common.collect.Sets;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.item.Item;
import java.util.HashSet;

public class ItemEntityInteractionOverride
{
    public static final HashSet<Item> items;
    
    @SubscribeEvent
    public void allowItemToInteract(final PlayerInteractEvent.EntityInteract event) {
        final EntityPlayer player = event.getEntityPlayer();
        final EnumHand hand = event.getHand();
        final ItemStack itemstack = player.func_184586_b(hand);
        if (StackHelper.isNonNull(itemstack) && ItemEntityInteractionOverride.items.contains(itemstack.func_77973_b())) {
            final Entity entity = event.getTarget();
            if (entity instanceof EntityLivingBase && itemstack.func_111282_a(player, (EntityLivingBase)entity, hand)) {
                if (StackHelper.getStacksize(itemstack) <= 0) {
                    player.field_71071_by.func_184437_d(itemstack);
                }
                event.setCanceled(true);
            }
        }
    }
    
    static {
        items = Sets.newHashSet();
        MinecraftForge.EVENT_BUS.register((Object)new ItemEntityInteractionOverride());
    }
}
