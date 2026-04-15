// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.command;

import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import com.feed_the_beast.ftblib.lib.util.SidedUtils;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.command.CommandException;
import java.util.Collections;
import net.minecraft.command.WrongUsageException;
import com.feed_the_beast.ftblib.lib.data.Universe;
import java.util.Collection;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandChangeProgress extends CommandFTBQuestsBase
{
    public String func_71517_b() {
        return "change_progress";
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 1) {
            return func_175762_a(args, (Collection)ChangeProgress.NAME_MAP.values);
        }
        if (args.length == 2) {
            return func_175762_a(args, Universe.get().getTeams());
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 1) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        final ChangeProgress type = (ChangeProgress)ChangeProgress.NAME_MAP.get(args[0]);
        Collection<ForgeTeam> teams;
        if (args.length == 1) {
            teams = Collections.singleton(Universe.get().getPlayer((ICommandSender)func_71521_c(sender)).team);
        }
        else if (args[1].equals("*")) {
            teams = Universe.get().getTeams();
        }
        else {
            final ForgeTeam team = Universe.get().getTeam(args[1]);
            if (!team.isValid()) {
                throw new CommandException("ftblib.lang.team.error.not_found", new Object[] { args[1] });
            }
            teams = Collections.singleton(team);
        }
        final QuestObject object = (args.length == 2) ? ServerQuestFile.INSTANCE : ServerQuestFile.INSTANCE.get(ServerQuestFile.INSTANCE.getID(args[2]));
        if (object == null) {
            throw CommandUtils.error(SidedUtils.lang(sender, "ftbquests", "commands.ftbquests.change_progress.invalid_id", new Object[] { args[2] }));
        }
        for (final ForgeTeam team2 : teams) {
            object.forceProgress(ServerQuestData.get(team2), type, true);
        }
        sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.ftbquests.change_progress.text", new Object[0]));
    }
}
