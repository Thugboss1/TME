// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumHand;
import net.minecraft.stats.StatList;
import com.rwtema.extrautils2.XUProxy;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.XURandom;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.MinecraftForge;

public class CreativeEPHandler
{
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new CreativeEPHandler());
    }
    
    @SubscribeEvent
    public void enderRightClick(final PlayerInteractEvent.RightClickItem event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (!player.field_71075_bZ.field_75098_d) {
            return;
        }
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        if (StackHelper.isNull(currentItem) || currentItem.func_77973_b() != Items.field_151079_bi) {
            return;
        }
        final World worldIn = event.getWorld();
        event.setCanceled(true);
        worldIn.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187595_bc, SoundCategory.NEUTRAL, 0.5f, 0.4f / (XURandom.rand.nextFloat() * 0.4f + 0.8f));
        if (!worldIn.field_72995_K) {
            worldIn.func_72838_d((Entity)new EntityEnderPearl(worldIn, (EntityLivingBase)player));
        }
        else {
            ExtraUtils2.proxy.run(XUProxy.sendRightClick);
        }
        player.func_71029_a(StatList.func_188057_b(Items.field_151079_bi));
        StackHelper.decrease(currentItem);
        if (StackHelper.isEmpty(currentItem)) {
            player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, StackHelper.empty());
            ForgeEventFactory.onPlayerDestroyItem(player, currentItem, EnumHand.MAIN_HAND);
        }
        if (player instanceof EntityPlayerMP) {
            ((EntityPlayerMP)player).func_71120_a(player.field_71069_bz);
        }
    }
}
