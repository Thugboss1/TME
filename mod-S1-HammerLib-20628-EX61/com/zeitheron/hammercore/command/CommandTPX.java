// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandTPX extends CommandBase
{
    public String func_71517_b() {
        return "hc_tpx";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Used to tp between 2 points on server. Can be used between dimensions";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        EntityPlayerMP mp = func_71521_c(sender);
        if (args.length == 1) {
            final EntityPlayerMP target = func_184888_a(server, sender, args[0]);
            final int dim = target.field_70170_p.field_73011_w.getDimension();
            WorldUtil.teleportPlayer(mp, dim, target.field_70165_t, target.field_70163_u, target.field_70161_v);
            mp.func_145747_a((ITextComponent)new TextComponentString("Teleported to " + args[0] + " in dimension " + dim));
        }
        else if (args.length == 3) {
            final double x = args[0].startsWith("~") ? (mp.field_70165_t + ((args[0].length() > 1) ? func_175765_c(args[0].substring(1)) : 0.0)) : func_175765_c(args[0]);
            final double y = args[1].startsWith("~") ? (mp.field_70163_u + ((args[1].length() > 1) ? func_175765_c(args[1].substring(1)) : 0.0)) : func_175765_c(args[1]);
            final double z = args[2].startsWith("~") ? (mp.field_70161_v + ((args[2].length() > 1) ? func_175765_c(args[2].substring(1)) : 0.0)) : func_175765_c(args[2]);
            WorldUtil.teleportPlayer(mp, mp.field_70170_p.field_73011_w.getDimension(), x, y, z);
            mp.func_145747_a((ITextComponent)new TextComponentString("Teleported to " + x + " " + y + " " + z));
        }
        else if (args.length == 4) {
            try {
                mp = func_184888_a(server, sender, args[0]);
                final double x = args[1].startsWith("~") ? (mp.field_70165_t + ((args[1].length() > 1) ? func_175765_c(args[1].substring(1)) : 0.0)) : func_175765_c(args[1]);
                final double y = args[2].startsWith("~") ? (mp.field_70163_u + ((args[2].length() > 1) ? func_175765_c(args[2].substring(1)) : 0.0)) : func_175765_c(args[2]);
                final double z = args[3].startsWith("~") ? (mp.field_70161_v + ((args[3].length() > 1) ? func_175765_c(args[3].substring(1)) : 0.0)) : func_175765_c(args[3]);
                WorldUtil.teleportPlayer(mp, mp.field_70170_p.field_73011_w.getDimension(), x, y, z);
                mp.func_145747_a((ITextComponent)new TextComponentString("Teleported " + args[0] + " to " + x + " " + y + " " + z));
            }
            catch (final PlayerNotFoundException nfe) {
                final double x2 = args[0].startsWith("~") ? (mp.field_70165_t + ((args[0].length() > 1) ? func_175765_c(args[0].substring(1)) : 0.0)) : func_175765_c(args[0]);
                final double y2 = args[1].startsWith("~") ? (mp.field_70163_u + ((args[1].length() > 1) ? func_175765_c(args[1].substring(1)) : 0.0)) : func_175765_c(args[1]);
                final double z2 = args[2].startsWith("~") ? (mp.field_70161_v + ((args[2].length() > 1) ? func_175765_c(args[2].substring(1)) : 0.0)) : func_175765_c(args[2]);
                final int dim2 = func_175755_a(args[3]);
                WorldUtil.teleportPlayer(mp, dim2, x2, y2, z2);
                mp.func_145747_a((ITextComponent)new TextComponentString("Teleported to " + x2 + " " + y2 + " " + z2 + " in dimension " + dim2));
            }
        }
        else if (args.length == 5) {
            mp = func_184888_a(server, sender, args[0]);
            final double x = args[1].startsWith("~") ? (mp.field_70165_t + ((args[1].length() > 1) ? func_175765_c(args[1].substring(1)) : 0.0)) : func_175765_c(args[1]);
            final double y = args[2].startsWith("~") ? (mp.field_70163_u + ((args[2].length() > 1) ? func_175765_c(args[2].substring(1)) : 0.0)) : func_175765_c(args[2]);
            final double z = args[3].startsWith("~") ? (mp.field_70161_v + ((args[3].length() > 1) ? func_175765_c(args[3].substring(1)) : 0.0)) : func_175765_c(args[3]);
            final int dim3 = func_175755_a(args[4]);
            WorldUtil.teleportPlayer(mp, dim3, x, y, z);
            mp.func_145747_a((ITextComponent)new TextComponentString("Teleported " + args[0] + " to " + x + " " + y + " " + z + " in dimension " + dim3));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("Invalid length of " + args.length + ". Expected 1, 3, 4 or 5."));
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        return (args.length == 1) ? Arrays.asList(server.func_184103_al().func_72369_d()) : new ArrayList<String>();
    }
}
