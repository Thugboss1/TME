// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.server.command;

import net.minecraft.command.CommandException;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class ConfigCommand extends CommandBase
{
    public String func_71517_b() {
        return "cmdconfig";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "opens config gui";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (sender.func_174793_f() instanceof EntityPlayer) {
            GuiHandler.openGui("config", new NBTTagCompound(), (EntityPlayer)sender.func_174793_f());
        }
    }
}
