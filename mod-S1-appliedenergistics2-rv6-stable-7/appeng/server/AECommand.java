// 
// Decompiled by Procyon v0.6.0
// 

package appeng.server;

import net.minecraft.command.CommandException;
import com.google.common.base.Joiner;
import net.minecraft.command.WrongUsageException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.CommandBase;

public final class AECommand extends CommandBase
{
    private final MinecraftServer srv;
    
    public AECommand(final MinecraftServer server) {
        this.srv = server;
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public String func_71517_b() {
        return "ae2";
    }
    
    public String func_71518_a(final ICommandSender icommandsender) {
        return "commands.ae2.usage";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 0) {
            throw new WrongUsageException("commands.ae2.usage", new Object[0]);
        }
        if ("help".equals(args[0])) {
            try {
                if (args.length > 1) {
                    final Commands c = Commands.valueOf(args[1]);
                    throw new WrongUsageException(c.command.getHelp(this.srv), new Object[0]);
                }
                return;
            }
            catch (final WrongUsageException wrong) {
                throw wrong;
            }
            catch (final Throwable er) {
                throw new WrongUsageException("commands.ae2.usage", new Object[0]);
            }
        }
        if ("list".equals(args[0])) {
            throw new WrongUsageException(Joiner.on(", ").join((Object[])Commands.values()), new Object[0]);
        }
        try {
            final Commands c = Commands.valueOf(args[0]);
            if (!sender.func_70003_b(c.level, this.func_71517_b())) {
                throw new WrongUsageException("commands.ae2.permissions", new Object[0]);
            }
            c.command.call(this.srv, args, sender);
        }
        catch (final WrongUsageException wrong) {
            throw wrong;
        }
        catch (final Throwable er) {
            throw new WrongUsageException("commands.ae2.usage", new Object[0]);
        }
    }
}
