// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.events.team.ForgeTeamCreatedEvent;
import com.feed_the_beast.ftblib.lib.EnumTeamColor;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.TeamType;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.FTBLib;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdCreateServerTeam extends CmdBase
{
    public CmdCreateServerTeam() {
        super("create_server_team", Level.OP_OR_SP);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        this.checkArgs(sender, args, 1);
        if (!CmdCreate.isValidTeamID(args[0])) {
            throw FTBLib.error(sender, "ftblib.lang.team.id_invalid", new Object[0]);
        }
        if (Universe.get().getTeam(args[0]).isValid()) {
            throw FTBLib.error(sender, "ftblib.lang.team.id_already_exists", new Object[0]);
        }
        final Universe universe = Universe.get();
        universe.clearCache();
        final ForgeTeam team = new ForgeTeam(universe, universe.generateTeamUID((short)0), args[0], TeamType.SERVER);
        team.setTitle(team.getId());
        team.setColor(EnumTeamColor.NAME_MAP.getRandom(sender.func_130014_f_().field_73012_v));
        team.universe.addTeam(team);
        new ForgeTeamCreatedEvent(team).post();
        sender.func_145747_a(FTBLib.lang(sender, "ftblib.lang.team.created", team.getId()));
        team.markDirty();
    }
}
