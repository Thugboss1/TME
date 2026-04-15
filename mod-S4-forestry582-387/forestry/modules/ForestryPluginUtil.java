// 
// Decompiled by Procyon v0.6.0
// 

package forestry.modules;

import forestry.core.utils.Log;
import java.util.Set;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.translation.I18n;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import forestry.api.modules.ForestryModule;
import forestry.api.modules.IForestryModule;
import java.util.List;
import java.util.Map;
import net.minecraftforge.fml.common.discovery.ASMDataTable;

public class ForestryPluginUtil
{
    private ForestryPluginUtil() {
    }
    
    public static Map<String, List<IForestryModule>> getForestryModules(final ASMDataTable asmDataTable) {
        final List<IForestryModule> instances = getInstances(asmDataTable, ForestryModule.class, IForestryModule.class);
        final Map<String, List<IForestryModule>> modules = new LinkedHashMap<String, List<IForestryModule>>();
        for (final IForestryModule module : instances) {
            final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
            modules.computeIfAbsent(info.containerID(), k -> new ArrayList()).add(module);
        }
        return modules;
    }
    
    public static String getComment(final IForestryModule module) {
        final ForestryModule info = module.getClass().getAnnotation(ForestryModule.class);
        String comment = I18n.func_74838_a(info.unlocalizedDescription());
        final Set<ResourceLocation> dependencies = module.getDependencyUids();
        if (!dependencies.isEmpty()) {
            final Iterator<ResourceLocation> iDependencies = dependencies.iterator();
            final StringBuilder builder = new StringBuilder(comment);
            builder.append("\n");
            builder.append("Dependencies: [ ");
            builder.append(iDependencies.next());
            while (iDependencies.hasNext()) {
                final ResourceLocation uid = iDependencies.next();
                builder.append(", ").append(uid.toString());
            }
            builder.append(" ]");
            comment = builder.toString();
        }
        return comment;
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
            catch (final ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                Log.error("Failed to load: {}", asmData.getClassName(), e);
            }
        }
        return instances;
    }
}
