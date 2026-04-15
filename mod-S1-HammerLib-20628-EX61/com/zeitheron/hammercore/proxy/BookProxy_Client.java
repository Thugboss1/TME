// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import net.minecraft.client.gui.GuiScreen;
import com.zeitheron.hammercore.bookAPI.fancy.GuiHammerManual;
import net.minecraft.client.Minecraft;

public class BookProxy_Client extends BookProxy_Common
{
    @Override
    public void openNewBook() {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiHammerManual());
    }
    
    @Override
    public void init() {
    }
}
