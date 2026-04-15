// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.MinecraftForge;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.List;
import com.zeitheron.hammercore.annotations.MCFBus;

@MCFBus
public class ThaumicScheduler
{
    private static ThaumicScheduler instance;
    private final List<Runnable> scheduleds;
    private final IntList delayss;
    private final List<Runnable> scheduledc;
    private final IntList delaysc;
    
    public ThaumicScheduler() {
        ThaumicScheduler.instance = this;
        this.scheduleds = new ArrayList<Runnable>();
        this.delayss = (IntList)new IntArrayList();
        this.scheduledc = new ArrayList<Runnable>();
        this.delaysc = (IntList)new IntArrayList();
    }
    
    public static void schedule(final int runAfterTicks, final Runnable run) {
        if (ThaumicScheduler.instance == null) {
            ThaumicScheduler.instance = new ThaumicScheduler();
            MinecraftForge.EVENT_BUS.register((Object)ThaumicScheduler.instance);
        }
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            ThaumicScheduler.instance.delayss.add(runAfterTicks);
            ThaumicScheduler.instance.scheduleds.add(run);
        }
        else {
            ThaumicScheduler.instance.delaysc.add(runAfterTicks);
            ThaumicScheduler.instance.scheduledc.add(run);
        }
    }
    
    @SubscribeEvent
    public void serverTick(final TickEvent.ServerTickEvent e) {
        if (e.phase == TickEvent.Phase.END) {
            for (int i = 0; i < this.delayss.size(); ++i) {
                final int j = (int)this.delayss.get(i);
                if (j > 0) {
                    if (j == 1) {
                        this.delayss.remove(i);
                        this.scheduleds.remove(i).run();
                    }
                    else {
                        this.delayss.set(i, j - 1);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent e) {
        if (e.phase == TickEvent.Phase.END) {
            for (int i = 0; i < this.delaysc.size(); ++i) {
                final int j = (int)this.delaysc.get(i);
                if (j > 0) {
                    if (j == 1) {
                        this.delaysc.remove(i);
                        this.scheduledc.remove(i).run();
                    }
                    else {
                        this.delaysc.set(i, j - 1);
                    }
                }
            }
        }
    }
}
