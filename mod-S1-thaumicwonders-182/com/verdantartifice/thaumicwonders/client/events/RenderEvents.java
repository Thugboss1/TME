// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.verdantartifice.thaumicwonders.client.gui.HudManager;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "thaumicwonders")
public class RenderEvents
{
    private static HudManager hudManager;
    
    @SubscribeEvent
    public static void renderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            final Entity entity = Minecraft.func_71410_x().func_175606_aa();
            if (entity != null && entity instanceof EntityPlayer) {
                RenderEvents.hudManager.renderHuds(FMLClientHandler.instance().getClient(), event.renderTickTime, (EntityPlayer)entity, System.currentTimeMillis());
            }
        }
    }
    
    static {
        RenderEvents.hudManager = new HudManager();
    }
}
