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

public class ServerCloseGuiScreenCommand extends CommandBase
{
    public String func_71517_b() {
        return "closeguiscreen";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public List<String> func_71514_a() {
        final List<String> l = new ArrayList<String>();
        l.add("/closeguiscreen");
        return l;
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        closeGui(sender);
    }
    
    private static int closeGui(final ICommandSender sender) {
        final Entity e = sender.func_174793_f();
        if (e != null && e instanceof EntityPlayerMP) {
            final ExecuteCommandPacketMessage msg = new ExecuteCommandPacketMessage();
            msg.command = "/closeguiscreen";
            msg.commandStringLength = msg.command.length();
            PacketHandler.sendTo((EntityPlayerMP)e, (IMessage)msg);
        }
        return 1;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return new ArrayList<String>();
    }
    
    public int compareTo(final ICommand o) {
        return 0;
    }
}
