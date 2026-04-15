// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.event;

import net.minecraft.client.gui.ScaledResolution;
import com.creativemd.creativecore.common.gui.mc.IVanillaGUI;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.n247s.api.eventapi.eventsystem.EventType;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;

public class CreativeTickHandler
{
    public static ArrayList<CreativeCoreEventBus> ServerEvents;
    @SideOnly(Side.CLIENT)
    public static int defaultScale;
    @SideOnly(Side.CLIENT)
    public static boolean changed;
    @SideOnly(Side.CLIENT)
    public static ArrayList<CreativeCoreEventBus> ClientEvents;
    
    @SubscribeEvent
    public void onEventTick(final TickEvent tick) {
        if (tick.phase == TickEvent.Phase.START && tick.type == TickEvent.Type.SERVER) {
            if (CreativeTickHandler.ServerEvents == null) {
                CreativeTickHandler.ServerEvents = new ArrayList<CreativeCoreEventBus>();
            }
            try {
                for (int i = 0; i < CreativeTickHandler.ServerEvents.size(); ++i) {
                    for (int j = 0; j < CreativeTickHandler.ServerEvents.get(i).eventsToRaise.size(); ++j) {
                        CreativeTickHandler.ServerEvents.get(i).raiseEvent(CreativeTickHandler.ServerEvents.get(i).eventsToRaise.get(j), true);
                    }
                    CreativeTickHandler.ServerEvents.get(i).eventsToRaise.clear();
                }
            }
            catch (final Exception ex) {}
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent tick) {
        if (tick.phase == TickEvent.Phase.START) {
            final Minecraft mc = Minecraft.func_71410_x();
            if (mc.field_71439_g != null && mc.field_71439_g.field_71070_bA instanceof ContainerSub && ((ContainerSub)mc.field_71439_g.field_71070_bA).gui != null) {
                ((ContainerSub)mc.field_71439_g.field_71070_bA).gui.onTick();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onTick(final TickEvent.RenderTickEvent tick) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (tick.phase == TickEvent.Phase.START) {
            if (CreativeTickHandler.ClientEvents == null) {
                CreativeTickHandler.ClientEvents = new ArrayList<CreativeCoreEventBus>();
            }
            try {
                for (int i = 0; i < CreativeTickHandler.ClientEvents.size(); ++i) {
                    for (int j = 0; j < CreativeTickHandler.ClientEvents.get(i).eventsToRaise.size(); ++j) {
                        CreativeTickHandler.ClientEvents.get(i).raiseEvent(CreativeTickHandler.ClientEvents.get(i).eventsToRaise.get(j), true);
                    }
                    CreativeTickHandler.ClientEvents.get(i).eventsToRaise.clear();
                }
            }
            catch (final Exception ex) {}
        }
        if (tick.phase == TickEvent.Phase.START && mc.field_71462_r instanceof IVanillaGUI) {
            final IVanillaGUI gui = (IVanillaGUI)mc.field_71462_r;
            if (!CreativeTickHandler.changed) {
                CreativeTickHandler.defaultScale = mc.field_71474_y.field_74335_Z;
            }
            final int maxScale = gui.getMaxScale(mc);
            int scale = Math.min(CreativeTickHandler.defaultScale, maxScale);
            if (CreativeTickHandler.defaultScale == 0) {
                scale = maxScale;
            }
            if (scale != mc.field_71474_y.field_74335_Z) {
                CreativeTickHandler.changed = true;
                mc.field_71474_y.field_74335_Z = scale;
                final ScaledResolution scaledresolution = new ScaledResolution(mc);
                final int k = scaledresolution.func_78326_a();
                final int l = scaledresolution.func_78328_b();
                mc.field_71462_r.func_146280_a(mc, k, l);
            }
        }
        else if (tick.phase == TickEvent.Phase.START && CreativeTickHandler.changed) {
            CreativeTickHandler.changed = false;
            mc.field_71474_y.field_74335_Z = CreativeTickHandler.defaultScale;
            if (mc.field_71462_r != null) {
                final ScaledResolution scaledresolution2 = new ScaledResolution(mc);
                final int m = scaledresolution2.func_78326_a();
                final int l2 = scaledresolution2.func_78328_b();
                mc.field_71462_r.func_146280_a(mc, m, l2);
            }
        }
    }
    
    static {
        CreativeTickHandler.ServerEvents = new ArrayList<CreativeCoreEventBus>();
    }
}
