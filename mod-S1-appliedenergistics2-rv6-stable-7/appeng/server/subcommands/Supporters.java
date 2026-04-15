// 
// Decompiled by Procyon v0.6.0
// 

package appeng.server.subcommands;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.google.common.base.Joiner;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import appeng.server.ISubCommand;

public class Supporters implements ISubCommand
{
    @Override
    public String getHelp(final MinecraftServer srv) {
        return "commands.ae2.Supporters";
    }
    
    @Override
    public void call(final MinecraftServer srv, final String[] data, final ICommandSender sender) {
        final String[] who = { "Stig Halvorsen", "Josh Ricker", "Jenny \"Othlon\" Sutherland", "Hristo Bogdanov", "BevoLJ" };
        sender.func_145747_a((ITextComponent)new TextComponentString("Special thanks to " + Joiner.on(", ").join((Object[])who)));
    }
}
