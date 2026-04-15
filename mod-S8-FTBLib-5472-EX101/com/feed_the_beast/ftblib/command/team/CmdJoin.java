// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.events.team.ForgeTeamChangedEvent;
import com.feed_the_beast.ftblib.FTBLib;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import java.util.Collection;
import java.util.Comparator;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.world.World;
import com.feed_the_beast.ftblib.FTBLibGameRules;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdJoin extends CmdBase
{
    public CmdJoin() {
        super("join", Level.ALL);
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length != 1) {
            return super.func_184883_a(server, sender, args, pos);
        }
        if (!FTBLibGameRules.canJoinTeam((World)server.func_71218_a(0))) {
            return Collections.emptyList();
        }
        final List<String> list = new ArrayList<String>();
        try {
            final ForgePlayer player = CommandUtils.getForgePlayer(sender);
            for (final ForgeTeam team : Universe.get().getTeams()) {
                if (team.addMember(player, true)) {
                    list.add(team.getId());
                }
            }
            if (list.size() > 1) {
                list.sort(null);
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        return func_175762_a(args, (Collection)list);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!FTBLibGameRules.canJoinTeam((World)server.func_71218_a(0))) {
            throw FTBLib.error(sender, "feature_disabled_server", new Object[0]);
        }
        final EntityPlayerMP player = func_71521_c(sender);
        final ForgePlayer p = CommandUtils.getForgePlayer((ICommandSender)player);
        this.checkArgs(sender, args, 1);
        final ForgeTeam team = CommandUtils.getTeam(sender, args[0]);
        if (team.addMember(p, true)) {
            if (p.team.isOwner(p)) {
                new ForgeTeamChangedEvent(team, p.team).post();
                p.team.removeMember(p);
            }
            else if (p.hasTeam()) {
                throw FTBLib.error(sender, "ftblib.lang.team.error.must_leave", new Object[0]);
            }
            team.addMember(p, false);
            return;
        }
        throw FTBLib.error(sender, "ftblib.lang.team.error.not_member", p.getDisplayName());
    }
}
