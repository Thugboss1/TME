// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client;

import java.util.Map;
import java.util.Arrays;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import codechicken.lib.internal.command.client.highlight.HighlightCommandBase;
import net.minecraft.command.ICommand;
import codechicken.lib.command.help.HelpCommandBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.command.help.IHelpCommandHost;
import net.minecraftforge.client.IClientCommand;
import net.minecraftforge.server.command.CommandTreeBase;

@SideOnly(Side.CLIENT)
public class CCLClientCommand extends CommandTreeBase implements IClientCommand, IHelpCommandHost
{
    private HelpCommandBase helpCommand;
    
    public CCLClientCommand() {
        this.addSubcommand((ICommand)(this.helpCommand = new HelpCommandBase(this)));
        this.addSubcommand((ICommand)new ItemInfoCommand());
        this.addSubcommand((ICommand)new ModelLocationInfoCommand());
        this.addSubcommand((ICommand)new NukeDynamicBakeryCacheCommand());
        this.addSubcommand((ICommand)new HighlightCommandBase());
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 1) {
            this.helpCommand.displayHelp(server, sender);
        }
        else {
            super.func_184881_a(server, sender, args);
        }
    }
    
    public boolean allowUsageWithoutPrefix(final ICommandSender sender, final String message) {
        return false;
    }
    
    public String func_71517_b() {
        return "ccl";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/" + this.func_71517_b() + " help";
    }
    
    public List<String> func_71514_a() {
        return Arrays.asList("ccl", "codechickenlib");
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public Map<String, ICommand> getSubCommandMap() {
        return this.getCommandMap();
    }
    
    public String getParentName() {
        return this.func_71517_b();
    }
}
