// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.command;

import stanhebben.zenscript.annotations.ZenGetter;
import java.util.Map;
import java.util.List;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.world.IBlockPos;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.command.ICommandManager")
@ZenRegister
public interface ICommandManager
{
    @ZenMethod
    int executeCommand(final ICommandSender p0, final String p1);
    
    @ZenMethod
    List<String> getTabCompletions(final ICommandSender p0, final String p1, @Optional final IBlockPos p2);
    
    @ZenMethod
    List<ICommand> getPossibleCommands(final ICommandSender p0);
    
    @ZenGetter("commands")
    Map<String, ICommand> getCommands();
}
