// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;

public class t
{
    @SubscribeEvent
    public void a(final InputEvent.KeyInputEvent event) {
        if (a.b.func_151468_f()) {
            cg.S();
            cC.a();
            b.b();
        }
        else if (a.c.func_151468_f()) {
            cg.T();
            cC.a();
        }
        else if (a.e.func_151468_f()) {
            ch.a.a();
            cC.a();
            b.b();
        }
        else if (a.d.func_151468_f()) {
            cf.a.a();
            cC.a();
            b.b();
        }
        else if (a.a.func_151468_f()) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new e(null));
        }
    }
}
