// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.command;

import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.server.IServer;
import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.command.ICommand")
@ZenRegister
public interface ICommand
{
    @ZenGetter("name")
    String getName();
    
    @ZenMethod
    String getUsage(final ICommandSender p0);
    
    @ZenGetter("aliases")
    List<String> getAliases();
    
    @ZenMethod
    void execute(final IServer p0, final ICommandSender p1, final String[] p2);
    
    @ZenMethod
    boolean checkPermission(final IServer p0, final ICommandSender p1);
    
    @ZenMethod
    List<String> getTabCompletions(final IServer p0, final ICommandSender p1, final String[] p2, @Optional final IBlockPos p3);
    
    @ZenMethod
    boolean isUsernameIndex(final String[] p0, final int p1);
    
    @ZenOperator(OperatorType.COMPARE)
    int compare(final ICommand p0);
    
    Object getInternal();
}
