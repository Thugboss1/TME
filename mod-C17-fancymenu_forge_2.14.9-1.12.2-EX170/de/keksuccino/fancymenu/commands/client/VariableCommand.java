// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.commands.client;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.keksuccino.fancymenu.networking.PacketHandler;
import java.util.Collection;
import de.keksuccino.fancymenu.networking.packets.command.commands.variable.VariableCommandSuggestionsPacketMessage;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.command.ICommand;

public class VariableCommand implements ICommand
{
    protected static GuiScreen lastScreen;
    protected static boolean initialized;
    
    public static void init() {
        if (!VariableCommand.initialized) {
            MinecraftForge.EVENT_BUS.register((Object)new VariableCommand());
            VariableCommand.initialized = true;
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent e) {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s instanceof GuiChat && (VariableCommand.lastScreen == null || VariableCommand.lastScreen != s)) {
            final VariableCommandSuggestionsPacketMessage msg = new VariableCommandSuggestionsPacketMessage();
            msg.direction = "server";
            msg.variableNameSuggestions.addAll(getVariableNameSuggestions());
            PacketHandler.sendToServer((IMessage)msg);
        }
        VariableCommand.lastScreen = s;
    }
    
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
                final String s = VariableHandler.getVariable(variableName);
                if (s != null) {
                    sender.func_145747_a((ITextComponent)new TextComponentString(Locals.localize("fancymenu.commands.variable.get.success", new String[] { s })));
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString(Locals.localize("fancymenu.commands.variable.not_found", new String[0])));
                }
            }
        }
        catch (final Exception e) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Error while executing command!"));
            e.printStackTrace();
        }
        return 1;
    }
    
    private static int setVariable(final ICommandSender sender, final String getOrSet, final String variableName, final String setToValue, final boolean sendFeedback) {
        try {
            if (getOrSet.equalsIgnoreCase("set")) {
                VariableHandler.setVariable(variableName, setToValue);
                if (sendFeedback) {
                    sender.func_145747_a((ITextComponent)new TextComponentString(Locals.localize("fancymenu.commands.variable.set.success", new String[] { setToValue })));
                }
            }
        }
        catch (final Exception e) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Error while executing command!"));
            e.printStackTrace();
        }
        return 1;
    }
    
    private static List<String> getVariableNameSuggestions() {
        final List<String> l = VariableHandler.getVariableNames();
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
            l.addAll(getVariableNameSuggestions());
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
        VariableCommand.lastScreen = null;
        VariableCommand.initialized = false;
    }
}
