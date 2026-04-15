// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public interface ISubCommand
{
    String getCommandName();
    
    int getPermissionLevel();
    
    void handleCommand(final MinecraftServer p0, final ICommandSender p1, final String[] p2) throws CommandException;
    
    List<String> addTabCompletionOptions(final MinecraftServer p0, final ICommandSender p1, final String[] p2);
}
