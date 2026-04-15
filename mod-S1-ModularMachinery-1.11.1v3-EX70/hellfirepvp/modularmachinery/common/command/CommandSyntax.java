// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.command;

import net.minecraft.command.CommandException;
import net.minecraft.entity.player.EntityPlayerMP;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.machine.MachineRegistry;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandSyntax extends CommandBase
{
    public String func_71517_b() {
        return "mm-syntax";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "command.modularmachinery.syntax";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayerMP player = func_71521_c(sender);
        player.func_145747_a((ITextComponent)new TextComponentString("Testing Machines:"));
        MachineRegistry.getRegistry().loadMachines((EntityPlayer)player);
        player.func_145747_a((ITextComponent)new TextComponentString(""));
        player.func_145747_a((ITextComponent)new TextComponentString("Testing Recipes:"));
        RecipeRegistry.getRegistry().loadRecipeRegistry((EntityPlayer)player, false);
    }
}
