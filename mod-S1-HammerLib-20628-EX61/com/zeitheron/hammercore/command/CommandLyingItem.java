// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.item.Item;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.zeitheron.hammercore.internal.blocks.BlockLyingItem;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandLyingItem extends CommandBase
{
    public String func_71517_b() {
        return "hc_lying_item";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final BlockPos blockpos = func_175757_a(sender, args, 0, false);
        final ItemStack stack = parseStack(sender, args, 3);
        if (!stack.func_190926_b() && BlockLyingItem.place(sender.func_130014_f_(), blockpos, stack) != null) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Lying item successfully placed!"));
            return;
        }
        throw new CommandException("Unable to place item in world!", new Object[0]);
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        final List<String> c = new ArrayList<String>();
        if (args.length < 4) {
            c.addAll(func_175771_a(args, 0, targetPos));
        }
        if (args.length == 4) {
            c.addAll(func_175762_a(args, (Collection)Item.field_150901_e.func_148742_b()));
        }
        return c;
    }
    
    public static ItemStack parseStack(final ICommandSender sender, final String[] args, final int startIndex) throws CommandException {
        final Item item = func_147179_f(sender, args[startIndex]);
        final int i = (args.length >= 2 + startIndex) ? func_175764_a(args[startIndex + 1], 1, item.func_77639_j()) : 1;
        final int j = (args.length >= 3 + startIndex) ? func_175755_a(args[startIndex + 2]) : 0;
        final ItemStack itemstack = new ItemStack(item, i, j);
        if (args.length >= 4 + startIndex) {
            final String s = func_180529_a(args, startIndex + 3);
            try {
                itemstack.func_77982_d(JsonToNBT.func_180713_a(s));
            }
            catch (final NBTException nbtexception) {
                throw new CommandException("commands.give.tagError", new Object[] { nbtexception.getMessage() });
            }
        }
        return itemstack;
    }
}
