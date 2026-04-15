// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.util.math.BlockPos;
import java.io.IOException;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.utils.structure.StructureAPI;
import net.minecraft.command.CommandBase;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ICommand;

public class CommandBuildStructure implements ICommand
{
    public String func_71517_b() {
        return "hc_buildstr";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Use /hc_buildstr <structure, use TAB> OR /hc_buildstr <x> <y> <z> <structure, use TAB>";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length != 1 && args.length != 4) {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "Illegal argument count, required: 1 or 4"));
            return;
        }
        BlockPos startPos = null;
        if (args.length == 1) {
            startPos = sender.func_180425_c();
        }
        if (args.length == 4) {
            startPos = CommandBase.func_175757_a(sender, args, 1, false);
        }
        if (!StructureAPI.GetAllStructures().contains(args[0])) {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "Illegal value (" + args[0] + ")"));
            return;
        }
        sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.YELLOW + "Building " + args[0] + "..."));
        final long start = System.currentTimeMillis();
        try {
            StructureAPI.Import(sender.func_130014_f_(), startPos, StructureAPI.ParseBuiltin(new ResourceLocation(args[0])));
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GREEN + args[0] + " built in " + (System.currentTimeMillis() - start) + " ms."));
        }
        catch (final IOException e) {
            e.printStackTrace();
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + args[0] + " wasn't built: " + e.getMessage()));
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        return (args.length == 1) ? new ArrayList<String>(StructureAPI.GetAllStructures()) : ((args.length > 1 && args.length < 5) ? CommandBase.func_175771_a(args, 1, targetPos) : new ArrayList<String>());
    }
    
    public int compareTo(final ICommand o) {
        return -1;
    }
    
    public List<String> func_71514_a() {
        return Collections.emptyList();
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return sender.func_70003_b(2, "gamemode");
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
}
