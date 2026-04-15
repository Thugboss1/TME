// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.server.command;

import net.minecraft.command.CommandException;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.CommandBase;

public class GuiCommand extends CommandBase
{
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        GuiHandler.openGui("test-gui", new NBTTagCompound());
    }
    
    public String func_71517_b() {
        return "creative-gui";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "opens a test gui";
    }
}
