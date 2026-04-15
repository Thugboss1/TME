// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import java.util.Iterator;
import java.util.Set;
import mezz.jei.util.Log;
import java.util.ArrayList;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;
import java.util.List;
import net.minecraftforge.fml.common.discovery.ASMDataTable;

public final class AnnotatedInstanceUtil
{
    private AnnotatedInstanceUtil() {
    }
    
    public static List<IModPlugin> getModPlugins(final ASMDataTable asmDataTable) {
        return getInstances(asmDataTable, JEIPlugin.class, IModPlugin.class);
    }
    
    private static <T> List<T> getInstances(final ASMDataTable asmDataTable, final Class annotationClass, final Class<T> instanceClass) {
        final String annotationClassName = annotationClass.getCanonicalName();
        final Set<ASMDataTable.ASMData> asmDatas = asmDataTable.getAll(annotationClassName);
        final List<T> instances = new ArrayList<T>();
        for (final ASMDataTable.ASMData asmData : asmDatas) {
            try {
                final Class<?> asmClass = Class.forName(asmData.getClassName());
                final Class<? extends T> asmInstanceClass = asmClass.asSubclass(instanceClass);
                final T instance = (T)asmInstanceClass.newInstance();
                instances.add(instance);
            }
            catch (final ClassNotFoundException | InstantiationException | IllegalAccessException | LinkageError e) {
                Log.get().error("Failed to load: {}", (Object)asmData.getClassName(), (Object)e);
            }
        }
        return instances;
    }
}
