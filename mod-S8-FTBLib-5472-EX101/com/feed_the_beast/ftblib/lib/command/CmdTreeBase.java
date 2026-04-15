// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.command;

import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommand;
import net.minecraftforge.server.command.CommandTreeBase;

public class CmdTreeBase extends CommandTreeBase implements ICommandWithParent
{
    private final String name;
    private ICommand parent;
    
    public CmdTreeBase(final String n) {
        this.name = n;
    }
    
    public void addSubcommand(final ICommand command) {
        super.addSubcommand(command);
        if (command instanceof ICommandWithParent) {
            ((ICommandWithParent)command).setParent((ICommand)this);
        }
    }
    
    public final String func_71517_b() {
        return this.name;
    }
    
    public int func_82362_a() {
        int level = 4;
        for (final ICommand command : this.getSubCommands()) {
            if (command instanceof CommandBase) {
                level = Math.min(level, ((CommandBase)command).func_82362_a());
            }
        }
        return level;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        for (final ICommand command : this.getSubCommands()) {
            if (command.func_184882_a(server, sender)) {
                return true;
            }
        }
        return false;
    }
    
    public ICommand getParent() {
        return this.parent;
    }
    
    public void setParent(final ICommand c) {
        this.parent = c;
    }
}
