// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.command.argument;

import java.util.Iterator;
import java.util.List;

public class CommandArguments
{
    private List<Argument<?>> arguments;
    
    public CommandArguments(final List<Argument<?>> arguments) {
        this.arguments = arguments;
    }
    
    public boolean hasArgument(final String name) {
        for (final Argument argument : this.arguments) {
            if (argument.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    public <T> T getArgument(final String name) {
        for (final Argument<?> argument : this.arguments) {
            if (argument.getName().equals(name)) {
                return (T)argument.getValue();
            }
        }
        return null;
    }
}
