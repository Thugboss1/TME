// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.EnumTeamStatus;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.Collections;
import java.util.List;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdStatus extends CmdBase
{
    public CmdStatus() {
        super("status", Level.ALL);
    }
    
    public List<String> func_71514_a() {
        return Collections.singletonList("set_status");
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 2) {
            return func_175762_a(args, (Collection)EnumTeamStatus.VALID_VALUES);
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return index == 0;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final ForgePlayer p = CommandUtils.getForgePlayer((ICommandSender)func_71521_c(sender));
        if (!p.hasTeam()) {
            throw FTBLib.error(sender, "ftblib.lang.team.error.no_team", new Object[0]);
        }
        if (!p.team.isModerator(p)) {
            throw new CommandException("commands.generic.permission", new Object[0]);
        }
        this.checkArgs(sender, args, 1);
        final ForgePlayer p2 = CommandUtils.getForgePlayer(sender, args[0]);
        if (args.length == 1) {
            sender.func_145747_a(EnumTeamStatus.NAME_MAP.getDisplayName(sender, p.team.getHighestStatus(p2)));
            return;
        }
        if (p.team.isOwner(p2)) {
            throw FTBLib.error(sender, "ftblib.lang.team.permission.owner", new Object[0]);
        }
        if (!p.team.isModerator(p)) {
            throw new CommandException("commands.generic.permission", new Object[0]);
        }
        final EnumTeamStatus status = EnumTeamStatus.NAME_MAP.get(args[1].toLowerCase());
        if (status.canBeSet()) {
            p.team.setStatus(p2, status);
            sender.func_145747_a(FTBLib.lang(sender, "commands.team.status.set", p2.getDisplayName(), EnumTeamStatus.NAME_MAP.getDisplayName(sender, status)));
        }
        else {
            sender.func_145747_a(FTBLib.lang(sender, "commands.team.status.cant_set", new Object[0]));
        }
    }
}
