// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.zenscript;

import crafttweaker.runtime.GlobalFunctions;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.lang.reflect.Field;
import java.util.logging.Level;
import java.util.logging.Logger;
import stanhebben.zenscript.symbols.SymbolJavaStaticField;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.symbols.SymbolJavaStaticMethod;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.parser.Token;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.SymbolType;
import stanhebben.zenscript.type.ZenTypeNative;
import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.annotations.BracketHandler;
import java.lang.annotation.Annotation;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.annotations.ZenExpansion;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.IZenCompileEnvironment;
import stanhebben.zenscript.IZenErrorLogger;
import stanhebben.zenscript.symbols.SymbolPackage;
import stanhebben.zenscript.compiler.TypeRegistry;
import stanhebben.zenscript.util.Pair;
import java.util.Set;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Map;

public class GlobalRegistry
{
    private static final Map<String, IZenSymbol> globals;
    private static final Set<Pair<Integer, IBracketHandler>> bracketHandlers;
    private static final TypeRegistry types;
    private static final SymbolPackage root;
    private static final IZenErrorLogger errors;
    private static final IZenCompileEnvironment environment;
    private static final Map<String, TypeExpansion> expansions;
    
    private GlobalRegistry() {
    }
    
    public static void registerGlobal(final String name, final IZenSymbol symbol) {
        if (GlobalRegistry.globals.containsKey(name)) {
            throw new IllegalArgumentException("symbol already exists: " + name);
        }
        GlobalRegistry.globals.put(name, symbol);
    }
    
    public static void registerExpansion(final Class<?> cls) {
        try {
            for (final Annotation annotation : cls.getAnnotations()) {
                if (annotation instanceof ZenExpansion) {
                    final ZenExpansion eAnnotation = (ZenExpansion)annotation;
                    if (!GlobalRegistry.expansions.containsKey(eAnnotation.value())) {
                        GlobalRegistry.expansions.put(eAnnotation.value(), new TypeExpansion(eAnnotation.value()));
                    }
                    GlobalRegistry.expansions.get(eAnnotation.value()).expand(cls, GlobalRegistry.types);
                }
            }
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
    }
    
    public static void registerBracketHandler(final IBracketHandler handler) {
        int prio = 10;
        if (handler.getClass().getAnnotation(BracketHandler.class) != null) {
            prio = handler.getClass().getAnnotation(BracketHandler.class).priority();
        }
        else {
            CraftTweakerAPI.logInfo(handler.getClass().getName() + " is missing a BracketHandler annotation, setting the priority to " + prio);
        }
        GlobalRegistry.bracketHandlers.add(new Pair<Integer, IBracketHandler>(prio, handler));
    }
    
    public static void removeBracketHandler(final IBracketHandler handler) {
        Pair<Integer, IBracketHandler> prioPair = null;
        for (final Pair<Integer, IBracketHandler> pair : GlobalRegistry.bracketHandlers) {
            if (pair.getValue().equals(handler)) {
                prioPair = pair;
            }
        }
        GlobalRegistry.bracketHandlers.remove(prioPair);
    }
    
    public static void registerNativeClass(final Class<?> cls) {
        try {
            final ZenTypeNative type = new ZenTypeNative(cls);
            type.complete(GlobalRegistry.types);
            GlobalRegistry.root.put(type.getName(), new SymbolType(type), GlobalRegistry.errors);
        }
        catch (final Throwable ex) {
            ex.printStackTrace();
        }
    }
    
    public static IZenSymbol resolveBracket(final IEnvironmentGlobal environment, final List<Token> tokens) {
        for (final Pair<Integer, IBracketHandler> pair : GlobalRegistry.bracketHandlers) {
            final IZenSymbol symbol = pair.getValue().resolve(environment, tokens);
            if (symbol != null) {
                return symbol;
            }
        }
        return null;
    }
    
    public static IZenSymbol getStaticFunction(final Class<?> cls, final String name, final Class<?>... arguments) {
        final IJavaMethod method = JavaMethod.get(GlobalRegistry.types, cls, name, (Class[])arguments);
        return new SymbolJavaStaticMethod(method);
    }
    
    public static IZenSymbol getStaticField(final Class<?> cls, final String name) {
        try {
            final Field field = cls.getDeclaredField(name);
            return new SymbolJavaStaticField(cls, field, GlobalRegistry.types);
        }
        catch (final NoSuchFieldException | SecurityException ex) {
            Logger.getLogger(GlobalRegistry.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    public static IEnvironmentGlobal makeGlobalEnvironment(final Map<String, byte[]> classes) {
        return new CrTGlobalEnvironment(classes);
    }
    
    public static IEnvironmentGlobal makeGlobalEnvironment(final Map<String, byte[]> classes, final String loaderMainName) {
        return new CrTGlobalEnvironment(classes, capitalize(loaderMainName));
    }
    
    private static String capitalize(final String in) {
        if (in == null || in.length() < 1) {
            return "";
        }
        return Character.toUpperCase(in.charAt(0)) + in.substring(1);
    }
    
    public static Map<String, IZenSymbol> getGlobals() {
        return GlobalRegistry.globals;
    }
    
    public static Set<Pair<Integer, IBracketHandler>> getPrioritizedBracketHandlers() {
        return GlobalRegistry.bracketHandlers;
    }
    
    @Deprecated
    public static List<IBracketHandler> getBracketHandlers() {
        final List<IBracketHandler> handlers = new LinkedList<IBracketHandler>();
        for (final Pair<Integer, IBracketHandler> pair : getPrioritizedBracketHandlers()) {
            handlers.add(pair.getValue());
        }
        return handlers;
    }
    
    public static TypeRegistry getTypes() {
        return GlobalRegistry.types;
    }
    
    public static SymbolPackage getRoot() {
        return GlobalRegistry.root;
    }
    
    public static IZenErrorLogger getErrors() {
        return GlobalRegistry.errors;
    }
    
    public static IZenCompileEnvironment getEnvironment() {
        return GlobalRegistry.environment;
    }
    
    public static Map<String, TypeExpansion> getExpansions() {
        return GlobalRegistry.expansions;
    }
    
    static {
        globals = new HashMap<String, IZenSymbol>();
        bracketHandlers = new TreeSet<Pair<Integer, IBracketHandler>>(Comparator.comparingInt(Pair::getKey).thenComparing(o -> o.getValue().getClass().getName()));
        types = new TypeRegistry();
        root = new SymbolPackage("<root>");
        errors = new CrtStoringErrorLogger();
        environment = new CrTCompileEnvironment();
        expansions = new HashMap<String, TypeExpansion>();
        registerGlobal("print", getStaticFunction(GlobalFunctions.class, "print", String.class));
        registerGlobal("totalActions", getStaticFunction(GlobalFunctions.class, "totalActions", (Class<?>[])new Class[0]));
        registerGlobal("enableDebug", getStaticFunction(GlobalFunctions.class, "enableDebug", (Class<?>[])new Class[0]));
        registerGlobal("isNull", getStaticFunction(GlobalFunctions.class, "isNull", Object.class));
        registerGlobal("max", getStaticFunction(Math.class, "max", Integer.TYPE, Integer.TYPE));
        registerGlobal("min", getStaticFunction(Math.class, "min", Integer.TYPE, Integer.TYPE));
        registerGlobal("pow", getStaticFunction(Math.class, "pow", Double.TYPE, Double.TYPE));
    }
}
