// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.util;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.Iterator;
import java.util.Collection;
import java.util.Locale;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import net.minecraft.command.CommandBase;

public class CommandHandler extends CommandBase
{
    ArrayList<IPSubCommand> commands;
    final String name;
    
    public CommandHandler() {
        (this.commands = new ArrayList<IPSubCommand>()).add(new CommandHelp());
        this.commands.add(new CommandReservoir());
        this.name = "ip";
    }
    
    public String func_71517_b() {
        return this.name;
    }
    
    public int func_82362_a() {
        return 4;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
        final ArrayList<String> list = new ArrayList<String>();
        if (args.length > 0) {
            for (final IPSubCommand sub : this.commands) {
                if (args.length == 1) {
                    if (!args[0].isEmpty() && !sub.getIdent().startsWith(args[0].toLowerCase(Locale.ENGLISH))) {
                        continue;
                    }
                    list.add(sub.getIdent());
                }
                else {
                    if (!sub.getIdent().equalsIgnoreCase(args[0])) {
                        continue;
                    }
                    final String[] redArgs = new String[args.length - 1];
                    System.arraycopy(args, 1, redArgs, 0, redArgs.length);
                    final ArrayList<String> subCommands = sub.getSubCommands(this, server, sender, redArgs);
                    if (subCommands == null) {
                        continue;
                    }
                    list.addAll(subCommands);
                }
            }
        }
        return list;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        String sub = "";
        int i = 0;
        for (final IPSubCommand com : this.commands) {
            sub = sub + ((i++ > 0) ? "|" : "") + com.getIdent();
        }
        return "/" + this.name + " <" + sub + ">";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length > 0) {
            for (final IPSubCommand com : this.commands) {
                if (com.getIdent().equalsIgnoreCase(args[0])) {
                    if (!sender.func_70003_b(com.getPermissionLevel(), this.func_71517_b())) {
                        final TextComponentTranslation msg = new TextComponentTranslation("commands.generic.permission", new Object[0]);
                        msg.func_150256_b().func_150238_a(TextFormatting.RED);
                        sender.func_145747_a((ITextComponent)msg);
                    }
                    else {
                        com.perform(this, server, sender, args);
                    }
                }
            }
        }
        else {
            String sub = "";
            int i = 0;
            for (final IPSubCommand com2 : this.commands) {
                sub = sub + ((i++ > 0) ? ", " : "") + com2.getIdent();
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.command.available", new Object[] { sub }));
        }
    }
    
    public abstract static class IPSubCommand
    {
        public abstract String getIdent();
        
        public abstract void perform(final CommandHandler p0, final MinecraftServer p1, final ICommandSender p2, final String[] p3);
        
        public String getHelp(final String subIdent) {
            return "chat.immersivepetroleum.command." + this.getIdent() + subIdent + ".help";
        }
        
        public abstract ArrayList<String> getSubCommands(final CommandHandler p0, final MinecraftServer p1, final ICommandSender p2, final String[] p3);
        
        public abstract int getPermissionLevel();
    }
}
