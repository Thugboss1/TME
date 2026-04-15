// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.command.client;

import java.util.ArrayList;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.bloodnbonesgaming.lib.util.ClipboardHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import java.util.List;
import net.minecraftforge.client.IClientCommand;
import net.minecraft.command.CommandBase;

public class CopyToClipboardCommand extends CommandBase implements IClientCommand
{
    private static final List<String> aliases;
    
    public String func_71517_b() {
        return "clipboard";
    }
    
    public List<String> func_71514_a() {
        return CopyToClipboardCommand.aliases;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (sender instanceof EntityPlayer) {
            if (args.length > 0) {
                final StringBuilder builder = new StringBuilder();
                for (int i = 0; i < args.length; ++i) {
                    builder.append(args[i]);
                }
                ClipboardHelper.copyToClipboard(builder.toString());
            }
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("Command can only be used by players!"));
        }
    }
    
    public boolean allowUsageWithoutPrefix(final ICommandSender sender, final String message) {
        return false;
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    static {
        aliases = new ArrayList<String>();
    }
}
