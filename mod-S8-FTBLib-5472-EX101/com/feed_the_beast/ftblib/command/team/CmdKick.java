// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdKick extends CmdBase
{
    public CmdKick() {
        super("kick", Level.ALL);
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
        if (!p.team.isMember(p2)) {
            throw FTBLib.error(sender, "ftblib.lang.team.error.not_member", p2.getDisplayName());
        }
        if (!p2.equalsPlayer(p)) {
            p.team.removeMember(p2);
            return;
        }
        throw FTBLib.error(sender, "ftblib.lang.team.error.must_transfer_ownership", new Object[0]);
    }
}
