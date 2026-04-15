// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.proxy;

import net.minecraft.entity.player.EntityPlayer;
import com.blamejared.ctgui.events.CommonEventHandler;
import net.minecraftforge.common.MinecraftForge;
import com.blamejared.ctgui.client.GuiHandler;

public class CommonProxy
{
    public void registerGuis() {
        new GuiHandler();
    }
    
    public void registerEvents() {
        MinecraftForge.EVENT_BUS.register((Object)new CommonEventHandler());
    }
    
    public EntityPlayer getPlayer() {
        return null;
    }
}
