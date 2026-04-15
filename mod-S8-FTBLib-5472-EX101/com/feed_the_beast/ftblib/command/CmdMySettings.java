// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command;

import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.command.CmdBase;
import com.feed_the_beast.ftblib.lib.command.CmdEditConfigBase;

public class CmdMySettings extends CmdEditConfigBase
{
    public CmdMySettings() {
        super("my_settings", Level.ALL);
    }
    
    @Override
    public ConfigGroup getGroup(final ICommandSender sender) throws CommandException {
        return CommandUtils.getForgePlayer(sender).getSettings();
    }
    
    @Override
    public IConfigCallback getCallback(final ICommandSender sender) throws CommandException {
        return CommandUtils.getForgePlayer(sender);
    }
}
