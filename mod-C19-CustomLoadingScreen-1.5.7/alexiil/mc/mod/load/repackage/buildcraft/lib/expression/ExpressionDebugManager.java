// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import java.util.function.Consumer;

public class ExpressionDebugManager
{
    public static boolean debug;
    public static Consumer<String> logger;
    private static String debugIndentCache;
    
    public static void debugStart(final String text) {
        if (ExpressionDebugManager.debug) {
            debugPrintln(text);
            ExpressionDebugManager.debugIndentCache += "  ";
        }
    }
    
    public static void debugEnd(final String text) {
        if (ExpressionDebugManager.debug) {
            if (ExpressionDebugManager.debugIndentCache.length() > 1) {
                ExpressionDebugManager.debugIndentCache = ExpressionDebugManager.debugIndentCache.substring(2);
            }
            else if (ExpressionDebugManager.debugIndentCache.length() > 0) {
                ExpressionDebugManager.debugIndentCache = "";
            }
            debugPrintln(text);
        }
    }
    
    public static void debugPrintln(final String text) {
        if (ExpressionDebugManager.debug) {
            ExpressionDebugManager.logger.accept(ExpressionDebugManager.debugIndentCache + text);
        }
    }
    
    public static void debugNodeClass(final Class<?> clazz) {
        if (ExpressionDebugManager.debug) {
            debugPrintln("Unknown node class detected!");
            debugNodeClass0(clazz, " ", true);
        }
    }
    
    private static void debugNodeClass0(final Class<?> clazz, final String indent, final boolean isBase) {
        if (clazz == null) {
            return;
        }
        final String before = isBase ? "" : (clazz.isInterface() ? "implements " : "extends ");
        debugPrintln(indent + before + clazz.getName());
        final Class<?> superClazz = clazz.getSuperclass();
        if (superClazz != Object.class) {
            debugNodeClass0(superClazz, indent + " ", false);
        }
        for (final Class<?> inter : clazz.getInterfaces()) {
            debugNodeClass0(inter, indent + " ", false);
        }
    }
    
    static {
        ExpressionDebugManager.debug = false;
        ExpressionDebugManager.logger = System.out::println;
        ExpressionDebugManager.debugIndentCache = "";
    }
}
