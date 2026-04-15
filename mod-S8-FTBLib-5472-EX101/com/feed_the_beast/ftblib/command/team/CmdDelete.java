// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.FTBLib;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.data.Universe;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdDelete extends CmdBase
{
    public CmdDelete() {
        super("delete", Level.OP_OR_SP);
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 1) {
            return func_175762_a(args, (Collection)Universe.get().getTeams());
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        this.checkArgs(sender, args, 1);
        final ForgeTeam team = Universe.get().getTeam(args[0]);
        if (!team.isValid()) {
            throw FTBLib.error(sender, "ftblib.lang.team.error.not_found", args[0]);
        }
        final ForgePlayer o = team.getOwner();
        for (final ForgePlayer player : team.getMembers()) {
            if (player != o) {
                team.removeMember(player);
            }
        }
        if (o != null) {
            team.removeMember(o);
        }
        team.delete();
    }
}
