// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command;

import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public abstract class ServerCommand extends CoreCommand
{
    @Override
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        this.handleCommand(args, (MinecraftServer)sender);
    }
    
    @Override
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return super.func_184882_a(server, sender) && sender instanceof MinecraftServer;
    }
    
    public abstract void handleCommand(final String[] p0, final MinecraftServer p1);
    
    @Override
    public final boolean isOpOnly() {
        return false;
    }
}
