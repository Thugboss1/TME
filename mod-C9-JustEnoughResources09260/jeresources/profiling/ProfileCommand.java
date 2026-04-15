// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import net.minecraft.command.CommandException;
import net.minecraft.client.Minecraft;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class ProfileCommand extends CommandBase
{
    public String func_71517_b() {
        return "jer_profile";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "jer_profile [chunks|stop] [all]";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length <= 0 || args.length >= 3) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        if (!Minecraft.func_71410_x().func_71356_B()) {
            throw new WrongUsageException("can't use command in multiplayer", new Object[0]);
        }
        if ("stop".equals(args[0])) {
            if (!Profiler.stop()) {
                throw new WrongUsageException("Not profiling, run \"/jer_profile [chunks]\" to start", new Object[0]);
            }
        }
        else {
            int chunks;
            try {
                chunks = Integer.parseInt(args[0]);
            }
            catch (final NumberFormatException e) {
                throw new WrongUsageException("[chunks] has to be a positive integer", new Object[0]);
            }
            if (chunks <= 0) {
                throw new WrongUsageException("[chunks] has to be a positive integer", new Object[0]);
            }
            if (!Profiler.init(sender, chunks, args.length == 2 && args[1].equals("all"))) {
                throw new WrongUsageException("Already profiling run \"/jer_profile stop\" to stop", new Object[0]);
            }
        }
    }
    
    public int func_82362_a() {
        return 4;
    }
}
