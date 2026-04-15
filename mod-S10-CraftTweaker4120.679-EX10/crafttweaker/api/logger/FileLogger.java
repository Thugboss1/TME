// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.logger;

import crafttweaker.api.player.IPlayer;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.File;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.regex.Pattern;
import crafttweaker.runtime.ILogger;

public class FileLogger implements ILogger
{
    private static final Pattern FORMATTING_CODE_PATTERN;
    private final Writer writer;
    private final PrintWriter printWriter;
    private boolean isDefaultDisabled;
    
    public FileLogger(final File output) {
        this.isDefaultDisabled = false;
        try {
            this.writer = new OutputStreamWriter(new FileOutputStream(output), "utf-8");
            this.printWriter = new PrintWriter(this.writer);
        }
        catch (final UnsupportedEncodingException ex) {
            throw new RuntimeException("What the heck?");
        }
        catch (final FileNotFoundException ex2) {
            throw new RuntimeException("Could not open log file " + output);
        }
    }
    
    @Override
    public void logCommand(final String message) {
        try {
            this.writer.write(this.stripMessage(message) + "\n");
            this.writer.flush();
        }
        catch (final IOException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Override
    public void logInfo(final String message) {
        try {
            this.writer.write("INFO: " + this.stripMessage(message) + "\n");
            this.writer.flush();
        }
        catch (final IOException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Override
    public void logWarning(final String message) {
        try {
            this.writer.write("WARNING: " + this.stripMessage(message) + "\n");
            this.writer.flush();
        }
        catch (final IOException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Override
    public void logError(final String message) {
        this.logError(message, null);
    }
    
    @Override
    public void logError(final String message, final Throwable exception) {
        try {
            this.writer.write("ERROR: " + this.stripMessage(message) + "\n");
            if (exception != null) {
                exception.printStackTrace(this.printWriter);
            }
            this.writer.flush();
        }
        catch (final IOException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    @Override
    public void logPlayer(final IPlayer player) {
    }
    
    public String stripMessage(final String message) {
        return (message == null) ? null : FileLogger.FORMATTING_CODE_PATTERN.matcher(message).replaceAll("");
    }
    
    @Override
    public void logDefault(final String message) {
        if (!this.isLogDisabled()) {
            this.logInfo(message);
        }
    }
    
    @Override
    public boolean isLogDisabled() {
        return this.isDefaultDisabled;
    }
    
    @Override
    public void setLogDisabled(final boolean logDisabled) {
        this.isDefaultDisabled = logDisabled;
    }
    
    static {
        FORMATTING_CODE_PATTERN = Pattern.compile("(?i)" + String.valueOf('§') + "[0-9A-FK-OR]");
    }
}
