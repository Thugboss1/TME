// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.proxy;

import com.bloodnbonesgaming.lib.events.ClientEventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.command.ICommand;
import com.bloodnbonesgaming.lib.command.client.CopyToClipboardCommand;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public class ClientProxy extends CommonProxy
{
    @Override
    public void registerCommands(final FMLServerStartingEvent event) {
        ClientCommandHandler.instance.func_71560_a((ICommand)new CopyToClipboardCommand());
    }
    
    @Override
    public boolean client() {
        return true;
    }
    
    @Override
    public void registerEventHandlers() {
        MinecraftForge.EVENT_BUS.register((Object)new ClientEventHandler());
    }
}
