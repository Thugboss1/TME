// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.armor.goblinslayer;

import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.EntityEquipmentSlot;

public class ItemGoblinSlayerHelm extends ItemGoblinSlayerArmor
{
    public ItemGoblinSlayerHelm() {
        super(EntityEquipmentSlot.HEAD, "goblinslayerhelm");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        super.onArmorTick(world, player, stack);
        if (this.hasArmorSet(player)) {
            ExtraBotanyAPI.unlockAdvancement(player, "armorsetGS");
            if (world.func_72935_r() && player.func_70996_bM() && player.field_70173_aa % 25 == 0) {
                player.func_70691_i(1.0f);
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerAttacked(final LivingHurtEvent event) {
        final Entity target = (Entity)event.getEntityLiving();
        if (target instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)target;
            if (this.hasArmorSet(player) && player.func_130014_f_().func_72935_r()) {
                event.setAmount(event.getAmount() * 0.65f);
            }
        }
    }
    
    @SubscribeEvent
    public void onEntityAttacked(final LivingHurtEvent event) {
        final Entity attacker = event.getSource().func_76364_f();
        if (attacker instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)attacker;
            if (this.hasArmorSet(player) && player.func_130014_f_().func_72935_r() && event.getEntityLiving().func_70668_bt() != EnumCreatureAttribute.UNDEAD) {
                event.setAmount(event.getAmount() * 1.35f);
            }
        }
    }
}
