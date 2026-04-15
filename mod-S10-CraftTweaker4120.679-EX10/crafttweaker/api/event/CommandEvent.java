// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenSetter;
import crafttweaker.api.command.ICommand;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.api.command.ICommandSender;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.CommandEvent")
@ZenRegister
public interface CommandEvent extends IEventCancelable
{
    @ZenGetter("commandSender")
    ICommandSender getCommandSender();
    
    @ZenGetter("command")
    ICommand getCommand();
    
    @ZenGetter("parameters")
    String[] getParameters();
    
    @ZenSetter("parameters")
    void setParameters(final String[] p0);
}
