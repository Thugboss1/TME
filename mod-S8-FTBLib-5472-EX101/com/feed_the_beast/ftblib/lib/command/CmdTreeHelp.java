// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.command;

import java.util.Map;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.command.ICommand;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.server.command.CommandTreeBase;
import net.minecraft.command.CommandHelp;

public class CmdTreeHelp extends CommandHelp
{
    private final CommandTreeBase parent;
    
    public CmdTreeHelp(final CommandTreeBase parent) {
        this.parent = parent;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    protected List<ICommand> func_184900_a(final ICommandSender sender, final MinecraftServer server) {
        final List<ICommand> list = new ArrayList<ICommand>();
        for (final ICommand command : this.parent.getSubCommands()) {
            if (command.func_184882_a(server, sender)) {
                list.add(command);
            }
        }
        Collections.sort(list);
        return list;
    }
    
    protected Map<String, ICommand> func_184899_a(final MinecraftServer server) {
        return this.parent.getCommandMap();
    }
}
