// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.util;

import java.util.Collection;
import java.util.Locale;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandHelp extends CommandHandler.IPSubCommand
{
    @Override
    public String getIdent() {
        return "help";
    }
    
    @Override
    public void perform(final CommandHandler handler, final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length > 1) {
            String sub = "";
            for (int i = 2; i < args.length; ++i) {
                sub = sub + "." + args[i];
            }
            for (final CommandHandler.IPSubCommand com : handler.commands) {
                if (com.getIdent().equalsIgnoreCase(args[1])) {
                    final String h = I18n.func_74838_a(com.getHelp(sub));
                    for (final String s : h.split("<br>")) {
                        sender.func_145747_a((ITextComponent)new TextComponentString(s));
                    }
                }
            }
        }
        else {
            final String h2 = I18n.func_74838_a(this.getHelp(""));
            for (final String s2 : h2.split("<br>")) {
                sender.func_145747_a((ITextComponent)new TextComponentString(s2));
            }
            String sub2 = "";
            int j = 0;
            for (final CommandHandler.IPSubCommand com2 : handler.commands) {
                sub2 = sub2 + ((j++ > 0) ? ", " : "") + com2.getIdent();
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.command.available", new Object[] { sub2 }));
        }
    }
    
    @Override
    public ArrayList<String> getSubCommands(final CommandHandler h, final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final ArrayList<String> list = new ArrayList<String>();
        for (final CommandHandler.IPSubCommand sub : h.commands) {
            if (sub != this && sender.func_70003_b(sub.getPermissionLevel(), h.func_71517_b())) {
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
                    final ArrayList<String> subCommands = sub.getSubCommands(h, server, sender, redArgs);
                    if (subCommands == null) {
                        continue;
                    }
                    list.addAll(subCommands);
                }
            }
        }
        return list;
    }
    
    @Override
    public int getPermissionLevel() {
        return 0;
    }
}
