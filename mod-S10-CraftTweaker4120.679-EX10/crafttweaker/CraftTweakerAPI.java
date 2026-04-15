// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker;

import crafttweaker.runtime.CrTTweaker;
import java.util.Arrays;
import java.lang.reflect.Field;
import stanhebben.zenscript.symbols.SymbolJavaStaticField;
import stanhebben.zenscript.symbols.SymbolJavaStaticGetter;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.symbols.SymbolJavaStaticMethod;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.annotation.Annotation;
import crafttweaker.annotations.OnRegister;
import java.lang.reflect.Modifier;
import java.util.logging.Level;
import java.util.logging.Logger;
import crafttweaker.zenscript.IBracketHandler;
import crafttweaker.annotations.BracketHandler;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.zenscript.GlobalRegistry;
import stanhebben.zenscript.annotations.ZenExpansion;
import crafttweaker.runtime.ILogger;
import crafttweaker.util.SuppressErrorFlag;
import crafttweaker.api.recipes.IBrewingManager;
import crafttweaker.api.item.IItemUtils;
import crafttweaker.api.vanilla.IVanilla;
import crafttweaker.api.formatting.IFormatter;
import crafttweaker.api.mods.ILoadedMods;
import crafttweaker.api.game.IGame;
import crafttweaker.api.client.IClient;
import crafttweaker.api.server.IServer;
import crafttweaker.api.recipes.IFurnaceManager;
import crafttweaker.api.recipes.IRecipeManager;
import crafttweaker.api.oredict.IOreDict;
import crafttweaker.api.event.IEventManager;
import crafttweaker.runtime.ITweaker;

public class CraftTweakerAPI
{
    public static final ITweaker tweaker;
    public static final IEventManager events;
    public static IOreDict oreDict;
    public static IRecipeManager recipes;
    public static IFurnaceManager furnace;
    public static IServer server;
    public static IClient client;
    public static IGame game;
    public static ILoadedMods loadedMods;
    public static IFormatter format;
    public static IVanilla vanilla;
    public static IItemUtils itemUtils;
    public static IBrewingManager brewingManager;
    private static SuppressErrorFlag suppressErrorFlag;
    public static boolean ENABLE_SEARCH_TREE_RECALCULATION;
    public static boolean profile;
    
    private CraftTweakerAPI() {
    }
    
    public static ILogger getLogger() {
        return CrafttweakerImplementationAPI.logger;
    }
    
    public static void apply(final IAction action) {
        long time = 0L;
        if (CraftTweakerAPI.profile) {
            time = System.nanoTime();
        }
        CraftTweakerAPI.tweaker.apply(action);
        if (CraftTweakerAPI.profile) {
            logInfo("Took " + (System.nanoTime() - time) / 1000000.0 + " ms");
        }
    }
    
    public static void logCommand(final String message) {
        getLogger().logCommand(message);
    }
    
    public static void logInfo(final String message) {
        getLogger().logInfo(message);
    }
    
    public static void logWarning(final String message) {
        getLogger().logWarning(message);
    }
    
    public static void logError(final String message) {
        getLogger().logError(message);
    }
    
    public static void logError(final String message, final Throwable exception) {
        getLogger().logError(message, exception);
    }
    
    public static void logDefault(final String message) {
        getLogger().logDefault(message);
    }
    
    public static void setSuppressErrorFlag(final SuppressErrorFlag flag) {
        if (CraftTweakerAPI.suppressErrorFlag.isForced()) {
            return;
        }
        CraftTweakerAPI.suppressErrorFlag = flag;
    }
    
    public static boolean isSuppressingErrors() {
        return CraftTweakerAPI.suppressErrorFlag.isSuppressingErrors();
    }
    
    public static boolean isSuppressingWarnings() {
        return CraftTweakerAPI.suppressErrorFlag.isSuppressingWarnings();
    }
    
    public static void registerClass(final Class<?> annotatedClass) {
        boolean registered = false;
        for (final Annotation annotation : annotatedClass.getAnnotations()) {
            if (annotation instanceof ZenExpansion) {
                GlobalRegistry.registerExpansion(annotatedClass);
                registered = true;
            }
            if (annotation instanceof ZenClass) {
                GlobalRegistry.registerNativeClass(annotatedClass);
                registered = true;
            }
            if (annotation instanceof BracketHandler && IBracketHandler.class.isAssignableFrom(annotatedClass)) {
                try {
                    final IBracketHandler bracketHandler = (IBracketHandler)annotatedClass.newInstance();
                    registerBracketHandler(bracketHandler);
                }
                catch (final InstantiationException | IllegalAccessException ex) {
                    Logger.getLogger(CraftTweakerAPI.class.getName()).log(Level.SEVERE, null, ex);
                }
                registered = true;
            }
        }
        if (registered) {
            for (final Method method : annotatedClass.getDeclaredMethods()) {
                if (Modifier.isStatic(method.getModifiers())) {
                    if (Modifier.isPublic(method.getModifiers())) {
                        if (method.isAnnotationPresent(OnRegister.class)) {
                            try {
                                method.invoke(null, new Object[0]);
                            }
                            catch (final IllegalAccessException | InvocationTargetException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static void registerGlobalSymbol(final String name, final IZenSymbol symbol) {
        GlobalRegistry.registerGlobal(name, symbol);
    }
    
    public static void registerBracketHandler(final IBracketHandler handler) {
        GlobalRegistry.registerBracketHandler(handler);
    }
    
    public static IZenSymbol getJavaStaticMethodSymbol(final Class<?> cls, final String name, final Class<?>... arguments) {
        final IJavaMethod method = JavaMethod.get(GlobalRegistry.getTypes(), cls, name, (Class[])arguments);
        return new SymbolJavaStaticMethod(method);
    }
    
    public static IZenSymbol getJavaStaticGetterSymbol(final Class<? extends CraftTweakerAPI> cls, final String name) {
        final IJavaMethod method = JavaMethod.get(GlobalRegistry.getTypes(), cls, name, new Class[0]);
        return new SymbolJavaStaticGetter(method);
    }
    
    public static IZenSymbol getJavaStaticFieldSymbol(final Class<?> cls, final String name) {
        try {
            final Field field = cls.getField(name);
            return new SymbolJavaStaticField(cls, field, GlobalRegistry.getTypes());
        }
        catch (final NoSuchFieldException | SecurityException ex) {
            return null;
        }
    }
    
    public static IJavaMethod getJavaMethod(final Class<? extends IBracketHandler> cls, final String name, final Class<?>... arguments) {
        return JavaMethod.get(GlobalRegistry.getTypes(), cls, name, (Class[])arguments);
    }
    
    public static String getScriptFileAndLine() {
        return Arrays.stream(Thread.currentThread().getStackTrace()).filter(s -> s != null && s.getFileName() != null && s.getFileName().endsWith(".zs")).findFirst().map(s -> s.getFileName() + ":" + s.getLineNumber()).orElse("<?>");
    }
    
    static {
        tweaker = new CrTTweaker();
        events = CrafttweakerImplementationAPI.events;
        CraftTweakerAPI.oreDict = null;
        CraftTweakerAPI.recipes = null;
        CraftTweakerAPI.furnace = null;
        CraftTweakerAPI.server = null;
        CraftTweakerAPI.client = null;
        CraftTweakerAPI.game = null;
        CraftTweakerAPI.loadedMods = null;
        CraftTweakerAPI.format = null;
        CraftTweakerAPI.vanilla = null;
        CraftTweakerAPI.itemUtils = null;
        CraftTweakerAPI.brewingManager = null;
        CraftTweakerAPI.suppressErrorFlag = SuppressErrorFlag.DEFAULT;
        CraftTweakerAPI.ENABLE_SEARCH_TREE_RECALCULATION = true;
        CraftTweakerAPI.profile = false;
        registerGlobalSymbol("logger", getJavaStaticGetterSymbol(CraftTweakerAPI.class, "getLogger"));
        registerGlobalSymbol("recipes", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "recipes"));
        registerGlobalSymbol("furnace", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "furnace"));
        registerGlobalSymbol("oreDict", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "oreDict"));
        registerGlobalSymbol("events", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "events"));
        registerGlobalSymbol("server", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "server"));
        registerGlobalSymbol("client", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "client"));
        registerGlobalSymbol("game", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "game"));
        registerGlobalSymbol("loadedMods", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "loadedMods"));
        registerGlobalSymbol("format", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "format"));
        registerGlobalSymbol("vanilla", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "vanilla"));
        registerGlobalSymbol("itemUtils", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "itemUtils"));
        registerGlobalSymbol("brewing", getJavaStaticFieldSymbol(CraftTweakerAPI.class, "brewingManager"));
    }
}
