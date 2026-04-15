// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command.help;

import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.command.ICommandSender;
import java.util.List;
import net.minecraft.command.ICommand;

public interface IBetterHelpCommand extends ICommand
{
    String getDesc();
    
    List<String> getHelp();
    
    default void displayHelpText(final ICommandSender sender) {
        for (final String line : this.getHelp()) {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.BLUE + line));
        }
    }
    
    default String func_71518_a(final ICommandSender sender) {
        return this.getDesc();
    }
}
