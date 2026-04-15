// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandVersion implements ISubCommand
{
    public static final CommandVersion INSTANCE;
    
    @Override
    public String getCommandName() {
        return "version";
    }
    
    @Override
    public int getPermissionLevel() {
        return -1;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) throws CommandException {
        sender.func_145747_a(new TextComponentTranslation("chat.cofh.command.version.0", new Object[0]).func_150258_a(" 4.6.3."));
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        return null;
    }
    
    static {
        INSTANCE = new CommandVersion();
    }
}
