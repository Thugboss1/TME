// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraft.client.multiplayer.WorldClient;

public class v
{
    private WorldClient a;
    private static boolean b;
    private static int c;
    
    public v() {
        this.a = null;
    }
    
    @SubscribeEvent
    public void a(final EntityJoinWorldEvent event) {
        if (!com.github.hexomod.worldeditcuife2.b.l) {
            return;
        }
        if (!cg.a) {
            return;
        }
        if (event.getEntity() == null) {
            return;
        }
        if (!(event.getEntity() instanceof EntityPlayer)) {
            return;
        }
        if (this.a != Minecraft.func_71410_x().field_71441_e) {
            this.a();
        }
    }
    
    @SubscribeEvent
    public void a(final TickEvent event) {
        if (!com.github.hexomod.worldeditcuife2.b.l) {
            return;
        }
        if (!cg.a) {
            return;
        }
        if (v.b && Minecraft.func_71410_x().field_71439_g != null) {
            if (v.c == 20) {
                this.a = Minecraft.func_71410_x().field_71441_e;
                if (Minecraft.func_71410_x().func_71356_B()) {
                    if (Loader.isModLoaded("worldedit")) {
                        cA.e();
                    }
                }
                else {
                    cA.d();
                }
                v.b = false;
            }
            ++v.c;
        }
    }
    
    private void a() {
        v.b = true;
        v.c = 0;
    }
    
    static {
        v.b = false;
        v.c = 0;
    }
}
