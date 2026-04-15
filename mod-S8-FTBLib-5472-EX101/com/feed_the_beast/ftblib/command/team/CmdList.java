// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdList extends CmdBase
{
    public CmdList() {
        super("list", Level.ALL);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        sender.func_145747_a(FTBLib.lang(sender, "commands.team.list.teams", Universe.get().getTeams().size()));
        for (final ForgeTeam team : Universe.get().getTeams()) {
            sender.func_145747_a(team.getCommandTitle());
        }
    }
}
