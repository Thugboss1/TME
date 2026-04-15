// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.client;

import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CommandPrintItem extends CmdBase
{
    public CommandPrintItem() {
        super("print_item", Level.ALL);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!(sender instanceof EntityPlayer)) {
            return;
        }
        if (!Minecraft.func_71410_x().field_71439_g.func_184812_l_()) {
            return;
        }
        final ItemStack stack = ((EntityPlayer)sender).func_184586_b(EnumHand.MAIN_HAND);
        if (stack.func_190926_b()) {
            return;
        }
        final HashSet<String> argsSet = new HashSet<String>(Arrays.asList(args));
        final ITextComponent component = (ITextComponent)new TextComponentString(stack.func_82833_r() + " :: " + NBTUtils.getColoredNBTString((NBTBase)stack.serializeNBT()));
        component.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, stack.serializeNBT().toString()));
        sender.func_145747_a(component);
        if (argsSet.contains("copy")) {
            GuiScreen.func_146275_d(stack.serializeNBT().toString());
        }
    }
}
