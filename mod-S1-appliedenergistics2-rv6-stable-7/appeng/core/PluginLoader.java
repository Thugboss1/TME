// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import appeng.api.AEInjectable;
import java.util.HashSet;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.Set;
import appeng.api.AEPlugin;
import java.util.Map;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.Collection;

class PluginLoader
{
    public void loadPlugins(final Collection<Object> injectables, final ASMDataTable asmDataTable) {
        final Map<Class<?>, Object> injectableMap = mapInjectables(injectables);
        findAndInstantiatePlugins(asmDataTable, injectableMap);
    }
    
    private static void findAndInstantiatePlugins(final ASMDataTable dataTable, final Map<Class<?>, Object> injectableMap) {
        final Set<ASMDataTable.ASMData> allAnnotated = dataTable.getAll(AEPlugin.class.getCanonicalName());
        for (final ASMDataTable.ASMData candidate : allAnnotated) {
            Class<?> aClass;
            try {
                aClass = Class.forName(candidate.getClassName());
            }
            catch (final ClassNotFoundException e) {
                AELog.error(e, "Couldn't find annotated AE plugin class " + candidate.getClassName());
                throw new RuntimeException("Couldn't find annotated AE plugin class " + candidate.getClassName(), e);
            }
            try {
                final Object plugin = instantiatePlugin(aClass, injectableMap);
                AELog.info("Loaded AE2 Plugin {}", plugin.getClass());
            }
            catch (final Exception e2) {
                AELog.error(e2, "Unable to instantiate AE plugin " + candidate.getClassName());
                throw new RuntimeException("Unable to instantiate AE plugin " + candidate.getClassName(), e2);
            }
        }
    }
    
    private static Object instantiatePlugin(final Class<?> aClass, final Map<Class<?>, Object> injectableMap) throws Exception {
        final Constructor<?>[] constructors = aClass.getDeclaredConstructors();
        if (constructors.length == 0) {
            return aClass.newInstance();
        }
        if (constructors.length != 1) {
            throw new IllegalArgumentException("Expected a single constructor, but found: " + constructors.length);
        }
        final Constructor<?> constructor = constructors[0];
        constructor.setAccessible(true);
        final Object[] args = findInjectables(constructor, injectableMap);
        return constructor.newInstance(args);
    }
    
    private static Object[] findInjectables(final Constructor<?> constructor, final Map<Class<?>, Object> injectableMap) {
        final Class<?>[] types = constructor.getParameterTypes();
        final Object[] args = new Object[types.length];
        for (int i = 0; i < types.length; ++i) {
            args[i] = injectableMap.get(types[i]);
            if (args[i] == null) {
                throw new IllegalArgumentException("Constructor has parameter of type " + types[i] + " which is not an injectable type. Please see the documentation for @AEPlugin.");
            }
        }
        return args;
    }
    
    private static Map<Class<?>, Object> mapInjectables(final Collection<Object> injectables) {
        final ImmutableMap.Builder<Class<?>, Object> builder = (ImmutableMap.Builder<Class<?>, Object>)ImmutableMap.builder();
        for (final Object injectable : injectables) {
            final Set<Class<?>> injectableIfs = getInjectableInterfaces(injectable.getClass());
            for (final Class<?> injectableIf : injectableIfs) {
                builder.put((Object)injectableIf, injectable);
            }
        }
        return (Map<Class<?>, Object>)builder.build();
    }
    
    private static Set<Class<?>> getInjectableInterfaces(final Class<?> aClass) {
        final Set<Class<?>> hierarchy = new HashSet<Class<?>>();
        getFullHierarchy(aClass, hierarchy);
        return hierarchy.stream().filter(c -> c.getAnnotation(AEInjectable.class) != null).collect((Collector<? super Object, ?, Set<Class<?>>>)Collectors.toSet());
    }
    
    private static void getFullHierarchy(final Class<?> aClass, final Set<Class<?>> classes) {
        classes.add(aClass);
        for (final Class<?> anIf : aClass.getInterfaces()) {
            getFullHierarchy(anIf, classes);
        }
        if (aClass.getSuperclass() != null) {
            getFullHierarchy(aClass.getSuperclass(), classes);
        }
    }
}
