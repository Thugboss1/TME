// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.command;

import net.minecraft.command.CommandBase;
import java.util.OptionalInt;
import net.minecraftforge.common.DimensionManager;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.server.permission.PermissionAPI;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import net.minecraft.command.EntitySelector;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;

public class CommandUtils
{
    public static CommandException error(final ITextComponent component) {
        return new CommandException("disconnect.genericReason", new Object[] { component });
    }
    
    public static ForgePlayer getForgePlayer(final ICommandSender sender) throws CommandException {
        final ForgePlayer p = Universe.get().getPlayer(sender);
        if (p.isFake()) {
            throw new CommandException("commands.generic.player.notFound", new Object[] { sender.func_70005_c_() });
        }
        return p;
    }
    
    public static ForgePlayer getForgePlayer(final ICommandSender sender, final String name) throws CommandException {
        ForgePlayer p = null;
        switch (name) {
            case "@r": {
                final ForgePlayer[] players = Universe.get().getOnlinePlayers().toArray(new ForgePlayer[0]);
                p = ((players.length == 0) ? null : players[MathUtils.RAND.nextInt(players.length)]);
                break;
            }
            case "@ra": {
                final ForgePlayer[] players = Universe.get().getPlayers().toArray(new ForgePlayer[0]);
                p = ((players.length == 0) ? null : players[MathUtils.RAND.nextInt(players.length)]);
                break;
            }
            case "@p": {
                if (sender instanceof EntityPlayerMP && !ServerUtils.isFake((EntityPlayerMP)sender)) {
                    return Universe.get().getPlayer(sender);
                }
                p = null;
                double dist = Double.POSITIVE_INFINITY;
                for (final ForgePlayer p2 : Universe.get().getOnlinePlayers()) {
                    if (p == null) {
                        p = p2;
                    }
                    else {
                        final Vec3d pos = sender.func_174791_d();
                        final double d = p2.getPlayer().func_70092_e(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
                        if (d >= dist) {
                            continue;
                        }
                        dist = d;
                        p = p2;
                    }
                }
                break;
            }
            default: {
                final EntityPlayerMP e = (EntityPlayerMP)EntitySelector.func_179652_a(sender, name, (Class)EntityPlayerMP.class);
                if (e == null) {
                    p = Universe.get().getPlayer(name);
                    break;
                }
                p = Universe.get().getPlayer((ICommandSender)e);
                break;
            }
        }
        if (p == null || p.isFake()) {
            throw new CommandException("commands.generic.player.notFound", new Object[] { name });
        }
        return p;
    }
    
    public static ForgeTeam getTeam(final ICommandSender sender, final String id) throws CommandException {
        final ForgeTeam team = Universe.get().getTeam(id);
        if (team.isValid()) {
            return team;
        }
        throw FTBLib.error(sender, "ftblib.lang.team.error.not_found", id);
    }
    
    public static ForgePlayer getSelfOrOther(final ICommandSender sender, final String[] args, final int index) throws CommandException {
        return getSelfOrOther(sender, args, index, "");
    }
    
    public static ForgePlayer getSelfOrOther(final ICommandSender sender, final String[] args, final int index, final String specialPermForOther) throws CommandException {
        if (args.length <= index) {
            return getForgePlayer(sender);
        }
        final ForgePlayer p = getForgePlayer(sender, args[index]);
        if (!specialPermForOther.isEmpty() && sender instanceof EntityPlayerMP && !p.getId().equals(((EntityPlayerMP)sender).func_110124_au()) && !PermissionAPI.hasPermission((EntityPlayer)sender, specialPermForOther)) {
            throw new CommandException("commands.generic.permission", new Object[0]);
        }
        return p;
    }
    
    public static List<String> getDimensionNames() {
        final List<String> list = new ArrayList<String>();
        list.add("all");
        list.add("overworld");
        list.add("nether");
        list.add("end");
        for (final Integer dim : DimensionManager.getStaticDimensionIDs()) {
            if (dim != null && (dim < -1 || dim > 1)) {
                list.add(dim.toString());
            }
        }
        return list;
    }
    
    public static OptionalInt parseDimension(final ICommandSender sender, final String[] args, final int index) throws CommandException {
        if (args.length <= index) {
            return OptionalInt.empty();
        }
        final String lowerCase = args[index].toLowerCase();
        switch (lowerCase) {
            case "overworld":
            case "0": {
                return OptionalInt.of(0);
            }
            case "nether":
            case "-1": {
                return OptionalInt.of(-1);
            }
            case "end":
            case "1": {
                return OptionalInt.of(1);
            }
            case "this":
            case "~": {
                return OptionalInt.of(sender.func_130014_f_().field_73011_w.getDimension());
            }
            case "all":
            case "*": {
                return OptionalInt.empty();
            }
            default: {
                return OptionalInt.of(CommandBase.func_175755_a(args[index]));
            }
        }
    }
}
