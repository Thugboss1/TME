// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.commands.server;

import net.minecraft.command.ICommand;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.keksuccino.fancymenu.networking.PacketHandler;
import de.keksuccino.fancymenu.networking.packets.command.execute.ExecuteCommandPacketMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class ServerOpenGuiScreenCommand extends CommandBase
{
    public String func_71517_b() {
        return "openguiscreen";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public List<String> func_71514_a() {
        final List<String> l = new ArrayList<String>();
        l.add("/openguiscreen");
        return l;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length >= 1) {
            openGui(sender, args[0]);
        }
    }
    
    private static int openGui(final ICommandSender sender, final String menuIdentifierOrCustomGuiName) {
        final Entity e = sender.func_174793_f();
        if (e != null && e instanceof EntityPlayerMP) {
            final ExecuteCommandPacketMessage msg = new ExecuteCommandPacketMessage();
            msg.command = "/openguiscreen " + menuIdentifierOrCustomGuiName;
            msg.commandStringLength = msg.command.length();
            PacketHandler.sendTo((EntityPlayerMP)e, (IMessage)msg);
        }
        return 1;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        final List<String> l = new ArrayList<String>();
        if (args.length == 1) {
            l.add("<menu_identifier>");
        }
        return l;
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public int compareTo(final ICommand o) {
        return 0;
    }
}
