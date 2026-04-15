// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.commands.server;

import java.util.HashMap;
import net.minecraft.command.ICommand;
import java.util.Collection;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.keksuccino.fancymenu.networking.PacketHandler;
import de.keksuccino.fancymenu.networking.packets.command.execute.ExecuteCommandPacketMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import net.minecraft.command.ICommandSender;
import java.util.List;
import java.util.Map;
import net.minecraft.command.CommandBase;

public class ServerVariableCommand extends CommandBase
{
    public static volatile Map<String, List<String>> cachedVariableArguments;
    
    public String func_71517_b() {
        return "fmvariable";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public List<String> func_71514_a() {
        final List<String> l = new ArrayList<String>();
        l.add("/fmvariable");
        return l;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length >= 1) {
            if (args[0].equalsIgnoreCase("get") && args.length >= 2) {
                getVariable(sender, "get", args[1]);
            }
            if (args[0].equalsIgnoreCase("set") && args.length >= 4) {
                boolean feedback = false;
                if (args[3].equalsIgnoreCase("true")) {
                    feedback = true;
                }
                setVariable(sender, "set", args[1], args[2], feedback);
            }
        }
    }
    
    private static int getVariable(final ICommandSender sender, final String getOrSet, final String variableName) {
        try {
            if (getOrSet.equalsIgnoreCase("get")) {
                final Entity e = sender.func_174793_f();
                if (e != null && e instanceof EntityPlayerMP) {
                    final ExecuteCommandPacketMessage msg = new ExecuteCommandPacketMessage();
                    msg.command = "/fmvariable get " + variableName;
                    msg.commandStringLength = msg.command.length();
                    PacketHandler.sendTo((EntityPlayerMP)e, (IMessage)msg);
                }
            }
        }
        catch (final Exception e2) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Error while executing command!"));
            e2.printStackTrace();
        }
        return 1;
    }
    
    private static int setVariable(final ICommandSender sender, final String getOrSet, final String variableName, final String setToValue, final boolean sendFeedback) {
        try {
            if (getOrSet.equalsIgnoreCase("set")) {
                final Entity e = sender.func_174793_f();
                if (e != null && e instanceof EntityPlayerMP) {
                    final ExecuteCommandPacketMessage msg = new ExecuteCommandPacketMessage();
                    msg.command = "/fmvariable set " + variableName + " " + setToValue + " " + sendFeedback;
                    msg.commandStringLength = msg.command.length();
                    PacketHandler.sendTo((EntityPlayerMP)e, (IMessage)msg);
                }
            }
        }
        catch (final Exception e2) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Error while executing command!"));
            e2.printStackTrace();
        }
        return 1;
    }
    
    private static List<String> getVariableNameSuggestions(final ICommandSender sender) {
        List<String> l = new ArrayList<String>();
        final Entity e = sender.func_174793_f();
        if (e != null && ServerVariableCommand.cachedVariableArguments.containsKey(e.func_110124_au().toString())) {
            l = ServerVariableCommand.cachedVariableArguments.get(e.func_110124_au().toString());
        }
        if (l.isEmpty()) {
            l.add("<no_variables_found>");
        }
        return l;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        final List<String> l = new ArrayList<String>();
        if (args.length == 1) {
            l.add("get");
            l.add("set");
        }
        else if (args.length == 2) {
            l.addAll(getVariableNameSuggestions(sender));
        }
        else if (args.length == 3) {
            l.add("<set_to_value>");
        }
        else if (args.length == 4) {
            l.add("<send_chat_feedback>");
            l.add("true");
            l.add("false");
        }
        return l;
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public int compareTo(final ICommand o) {
        return 0;
    }
    
    static {
        ServerVariableCommand.cachedVariableArguments = new HashMap<String, List<String>>();
    }
}
