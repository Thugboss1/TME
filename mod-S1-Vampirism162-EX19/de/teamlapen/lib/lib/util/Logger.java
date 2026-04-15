// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;

public class Logger
{
    private final org.apache.logging.log4j.Logger logger;
    private final Throwable stackInfo;
    private final String packagename;
    private final String modid;
    private boolean debug;
    private boolean displayId;
    
    public Logger(final String modid, final String packagename) {
        this.stackInfo = new Throwable();
        this.debug = false;
        this.displayId = false;
        this.logger = LogManager.getLogger(modid);
        this.packagename = packagename;
        this.modid = modid;
    }
    
    public void bigWarning(final String tag, final String format, final Object... data) {
        this.log(Level.WARN, tag, "*************************************************************", new Object[0]);
        this.log(Level.WARN, tag, "-------------- %s --------------", tag);
        this.w(tag, format, data);
        this.log(Level.WARN, tag, "*************************************************************", new Object[0]);
    }
    
    public void d(final String tag, final String format, final Object... data) {
        if (this.debug) {
            this.log(Level.INFO, tag, format, data);
        }
        else {
            this.log(Level.DEBUG, tag, format, data);
        }
    }
    
    public void displayModID() {
        this.displayId = true;
    }
    
    public void e(final String tag, final Throwable t, final String format, final Object... data) {
        this.log(Level.ERROR, tag, format, data);
        this.logger.catching(Level.ERROR, t);
    }
    
    public void e(final String tag, final String format, final Object... data) {
        this.log(Level.ERROR, tag, format, data);
    }
    
    public void i(final String tag, final String format, final Object... data) {
        this.log(Level.INFO, tag, format, data);
    }
    
    public boolean isDebug() {
        return this.debug;
    }
    
    public void setDebug(final boolean debug) {
        this.debug = debug;
    }
    
    public void t(final String format, final Object... data) {
        this.log(Level.INFO, "Test", format, data);
    }
    
    public void w(final String tag, final String format, final Object... data) {
        this.log(Level.WARN, tag, format, data);
    }
    
    private String getLogLocation(final Throwable t) {
        final StackTraceElement[] stack = t.getStackTrace();
        if (stack.length < 3) {
            return "";
        }
        final StackTraceElement caller = stack[2];
        final String msg = caller.getClassName() + "." + caller.getMethodName() + "(" + caller.getFileName() + ":" + caller.getLineNumber() + ")";
        return msg.replace(this.packagename, "{" + this.modid + "}");
    }
    
    private void log(final Level level, String tag, final String format, final Object... data) {
        if (tag == null) {
            tag = this.getLogLocation(this.stackInfo.fillInStackTrace());
        }
        this.logger.log(level, (this.displayId ? ('[' + this.modid + ']') : "") + '[' + tag + ']' + String.format(format, data));
    }
}
