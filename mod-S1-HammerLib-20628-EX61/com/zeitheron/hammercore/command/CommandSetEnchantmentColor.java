// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import net.minecraft.command.CommandException;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandSetEnchantmentColor extends CommandBase
{
    public String func_71517_b() {
        return "hc_setenchcol";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Use /hc_setenchcol <hex color> to apply custom color to held item";
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (sender instanceof EntityPlayer) {
            final EntityPlayer pl = (EntityPlayer)sender;
            pl.func_145747_a((ITextComponent)new TextComponentString("Color changed."));
            final ItemStack stack = pl.func_184614_ca();
            stack.func_77982_d(stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound());
            stack.func_77978_p().func_74778_a("HCCustomEnch", args[0]);
        }
    }
}
