// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.command;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandAddVis extends CommandBase
{
    public String func_71517_b() {
        return "addvis";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "addvis <vis>";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length < 1) {
            return;
        }
        try {
            AuraHelper.addVis(sender.func_130014_f_(), sender.func_180425_c(), Float.parseFloat(args[0]));
        }
        catch (final NumberFormatException e) {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "Error, invalid float"));
        }
    }
    
    public int func_82362_a() {
        return 2;
    }
}
