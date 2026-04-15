// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.util.ResourceLocation;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.EntityAuraFire;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.common.core.network.AbstractPacket;
import com.meteor.extrabotany.common.core.network.ExtraBotanyNetwork;
import com.meteor.extrabotany.common.core.network.PacketLeftClickJingwei;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.MinecraftForge;
import com.meteor.extrabotany.api.item.IAdvancementRequired;

public class ItemJingweiFeather extends ItemBauble implements IAdvancementRequired
{
    public ItemJingweiFeather() {
        super("jingweifeather");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickEmpty evt) {
        if (evt.getItemStack().func_190926_b()) {
            ExtraBotanyNetwork.sendToServer(new PacketLeftClickJingwei());
        }
    }
    
    @SubscribeEvent
    public void attackEntity(final AttackEntityEvent evt) {
        if (!evt.getEntityPlayer().field_70170_p.field_72995_K) {
            this.trySpawnFireball(evt.getEntityPlayer());
        }
    }
    
    public void trySpawnFireball(final EntityPlayer player) {
        if (player.func_184614_ca().func_190926_b() && BaublesApi.isBaubleEquipped(player, (Item)this) != -1 && player.func_184825_o(0.0f) == 1.0f) {
            final EntityAuraFire aura = new EntityAuraFire(player.field_70170_p, (EntityLivingBase)player);
            aura.shoot((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 0.8f, 1.0f);
            if (!player.field_70170_p.field_72995_K) {
                player.field_70170_p.func_72838_d((Entity)aura);
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.TRINKET;
    }
    
    @Override
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.JINGWEI_FEATHER_ID;
    }
}
