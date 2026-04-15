// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import java.util.TreeMap;
import java.io.File;
import java.util.Iterator;
import java.util.Set;
import java.util.Arrays;
import crafttweaker.mc1120.CraftTweaker;
import java.util.Collection;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import java.util.Map;
import java.util.List;
import net.minecraft.command.CommandBase;

public class CTChatCommand extends CommandBase
{
    public static final String CRAFTTWEAKER_LOG_PATH;
    private static final List<String> aliases;
    private static final Map<String, CraftTweakerCommand> craftTweakerCommands;
    
    public static void register(final FMLServerStartingEvent ev) {
        Commands.registerCommands();
        ev.registerServerCommand((ICommand)new CTChatCommand());
    }
    
    public static void registerCommand(final CraftTweakerCommand command) {
        CTChatCommand.craftTweakerCommands.put(command.getSubCommandName(), command);
    }
    
    public String func_71517_b() {
        return "crafttweaker";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        final StringBuilder sb = new StringBuilder();
        sb.append("/crafttweaker ");
        final String[] commands = new String[CTChatCommand.craftTweakerCommands.keySet().size()];
        CTChatCommand.craftTweakerCommands.keySet().toArray(commands);
        for (int i = 0; i < commands.length; ++i) {
            sb.append(commands[i]);
            if (i != commands.length - 1) {
                sb.append(" | ");
            }
        }
        return sb.toString();
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length <= 0) {
            sender.func_145747_a((ITextComponent)new TextComponentString(this.func_71518_a(sender)));
            return;
        }
        if (CTChatCommand.craftTweakerCommands.containsKey(args[0])) {
            if (sender.func_174793_f() instanceof EntityPlayer) {
                CTChatCommand.craftTweakerCommands.get(args[0]).executeCommand(server, sender, (String[])ArrayUtils.subarray((Object[])args, 1, args.length));
            }
            else {
                CTChatCommand.craftTweakerCommands.get(args[0]).executeCommand(server, sender, (String[])ArrayUtils.subarray((Object[])args, 1, args.length));
            }
        }
        else {
            sender.func_145747_a(SpecialMessagesChat.getClickableCommandText("§cNo such command! §6[Click to show help]", "/ct help", true));
        }
    }
    
    public List<String> func_71514_a() {
        return CTChatCommand.aliases;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        final Set<String> keys = CTChatCommand.craftTweakerCommands.keySet();
        final List<String> currentPossibleCommands = new ArrayList<String>();
        if (args.length <= 0) {
            return new ArrayList<String>(keys);
        }
        if (args.length == 1) {
            for (final String cmd : keys) {
                if (cmd.startsWith(args[0])) {
                    currentPossibleCommands.add(cmd);
                }
            }
            return currentPossibleCommands;
        }
        final CraftTweakerCommand subCommand = CTChatCommand.craftTweakerCommands.get(args[0]);
        if (subCommand != null) {
            CraftTweaker.LOG.error(Arrays.toString(ArrayUtils.subarray((Object[])args, 1, args.length)));
            return subCommand.getSubSubCommand(server, sender, (String[])ArrayUtils.subarray((Object[])args, 1, args.length), targetPos);
        }
        return currentPossibleCommands;
    }
    
    public int func_82362_a() {
        return 4;
    }
    
    public static Map<String, CraftTweakerCommand> getCraftTweakerCommands() {
        return CTChatCommand.craftTweakerCommands;
    }
    
    static {
        CRAFTTWEAKER_LOG_PATH = new File("crafttweaker.log").getAbsolutePath();
        aliases = new ArrayList<String>();
        craftTweakerCommands = new TreeMap<String, CraftTweakerCommand>();
        CTChatCommand.aliases.add("ct");
        CTChatCommand.aliases.add("mt");
        CTChatCommand.aliases.add("minetweaker");
    }
}
