// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import java.util.Arrays;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandPosToLong extends CommandBase
{
    public String func_71517_b() {
        return "hc_postolong";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final BlockPos pos = func_175757_a(sender, args, 0, true);
        final Vec3d e = sender.func_174791_d();
        if (args.length == 3) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Position: " + pos.func_177986_g()));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("Invalid length of " + args.length + ". Expected 3."));
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        return Arrays.asList((args.length == 1) ? (targetPos.func_177958_n() + "") : ((args.length == 2) ? (targetPos.func_177956_o() + "") : ((args.length == 3) ? (targetPos.func_177952_p() + "") : "")));
    }
}
