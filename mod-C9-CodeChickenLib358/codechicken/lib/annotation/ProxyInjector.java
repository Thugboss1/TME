// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.annotation;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.discovery.asm.ModAnnotation;
import java.util.Map;
import java.lang.reflect.Method;
import codechicken.lib.reflect.ReflectionManager;
import java.lang.reflect.Field;
import java.util.Iterator;
import net.minecraftforge.fml.common.ModClassLoader;
import net.minecraftforge.fml.relauncher.Side;
import com.google.common.base.Throwables;
import net.minecraftforge.fml.common.Loader;
import java.util.Set;
import com.google.common.collect.Sets;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.FMLLaunchHandler;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import org.apache.logging.log4j.Logger;

public class ProxyInjector
{
    private static Logger logger;
    
    public static void runInjector(final ASMDataTable table) {
        final Side loadSide = FMLLaunchHandler.side();
        final Set<ASMDataTable.ASMData> targets = table.getAll(FunctionProxy.class.getName());
        final Set<ASMDataTable.ASMData> sidedClasses = table.getAll(SideOnly.class.getName());
        final Set<ASMDataTable.ASMData> filteredTargets = Sets.filter((Set)targets, input -> {
            for (final ASMDataTable.ASMData data : sidedClasses) {
                if (data.getClassName().equals(input.getClassName()) && (data.getObjectName().equalsIgnoreCase(input.getClassName()) || data.getObjectName().equalsIgnoreCase(input.getObjectName()))) {
                    for (final Map.Entry<String, Object> entry : data.getAnnotationInfo().entrySet()) {
                        if (entry.getKey().equals("value") && entry.getValue() instanceof ModAnnotation.EnumHolder) {
                            final ModAnnotation.EnumHolder holder = entry.getValue();
                            if (!loadSide.toString().equalsIgnoreCase(holder.getValue())) {
                                return false;
                            }
                            continue;
                        }
                    }
                }
            }
            return true;
        });
        final ModClassLoader classLoader = Loader.instance().getModClassLoader();
        for (final ASMDataTable.ASMData data : filteredTargets) {
            try {
                final Class<?> proxyTarget = Class.forName(data.getClassName(), true, (ClassLoader)classLoader);
                final Field target = proxyTarget.getDeclaredField(data.getObjectName());
                if (target == null) {
                    throw new RuntimeException(String.format("Attempted to load proxy into field %s.%s but field does not exist..", data.getClassName(), data.getObjectName()));
                }
                target.setAccessible(true);
                final FunctionProxy annotation = target.getAnnotation(FunctionProxy.class);
                final String targetClass = getInjectClass(annotation.injectClassCallback(), data, (ClassLoader)classLoader);
                final Object proxyInstance = Class.forName(targetClass, true, (ClassLoader)classLoader).newInstance();
                if (!target.getType().isAssignableFrom(proxyInstance.getClass())) {
                    throw new RuntimeException(String.format("Attempted to load incompatible class type to proxy field!, Field Type: %s, Inject Type %s, Field %s.%s", target.getType().getName(), targetClass, data.getClassName(), data.getObjectName()));
                }
                target.set(null, proxyInstance);
                ProxyInjector.logger.debug("Successfully injected proxy to field %s.%s", (Object)data.getClassName(), (Object)data.getObjectName());
            }
            catch (final Exception e) {
                ProxyInjector.logger.fatal("Fatal Exception thrown whilst loading proxy for class %s.%s", (Object)e, (Object)data.getClassName(), (Object)data.getObjectName());
                Throwables.propagate((Throwable)e);
            }
        }
    }
    
    private static String getInjectClass(final String test, final ASMDataTable.ASMData data, final ClassLoader classLoader) throws Exception {
        String className;
        String methodName;
        if (!test.equals("")) {
            final int index = test.lastIndexOf(46);
            className = test.substring(0, index);
            methodName = test.substring(index + 1);
        }
        else {
            className = data.getClassName();
            methodName = "proxyCallback";
        }
        final Class<?> clazz = Class.forName(className, true, classLoader);
        for (final Method method : clazz.getMethods()) {
            if (method.getName().equals(methodName) && method.getReturnType().equals(String.class) && ReflectionManager.isStatic(method)) {
                method.setAccessible(true);
                return (String)method.invoke(null, new Object[0]);
            }
        }
        throw new RuntimeException(String.format("Unable to find static method with string return type! Method: %s.%s", className, methodName));
    }
    
    static {
        ProxyInjector.logger = LogManager.getLogger("CodeChickenLib Proxy Injection");
    }
}
