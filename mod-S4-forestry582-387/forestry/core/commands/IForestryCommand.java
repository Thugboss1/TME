// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import net.minecraft.command.ICommandSender;
import java.util.SortedSet;
import net.minecraft.command.ICommand;

public interface IForestryCommand extends ICommand
{
    String getFullCommandString();
    
    int getPermissionLevel();
    
    SortedSet<SubCommand> getChildren();
    
    void printHelp(final ICommandSender p0);
}
