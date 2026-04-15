// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.command;

import net.minecraft.command.CommandException;
import net.ilexiconn.llibrary.server.command.argument.CommandArguments;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

@FunctionalInterface
public interface ICommandExecutor
{
    void execute(final MinecraftServer p0, final ICommandSender p1, final CommandArguments p2) throws CommandException;
}
