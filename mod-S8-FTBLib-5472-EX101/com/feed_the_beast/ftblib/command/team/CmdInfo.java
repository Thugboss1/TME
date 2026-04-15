// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraft.command.CommandException;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.FTBLib;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.data.Universe;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CmdInfo extends CmdBase
{
    public CmdInfo() {
        super("info", Level.ALL);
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
        sender.func_145747_a(FTBLib.lang(sender, "commands.team.info.id", StringUtils.color((ITextComponent)new TextComponentString(team.getId()), TextFormatting.BLUE)));
        sender.func_145747_a(FTBLib.lang(sender, "commands.team.info.uid", StringUtils.color((ITextComponent)new TextComponentString(team.getUID() + " / " + String.format("%04x", team.getUID())), TextFormatting.BLUE)));
        sender.func_145747_a(FTBLib.lang(sender, "commands.team.info.owner", (team.getOwner() == null) ? "-" : StringUtils.color(team.getOwner().getDisplayName(), TextFormatting.BLUE)));
        final ITextComponent component = (ITextComponent)new TextComponentString("");
        component.func_150256_b().func_150238_a(TextFormatting.GOLD);
        boolean first = true;
        for (final ForgePlayer player : team.getMembers()) {
            if (first) {
                first = false;
            }
            else {
                component.func_150258_a(", ");
            }
            final ITextComponent n = player.getDisplayName();
            n.func_150256_b().func_150238_a(TextFormatting.BLUE);
            component.func_150257_a(n);
        }
        sender.func_145747_a(FTBLib.lang(sender, "commands.team.info.members", component));
    }
}
