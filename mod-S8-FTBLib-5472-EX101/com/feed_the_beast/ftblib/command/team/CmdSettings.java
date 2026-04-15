// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.command.CmdBase;
import com.feed_the_beast.ftblib.lib.command.CmdEditConfigBase;

public class CmdSettings extends CmdEditConfigBase
{
    public CmdSettings() {
        super("settings", Level.ALL);
    }
    
    @Override
    public ConfigGroup getGroup(final ICommandSender sender) throws CommandException {
        final EntityPlayerMP player = func_71521_c(sender);
        final ForgePlayer p = CommandUtils.getForgePlayer((ICommandSender)player);
        if (!p.hasTeam()) {
            FTBLibAPI.sendCloseGuiPacket(player);
            throw FTBLib.error(sender, "ftblib.lang.team.error.no_team", new Object[0]);
        }
        if (!p.team.isModerator(p)) {
            FTBLibAPI.sendCloseGuiPacket(player);
            throw new CommandException("commands.generic.permission", new Object[0]);
        }
        return p.team.getSettings();
    }
    
    @Override
    public IConfigCallback getCallback(final ICommandSender sender) throws CommandException {
        return CommandUtils.getForgePlayer(sender).team;
    }
}
