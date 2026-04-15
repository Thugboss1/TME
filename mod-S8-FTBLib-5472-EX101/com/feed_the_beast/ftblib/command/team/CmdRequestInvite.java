// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.util.text.event.ClickEvent;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.EnumTeamStatus;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdRequestInvite extends CmdBase
{
    public CmdRequestInvite() {
        super("request_invite", Level.ALL);
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 1) {
            return func_175762_a(args, (Collection)EnumTeamStatus.VALID_VALUES);
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final ForgePlayer p = CommandUtils.getForgePlayer((ICommandSender)func_71521_c(sender));
        if (p.hasTeam()) {
            throw FTBLib.error(sender, "ftblib.lang.team.error.must_leave", new Object[0]);
        }
        this.checkArgs(sender, args, 1);
        final ForgeTeam team = Universe.get().getTeam(args[0]);
        if (!team.isValid()) {
            throw FTBLib.error(sender, "error", args[0]);
        }
        team.setRequestingInvite(p, true);
        final ITextComponent component = (ITextComponent)new TextComponentString("");
        component.func_150257_a((ITextComponent)new TextComponentTranslation("ftblib.lang.team.gui.members.requesting_invite", new Object[0]));
        component.func_150258_a(": ");
        component.func_150257_a(StringUtils.color(p.getDisplayName(), TextFormatting.BLUE));
        component.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/team status " + p.getName() + " member"));
        for (final ForgePlayer player : team.getPlayersWithStatus(EnumTeamStatus.MOD)) {
            if (player.isOnline()) {
                player.getPlayer().func_145747_a((ITextComponent)new TextComponentTranslation("ftblib.lang.team.gui.members.requesting_invite", new Object[0]));
            }
        }
    }
}
