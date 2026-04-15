// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.commands;

import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommand;
import net.minecraftforge.server.command.CommandTreeBase;

public class CommandTreeTriumph extends CommandTreeBase
{
    public CommandTreeTriumph() {
        super.addSubcommand((ICommand)new CommandDebug());
    }
    
    public String func_71517_b() {
        return "triumph";
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public String func_71518_a(final ICommandSender icommandsender) {
        return "Use /triumph <subcommand>";
    }
}
