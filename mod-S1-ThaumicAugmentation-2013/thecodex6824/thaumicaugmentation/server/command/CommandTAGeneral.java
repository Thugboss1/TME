// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.server.command;

import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Iterator;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.Arrays;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import thecodex6824.thaumicaugmentation.server.command.sub.SubCommandMakeFracture;
import thecodex6824.thaumicaugmentation.server.command.sub.SubCommandWard;
import thecodex6824.thaumicaugmentation.server.command.sub.SubCommandFixAura;
import thecodex6824.thaumicaugmentation.server.command.sub.ISubCommand;
import java.util.HashMap;
import com.google.common.collect.ImmutableList;
import net.minecraft.command.ICommand;

public class CommandTAGeneral implements ICommand
{
    protected static final ImmutableList<String> ALIASES;
    protected HashMap<String, ISubCommand> subCommands;
    
    private void putSubCommand(final ISubCommand c) {
        this.subCommands.put(c.getName().toLowerCase(), c);
    }
    
    public CommandTAGeneral() {
        this.subCommands = new HashMap<String, ISubCommand>();
        this.putSubCommand(new SubCommandFixAura());
        this.putSubCommand(new SubCommandWard());
        this.putSubCommand(new SubCommandMakeFracture());
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return sender.func_70003_b(2, "thaumicaugmentation");
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length >= 1) {
            final ISubCommand command = this.subCommands.get(args[0].toLowerCase());
            if (command == null) {
                throw new CommandException("thaumicaugmentation.command.invalid_command", new Object[0]);
            }
            command.execute(server, sender, Arrays.copyOfRange(args, 1, args.length));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("thaumicaugmentation.command.subcommands", new Object[0]));
            for (final String s : this.subCommands.keySet()) {
                sender.func_145747_a((ITextComponent)new TextComponentString(s));
            }
        }
    }
    
    public List<String> func_71514_a() {
        return (List<String>)CommandTAGeneral.ALIASES;
    }
    
    public String func_71517_b() {
        return "thaumicaugmentation";
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return Collections.emptyList();
    }
    
    public String func_71518_a(final ICommandSender sender) {
        final StringBuilder base = new StringBuilder(this.func_71517_b() + " <");
        for (final ISubCommand c : this.subCommands.values()) {
            base.append(c.getName() + "|");
        }
        return base.append(">").toString();
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        if (args.length >= 1) {
            final ISubCommand command = this.subCommands.get(args[0].toLowerCase());
            if (command != null) {
                return command.isUsernameIndex(Arrays.copyOfRange(args, 1, args.length), index - 1);
            }
        }
        return false;
    }
    
    public int compareTo(final ICommand o) {
        return 0;
    }
    
    static {
        ALIASES = ImmutableList.of((Object)"thaumicaugmentation", (Object)"ta");
    }
}
