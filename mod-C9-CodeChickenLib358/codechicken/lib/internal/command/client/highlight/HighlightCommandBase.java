// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client.highlight;

import java.util.Map;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommand;
import codechicken.lib.command.help.HelpCommandBase;
import codechicken.lib.command.help.IHelpCommandHost;
import codechicken.lib.command.help.IBetterHelpCommand;
import net.minecraftforge.server.command.CommandTreeBase;

public class HighlightCommandBase extends CommandTreeBase implements IBetterHelpCommand, IHelpCommandHost
{
    private HelpCommandBase helpCommand;
    
    public HighlightCommandBase() {
        this.addSubcommand((ICommand)(this.helpCommand = new HelpCommandBase(this)));
        this.addSubcommand((ICommand)new HighlightSetCommand());
        this.addSubcommand((ICommand)new HighlightClearCommand());
        this.addSubcommand((ICommand)new HighlightToggleDepthCommand());
        this.addSubcommand((ICommand)new HighlightInfoCommand());
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 1) {
            this.helpCommand.displayHelp(server, sender);
        }
        else {
            super.func_184881_a(server, sender, args);
        }
    }
    
    public String func_71517_b() {
        return "highlight";
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return this.getDesc();
    }
    
    public String getDesc() {
        return "Allows highlighting of blocks for debug purposes.";
    }
    
    public List<String> getHelp() {
        return Collections.singletonList("/ccl highlight help.");
    }
    
    public Map<String, ICommand> getSubCommandMap() {
        return this.getCommandMap();
    }
    
    public String getParentName() {
        return "ccl highlight";
    }
}
