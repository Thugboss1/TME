// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.command.argument;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public interface IArgumentParser<T>
{
    T parseArgument(final MinecraftServer p0, final ICommandSender p1, final String p2) throws CommandException;
    
    List<String> getTabCompletion(final MinecraftServer p0, final ICommandSender p1, final String[] p2, final BlockPos p3);
}
