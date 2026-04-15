// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import net.minecraft.command.ICommand;
import net.minecraft.command.CommandException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.SortedSet;
import javax.annotation.Nullable;
import java.util.List;

public abstract class SubCommand implements IForestryCommand
{
    private final String name;
    private final List<String> aliases;
    private PermLevel permLevel;
    @Nullable
    private IForestryCommand parent;
    private final SortedSet<SubCommand> children;
    
    public SubCommand(final String name) {
        this.aliases = new ArrayList<String>();
        this.permLevel = PermLevel.EVERYONE;
        this.children = new TreeSet<SubCommand>();
        this.name = name;
    }
    
    public String func_71517_b() {
        return this.name;
    }
    
    public SubCommand addChildCommand(final SubCommand child) {
        child.setParent(this);
        this.children.add(child);
        return this;
    }
    
    void setParent(final IForestryCommand parent) {
        this.parent = parent;
    }
    
    @Override
    public SortedSet<SubCommand> getChildren() {
        return this.children;
    }
    
    public void addAlias(final String alias) {
        this.aliases.add(alias);
    }
    
    public List<String> func_71514_a() {
        return this.aliases;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return CommandHelpers.addStandardTabCompletionOptions(server, this, sender, args, targetPos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!CommandHelpers.processStandardCommands(server, sender, this, args)) {
            this.executeSubCommand(server, sender, args);
        }
    }
    
    public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        this.printHelp(sender);
    }
    
    public SubCommand setPermLevel(final PermLevel permLevel) {
        this.permLevel = permLevel;
        return this;
    }
    
    @Override
    public final int getPermissionLevel() {
        return this.permLevel.permLevel;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return sender.func_70003_b(this.getPermissionLevel(), this.func_71517_b());
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/" + this.getFullCommandString() + " help";
    }
    
    @Override
    public void printHelp(final ICommandSender sender) {
        CommandHelpers.printHelp(sender, this);
    }
    
    @Override
    public String getFullCommandString() {
        if (this.parent == null) {
            return this.func_71517_b();
        }
        return this.parent.getFullCommandString() + " " + this.func_71517_b();
    }
    
    public int compareTo(final ICommand command) {
        return this.func_71517_b().compareTo(command.func_71517_b());
    }
    
    public enum PermLevel
    {
        EVERYONE(0), 
        ADMIN(2);
        
        public final int permLevel;
        
        private PermLevel(final int permLevel) {
            this.permLevel = permLevel;
        }
    }
}
