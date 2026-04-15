// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.keyhandler;

import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraftforge.common.MinecraftForge;
import java.util.Collections;
import java.util.WeakHashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.packets.PacketUseItemAlt;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;

public class KeyAlt
{
    private static Map<EntityPlayer, Boolean> keyMap;
    
    public static boolean isAltSneaking(final EntityPlayer player) {
        return KeyAlt.keyMap.get(player) == Boolean.TRUE;
    }
    
    public static void setValue(final EntityPlayer player, final boolean sprint) {
        KeyAlt.keyMap.put(player, sprint);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onPress(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Boolean isKeyPressed = KeyHandler.getIsKeyPressed(mc.field_71474_y.field_151444_V);
        if (KeyAlt.keyMap.get(mc.field_71439_g) != isKeyPressed) {
            KeyAlt.keyMap.put((EntityPlayer)mc.field_71439_g, isKeyPressed);
            NetworkHandler.sendPacketToServer(new PacketUseItemAlt(isKeyPressed));
        }
    }
    
    static {
        KeyAlt.keyMap = Collections.synchronizedMap(new WeakHashMap<EntityPlayer, Boolean>());
        MinecraftForge.EVENT_BUS.register((Object)new KeyAlt());
        LogHelper.oneTimeInfo("Key Alt Register");
    }
}
