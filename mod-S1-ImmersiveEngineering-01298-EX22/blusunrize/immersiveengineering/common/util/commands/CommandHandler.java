// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.commands;

import net.minecraft.command.CommandException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraftforge.server.command.CommandTreeHelp;
import net.minecraft.command.ICommand;
import net.minecraftforge.server.command.CommandTreeBase;

public class CommandHandler extends CommandTreeBase
{
    private final String name;
    private static final String start = "<";
    private static final String end = ">";
    
    public CommandHandler(final boolean client) {
        if (client) {
            this.addSubcommand((ICommand)new CommandResetRenders());
            this.name = "cie";
        }
        else {
            this.addSubcommand((ICommand)new CommandMineral());
            this.addSubcommand((ICommand)new CommandShaders());
            this.name = "ie";
        }
        this.addSubcommand((ICommand)new CommandTreeHelp((CommandTreeBase)this));
    }
    
    @Nonnull
    public String func_71517_b() {
        return this.name;
    }
    
    public int func_82362_a() {
        return this.name.equals("cie") ? 0 : 4;
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "Use \"/" + this.name + " help\" for more information";
    }
    
    @Nonnull
    public List<String> func_184883_a(@Nullable final MinecraftServer server, @Nonnull final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        final List<String> ret = super.func_184883_a(server, sender, args, pos);
        for (int i = 0; i < ret.size(); ++i) {
            final String curr = ret.get(i);
            if (curr.indexOf(32) >= 0) {
                ret.set(i, "<" + curr + ">");
            }
        }
        return ret;
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, final String[] args) throws CommandException {
        final List<String> argsCleaned = new ArrayList<String>(args.length);
        String currentPart = null;
        for (final String s : args) {
            if (s.startsWith("<")) {
                if (currentPart != null) {
                    throw new CommandException("String opens twice (once \"" + currentPart + "\", once \"" + s + "\")", new Object[0]);
                }
                currentPart = s;
            }
            else if (currentPart != null) {
                currentPart = currentPart + " " + s;
            }
            else {
                argsCleaned.add(s);
            }
            if (s.endsWith(">")) {
                if (currentPart == null) {
                    throw new CommandException("String closed without being openeed first! (\"" + s + "\")", new Object[0]);
                }
                if (currentPart.length() >= 2) {
                    argsCleaned.add(currentPart.substring(1, currentPart.length() - 1));
                }
                currentPart = null;
            }
        }
        if (currentPart != null) {
            throw new CommandException("Unclosed string (" + currentPart + ")", new Object[0]);
        }
        super.func_184881_a(server, sender, (String[])argsCleaned.toArray(new String[0]));
    }
}
