// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.commands;

import net.minecraft.command.CommandException;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.gui.backend.GuiHandler;
import com.rwtema.extrautils2.gui.ContainerPlayerAlliances;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import net.minecraft.command.CommandBase;

public class CommandPowerSharing extends CommandBase
{
    public static final String COMMAND_NAME = "xu_powersharing";
    
    public int func_82362_a() {
        return 0;
    }
    
    @Nonnull
    public String func_71517_b() {
        return "xu_powersharing";
    }
    
    @Nonnull
    public String func_71518_a(@Nonnull final ICommandSender sender) {
        return "/xu_powersharing";
    }
    
    public void func_184881_a(@Nonnull final MinecraftServer server, @Nonnull final ICommandSender sender, @Nonnull final String[] args) throws CommandException {
        NetworkHandler.sendPacketToServer(new GuiHandler.PacketOpenGui(ContainerPlayerAlliances.ID));
    }
}
