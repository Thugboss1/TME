// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;

public class CLSLog
{
    private static Logger log;
    private static final ThreadLocal<Integer> stack;
    
    public static void info(final String toLog) {
        log(Level.INFO, toLog);
    }
    
    public static void warn(final String text) {
        log(Level.WARN, text);
    }
    
    public static void warn(final String message, final Throwable thrown) {
        log(Level.WARN, message, thrown);
    }
    
    public static void trace(final String message) {
        log(Level.TRACE, message);
    }
    
    public static void log(final Level level, final String text) {
        log().log(level, text);
    }
    
    public static void log(final Level level, final String message, final Throwable t) {
        log().log(level, message, t);
    }
    
    public static Logger log() {
        if (CLSLog.log == null) {
            CLSLog.log = LogManager.getLogger("CustomLoadingScreen");
        }
        return CLSLog.log;
    }
    
    @Deprecated
    public static void temp(final String text) {
        info(text);
    }
    
    private static int getStack() {
        final Integer i = CLSLog.stack.get();
        if (i == null) {
            return 0;
        }
        return i;
    }
    
    private static void logThing(final String place, final String arg, final int indent) {
        final StackTraceElement ste = Thread.currentThread().getStackTrace()[indent];
        final String clazz = ste.getClassName().substring(ste.getClassName().lastIndexOf(46) + 1);
        final String before = StringUtils.repeat("  ", getStack()) + place + " " + clazz + "." + ste.getMethodName();
        info(before + arg);
    }
    
    private static void logThing(final String place, final Object... args) {
        final String spaces = StringUtils.repeat("  ", getStack() + 28);
        String arguments = "(";
        for (int i = 0; i < args.length; ++i) {
            final Object arg = args[i];
            String s = (arg == null) ? "null" : arg.toString();
            s = s.replace("\n", "\n" + spaces + "  ");
            if (s.length() > 30) {
                s = "\n" + spaces + "  " + s + "\n" + spaces;
            }
            if (arg instanceof String) {
                s = "\"" + s + "\"";
            }
            arguments += s;
            if (i < args.length - 1) {
                arguments += ", ";
            }
        }
        arguments += ")";
        logThing(place, arguments, 4);
    }
    
    private static String makeNewLine(String string) {
        if (string.length() < 30) {
            return string;
        }
        final String spaces = StringUtils.repeat("  ", getStack() + 28);
        string = string.replace("\n", "\n" + spaces + "  ");
        if (string.length() > 30) {
            string = "\n" + spaces + "  " + string + "\n" + spaces;
        }
        return string;
    }
    
    public static void justInvoke() {
        CLSLog.stack.set(getStack() + 1);
    }
    
    public static void justReturn() {
        CLSLog.stack.set(getStack() - 1);
    }
    
    public static void logInvoke(final Object... args) {
        logThing("invoke", args);
        justInvoke();
    }
    
    public static void logReturn() {
        justReturn();
        logThing("return", new Object[0]);
    }
    
    public static void logReturn(final Object arg) {
        justReturn();
        logThing("return", arg);
    }
    
    public static void logIf(final Object arg1, final Object arg2, final int opcode) {
        boolean returnVal = false;
        String text = null;
        switch (opcode) {
            case 165:
            case 198: {
                text = arg1 + " == " + arg2;
                returnVal = (arg1 == arg2);
                break;
            }
            case 166:
            case 199: {
                text = arg1 + " != " + arg2;
                returnVal = (arg1 != arg2);
                break;
            }
            case 153:
            case 159: {
                text = arg1 + " == " + arg2;
                returnVal = (arg1 != arg2);
                break;
            }
            case 154:
            case 160: {
                text = arg1 + " != " + arg2;
                returnVal = (arg1 != arg2);
                break;
            }
            case 158:
            case 164: {
                text = arg1 + " <= " + arg2;
                returnVal = ((double)arg1 <= (double)arg2);
                break;
            }
            case 155:
            case 161: {
                text = arg1 + " < " + arg2;
                returnVal = ((double)arg1 < (double)arg2);
                break;
            }
            case 156:
            case 162: {
                text = arg1 + " >= " + arg2;
                returnVal = ((double)arg1 >= (double)arg2);
                break;
            }
            case 157:
            case 163: {
                text = arg1 + " > " + arg2;
                returnVal = ((double)arg1 > (double)arg2);
                break;
            }
            default: {
                text = "Unknown Opcode " + opcode;
                break;
            }
        }
        logThing("if", "(" + makeNewLine(text) + ") returned " + returnVal, 3);
    }
    
    static {
        stack = new ThreadLocal<Integer>();
    }
}
