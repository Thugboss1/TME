// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.handlers;

import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingEvent;
import com.brandon3055.brandonscore.network.PacketDispatcher;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.brandon3055.brandonscore.inventory.BlockToStackHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import java.util.List;

public class BCEventHandler
{
    public static List<String> noClipPlayers;
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void entityJoinWorld(final EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntityItem && BlockToStackHelper.itemCollection != null && !event.isCanceled()) {
            BlockToStackHelper.itemCollection.add(((EntityItem)event.getEntity()).func_92059_d());
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onConfigChanges(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (ModConfigParser.hasConfig(event.getModID())) {
            ModConfigParser.onConfigChanged(event.getModID());
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void disconnectEvent(final FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        ModConfigParser.disconnectFromServer();
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g != null) {
            BCEventHandler.noClipPlayers.remove(mc.field_71439_g.func_70005_c_());
        }
    }
    
    @SubscribeEvent
    public void playerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP && event.player.func_184102_h() != null && event.player.func_184102_h().func_71262_S()) {
            PacketDispatcher.sendConfigToClient((EntityPlayerMP)event.player);
        }
    }
    
    public void playerLoggehOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        BCEventHandler.noClipPlayers.remove(event.player.func_70005_c_());
    }
    
    @SubscribeEvent
    public void livingUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntity() instanceof EntityPlayer && BCEventHandler.noClipPlayers.contains(event.getEntity().func_70005_c_())) {
            event.getEntity().field_70145_X = true;
            ((EntityPlayer)event.getEntity()).field_71075_bZ.field_75100_b = true;
        }
    }
    
    static {
        BCEventHandler.noClipPlayers = new ArrayList<String>();
    }
}
