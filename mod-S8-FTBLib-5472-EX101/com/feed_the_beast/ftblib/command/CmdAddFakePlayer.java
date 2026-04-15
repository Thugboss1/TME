// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command;

import net.minecraft.command.CommandException;
import java.util.UUID;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdAddFakePlayer extends CmdBase
{
    public CmdAddFakePlayer() {
        super("add_fake_player", Level.OP);
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return index == 0;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        this.checkArgs(sender, args, 2);
        final UUID id = StringUtils.fromString(args[0]);
        if (id == null) {
            throw FTBLib.error(sender, "ftblib.lang.add_fake_player.invalid_uuid", new Object[0]);
        }
        if (Universe.get().getPlayer(id) != null || Universe.get().getPlayer(args[1]) != null) {
            throw FTBLib.error(sender, "ftblib.lang.add_fake_player.player_exists", new Object[0]);
        }
        final ForgePlayer p = new ForgePlayer(Universe.get(), id, args[1]);
        p.team.universe.players.put(p.getId(), p);
        p.clearCache();
        sender.func_145747_a(FTBLib.lang(sender, "ftblib.lang.add_fake_player.added", p.getDisplayName()));
    }
}
