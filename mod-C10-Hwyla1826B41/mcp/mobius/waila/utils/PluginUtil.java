// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.utils;

import javax.annotation.Nullable;
import org.apache.commons.lang3.reflect.MethodUtils;
import mcp.mobius.waila.api.IWailaRegistrar;
import java.lang.reflect.Method;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import java.util.Iterator;
import com.google.common.base.Stopwatch;
import net.minecraftforge.fml.common.Loader;
import com.google.common.base.Strings;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import mcp.mobius.waila.Waila;
import mcp.mobius.waila.api.IWailaPlugin;
import java.util.Map;

public class PluginUtil
{
    public static void gatherAnnotatedPlugins(final Map<Class<?>, IWailaPlugin> plugins) {
        for (final ASMDataTable.ASMData data : Waila.plugins) {
            try {
                String requiredMod = data.getAnnotationInfo().get("value");
                if (Strings.isNullOrEmpty(requiredMod)) {
                    requiredMod = "anything";
                }
                Waila.LOGGER.debug("Attempting to discover plugin for {} from {}", (Object)requiredMod, (Object)data.getClassName());
                if (Loader.isModLoaded(requiredMod) || requiredMod.equalsIgnoreCase("anything")) {
                    final Stopwatch stopwatch = Stopwatch.createStarted();
                    final Class<?> asmClass = Class.forName(data.getClassName());
                    if (IWailaPlugin.class.isAssignableFrom(asmClass)) {
                        plugins.put(asmClass, (IWailaPlugin)asmClass.newInstance());
                        Waila.LOGGER.debug("Successfully discovered plugin for {} from {} in {}", (Object)requiredMod, (Object)data.getClassName(), (Object)stopwatch.stop());
                    }
                    else {
                        Waila.LOGGER.error("{} attempted to register a plugin for {} that did not implement IWailaPlugin", (Object)data.getClassName(), (Object)requiredMod);
                    }
                }
                else {
                    Waila.LOGGER.error("{} is not loaded. Passing over plugin.", (Object)requiredMod);
                }
            }
            catch (final Exception e) {
                Waila.LOGGER.error("Error discovering plugin for class {}: {}", (Object)data.getClassName(), (Object)e.getMessage());
            }
        }
    }
    
    public static void gatherIMCPlugins(final Map<Class<?>, IWailaPlugin> plugins) {
        for (final Map.Entry<String, String> entry : ModuleRegistrar.instance().IMCRequests.entrySet()) {
            final Method callback = getCallbackMethod(entry.getKey(), entry.getValue());
            if (callback == null) {
                continue;
            }
            plugins.put(callback.getDeclaringClass(), registrar -> {
                try {
                    callback.invoke(null, ModuleRegistrar.instance());
                }
                catch (final Exception e) {
                    Waila.LOGGER.error("Error registering wrapped plugin from {} at {}", entry.getValue(), entry.getKey());
                }
            });
        }
    }
    
    @Nullable
    private static Method getCallbackMethod(final String method, final String modname) {
        final String[] splitName = method.split("\\.");
        final String methodName = splitName[splitName.length - 1];
        final String className = method.substring(0, method.length() - methodName.length() - 1);
        Waila.LOGGER.debug("Attempting to wrap reflected plugin at {}.{}", (Object)className, (Object)methodName);
        try {
            final Class reflectClass = Class.forName(className);
            final Method reflectMethod = MethodUtils.getAccessibleMethod(reflectClass, methodName, new Class[] { IWailaRegistrar.class });
            if (reflectMethod == null) {
                throw new NullPointerException("Could not find method.");
            }
            Waila.LOGGER.debug("Successfully wrapped plugin for {} at {}", (Object)modname, (Object)method);
            return reflectMethod;
        }
        catch (final Exception e) {
            Waila.LOGGER.warn("Error wrapping plugin at {}: {}: {}", (Object)method, (Object)e.getClass().getSimpleName(), (Object)e.getMessage());
            return null;
        }
    }
}
