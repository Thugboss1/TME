// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.client;

import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.client.GuiClientConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CommandClientConfig extends CmdBase
{
    public CommandClientConfig() {
        super("client_config", Level.ALL);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!Minecraft.func_71410_x().field_71439_g.func_184812_l_()) {
            return;
        }
        new GuiClientConfig().openGuiLater();
    }
}
