// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdLeave extends CmdBase
{
    public CmdLeave() {
        super("leave", Level.ALL);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final ForgePlayer p = CommandUtils.getForgePlayer((ICommandSender)func_71521_c(sender));
        if (!p.hasTeam()) {
            throw FTBLib.error(sender, "ftblib.lang.team.error.no_team", new Object[0]);
        }
        if (!p.team.removeMember(p)) {
            throw FTBLib.error(sender, "ftblib.lang.team.error.must_transfer_ownership", new Object[0]);
        }
    }
}
