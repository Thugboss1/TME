// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class s
{
    private static Minecraft a;
    
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public void a(final RenderGameOverlayEvent event) {
        if (!b.l) {
            return;
        }
        if (event.getType() == RenderGameOverlayEvent.ElementType.TEXT) {
            ch.a(event.getPartialTicks());
        }
        else if (event.getType() == RenderGameOverlayEvent.ElementType.DEBUG) {}
    }
    
    @SubscribeEvent
    public void a(final RenderWorldLastEvent event) {
        if (!b.l) {
            return;
        }
        cg.s(event.getPartialTicks());
        cf.d(event.getPartialTicks());
    }
    
    static {
        s.a = Minecraft.func_71410_x();
    }
}
