// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.impl;

import stanhebben.zenscript.util.ZenPosition;
import java.io.PrintStream;
import stanhebben.zenscript.IZenErrorLogger;

public class GenericErrorLogger implements IZenErrorLogger
{
    private final PrintStream output;
    
    public GenericErrorLogger(final PrintStream output) {
        this.output = output;
    }
    
    @Override
    public void error(final ZenPosition position, final String message) {
        if (position == null) {
            this.output.println("System> " + message);
        }
        else {
            this.output.println(position + "> " + message);
        }
    }
    
    @Override
    public void warning(final ZenPosition position, final String message) {
        if (position == null) {
            this.output.println("system> " + message);
        }
        else {
            this.output.println(position + "> " + message);
        }
    }
    
    @Override
    public void info(final ZenPosition position, final String message) {
        if (position == null) {
            this.output.println("system> " + message);
        }
        else {
            this.output.println(position + "> " + message);
        }
    }
    
    @Override
    public void error(final String message) {
        this.error(null, message);
    }
    
    @Override
    public void error(final String message, final Throwable e) {
        this.error(null, message);
        e.printStackTrace(this.output);
    }
    
    @Override
    public void warning(final String message) {
        this.warning(null, message);
    }
    
    @Override
    public void info(final String message) {
        this.info(null, message);
    }
}
