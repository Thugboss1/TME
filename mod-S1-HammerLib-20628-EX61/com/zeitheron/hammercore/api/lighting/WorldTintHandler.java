// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import com.zeitheron.hammercore.api.events.WorldTintEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber({ Side.CLIENT })
public class WorldTintHandler
{
    private static final IntList modifiers;
    public static float tintRed;
    public static float tintGreen;
    public static float tintBlue;
    public static float tintIntensity;
    public static float saturation;
    
    @SubscribeEvent
    public static void renderTick(final TickEvent.RenderTickEvent e) {
        if (e.phase == TickEvent.Phase.START) {
            WorldTintHandler.modifiers.clear();
            final WorldTintEvent e2 = new WorldTintEvent(WorldTintHandler.modifiers);
            MinecraftForge.EVENT_BUS.post((Event)e2);
            WorldTintHandler.saturation = e2.getFinalSaturation();
            final int tc = e2.getFinalColor();
            WorldTintHandler.tintIntensity = e2.getIntensity();
            WorldTintHandler.tintRed = ColorHelper.getRed(tc);
            WorldTintHandler.tintGreen = ColorHelper.getGreen(tc);
            WorldTintHandler.tintBlue = ColorHelper.getBlue(tc);
        }
    }
    
    static {
        modifiers = (IntList)new IntArrayList();
    }
}
