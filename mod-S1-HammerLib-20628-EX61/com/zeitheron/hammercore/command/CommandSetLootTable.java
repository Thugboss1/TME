// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import net.minecraft.world.storage.loot.LootTableList;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntityLockableLoot;
import net.minecraft.util.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandSetLootTable extends CommandBase
{
    public String func_71517_b() {
        return "hc_setloottable";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Applies a loot table to inventory";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final int x = func_175755_a(args[0]);
        final int y = func_175755_a(args[1]);
        final int z = func_175755_a(args[2]);
        final ResourceLocation table = new ResourceLocation(args[3]);
        final TileEntityLockableLoot loot = WorldUtil.cast(sender.func_130014_f_().func_175625_s(new BlockPos(x, y, z)), TileEntityLockableLoot.class);
        if (loot != null) {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GREEN + "Loot table applied!"));
            loot.func_174888_l();
            loot.func_189404_a(table, 0L);
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "Tile Entity at " + x + "," + y + "," + z + " is not a lootable tile!"));
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        final List<String> tabs = new ArrayList<String>();
        tabs.addAll(func_175771_a(args, 0, targetPos));
        if (args.length == 4) {
            tabs.addAll(func_175762_a(args, (Collection)LootTableList.func_186374_a()));
        }
        return tabs;
    }
}
