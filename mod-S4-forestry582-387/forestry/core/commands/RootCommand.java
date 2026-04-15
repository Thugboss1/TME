// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import java.util.TreeSet;
import java.util.SortedSet;
import net.minecraft.command.CommandBase;

public class RootCommand extends CommandBase implements IForestryCommand
{
    public static final String ROOT_COMMAND_NAME = "forestry";
    public static final String ROOT_COMMAND_ALIAS = "for";
    private final SortedSet<SubCommand> children;
    
    public RootCommand() {
        this.children = new TreeSet<SubCommand>();
    }
    
    public void addChildCommand(final SubCommand child) {
        child.setParent(this);
        this.children.add(child);
    }
    
    public String func_71517_b() {
        return "forestry";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/" + this.func_71517_b() + " help";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!CommandHelpers.processStandardCommands(server, sender, this, args)) {
            CommandHelpers.throwWrongUsage(sender, this);
        }
    }
    
    public int func_82362_a() {
        return this.getPermissionLevel();
    }
    
    public List<String> func_71514_a() {
        final List<String> aliases = new ArrayList<String>();
        aliases.add("for");
        return aliases;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return CommandHelpers.addStandardTabCompletionOptions(server, this, sender, args, targetPos);
    }
    
    public String getFullCommandString() {
        return this.func_71517_b();
    }
    
    public int getPermissionLevel() {
        return 0;
    }
    
    public SortedSet<SubCommand> getChildren() {
        return this.children;
    }
    
    public void printHelp(final ICommandSender sender) {
        CommandHelpers.printHelp(sender, this);
    }
}
