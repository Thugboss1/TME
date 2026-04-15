// 
// Decompiled by Procyon v0.6.0
// 

package appeng.server;

import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public interface ISubCommand
{
    String getHelp(final MinecraftServer p0);
    
    void call(final MinecraftServer p0, final String[] p1, final ICommandSender p2);
}
