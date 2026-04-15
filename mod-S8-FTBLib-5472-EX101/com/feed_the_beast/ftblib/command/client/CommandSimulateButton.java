// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.client;

import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CommandSimulateButton extends CmdBase
{
    public CommandSimulateButton() {
        super("ftblib_simulate_button", Level.ALL);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!Minecraft.func_71410_x().field_71439_g.func_184812_l_()) {
            return;
        }
        GuiHelper.BLANK_GUI.handleClick(StringUtils.joinSpaceUntilEnd(0, args));
    }
}
