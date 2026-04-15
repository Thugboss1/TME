// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.command;

import net.minecraft.command.ICommandSender;
import javax.annotation.Nullable;
import net.minecraft.command.ICommand;

public interface ICommandWithParent extends ICommand
{
    @Nullable
    ICommand getParent();
    
    void setParent(@Nullable final ICommand p0);
    
    default String func_71518_a(final ICommandSender sender) {
        return "commands." + getCommandPath((ICommand)this) + ".usage";
    }
    
    default String getCommandPath(final ICommand command) {
        return ((command instanceof ICommandWithParent && ((ICommandWithParent)command).getParent() != null) ? (getCommandPath(((ICommandWithParent)command).getParent()) + ".") : "") + command.func_71517_b();
    }
}
