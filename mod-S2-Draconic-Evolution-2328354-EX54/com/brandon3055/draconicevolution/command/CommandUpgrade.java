// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.command;

import java.util.Collection;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandUpgrade extends CommandBase
{
    public String func_71517_b() {
        return "de_upgrade";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/de_upgrade";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 0) {
            sender.func_145747_a((ITextComponent)new TextComponentString("/de_upgrade clear"));
            sender.func_145747_a((ITextComponent)new TextComponentString("/de_upgrade list"));
            sender.func_145747_a((ITextComponent)new TextComponentString("/de_upgrade <upgade> <level>"));
            return;
        }
        final ItemStack stack = func_71521_c(sender).func_184614_ca();
        if (stack.func_190926_b()) {
            throw new CommandException("Item Not Found", new Object[0]);
        }
        if (!(stack.func_77973_b() instanceof IUpgradableItem)) {
            throw new CommandException("Item Not Upgradable", new Object[0]);
        }
        if (args.length == 1 && args[0].equals("clear")) {
            if (stack.func_77942_o()) {
                stack.func_77978_p().func_74782_a("DEUpgrades", (NBTBase)new NBTTagCompound());
            }
            return;
        }
        if (args.length == 1 && args[0].equals("list")) {
            for (final String s : ((IUpgradableItem)stack.func_77973_b()).getValidUpgrades(stack)) {
                sender.func_145747_a((ITextComponent)new TextComponentString(s));
            }
            return;
        }
        if (args.length == 2) {
            final List<String> list = ((IUpgradableItem)stack.func_77973_b()).getValidUpgrades(stack);
            if (!list.contains(args[0])) {
                throw new CommandException("Upgrade is invalid or not applicable for this item", new Object[0]);
            }
            try {
                final int level = Integer.parseInt(args[1]);
                UpgradeHelper.setUpgradeLevel(stack, args[0], level);
                return;
            }
            catch (final Exception e) {
                throw new CommandException("Expected Number... Found " + args[1], new Object[0]);
            }
        }
        sender.func_145747_a((ITextComponent)new TextComponentString("/de_upgrade clear"));
        sender.func_145747_a((ITextComponent)new TextComponentString("/de_upgrade list"));
        sender.func_145747_a((ITextComponent)new TextComponentString("/de_upgrade <upgade> <level>"));
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        try {
            final ItemStack stack = func_71521_c(sender).func_184614_ca();
            final List<String> list = new ArrayList<String>();
            list.add("clear");
            list.add("list");
            list.addAll(((IUpgradableItem)stack.func_77973_b()).getValidUpgrades(stack));
            return func_175762_a(args, (Collection)list);
        }
        catch (final Exception ex) {
            return super.func_184883_a(server, sender, args, targetPos);
        }
    }
}
