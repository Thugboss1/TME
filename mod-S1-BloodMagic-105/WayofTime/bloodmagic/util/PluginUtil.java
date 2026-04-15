// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import WayofTime.bloodmagic.api.IBloodMagicRecipeRegistrar;
import java.util.function.Consumer;
import net.minecraftforge.common.util.EnumHelper;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import java.lang.reflect.Modifier;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.api.IBloodMagicAPI;
import java.lang.reflect.Field;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Set;
import WayofTime.bloodmagic.api.impl.BloodMagicCorePlugin;
import com.google.common.collect.Lists;
import com.google.common.base.Stopwatch;
import WayofTime.bloodmagic.api.BloodMagicPlugin;
import WayofTime.bloodmagic.api.IBloodMagicPlugin;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraftforge.fml.common.discovery.ASMDataTable;

public class PluginUtil
{
    @Nonnull
    public static List<Pair<IBloodMagicPlugin, BloodMagicPlugin>> gatherPlugins(final ASMDataTable dataTable) {
        final Stopwatch stopwatch = Stopwatch.createStarted();
        final List<Pair<IBloodMagicPlugin, BloodMagicPlugin>> discoveredAnnotations = Lists.newArrayList();
        final Set<ASMDataTable.ASMData> discoveredPlugins = dataTable.getAll(BloodMagicPlugin.class.getName());
        for (final ASMDataTable.ASMData data : discoveredPlugins) {
            try {
                final Class<?> asmClass = Class.forName(data.getClassName());
                final Class<? extends IBloodMagicPlugin> pluginClass = asmClass.asSubclass(IBloodMagicPlugin.class);
                final IBloodMagicPlugin instance = (IBloodMagicPlugin)pluginClass.newInstance();
                BMLog.API.info("Discovered plugin at {}", data.getClassName());
                discoveredAnnotations.add((Pair<IBloodMagicPlugin, BloodMagicPlugin>)Pair.of((Object)instance, (Object)pluginClass.getAnnotation(BloodMagicPlugin.class)));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        discoveredAnnotations.sort((o1, o2) -> {
            if (o1.getLeft().getClass() == BloodMagicCorePlugin.class) {
                return -1;
            }
            else {
                return o1.getClass().getCanonicalName().compareToIgnoreCase(o2.getClass().getCanonicalName());
            }
        });
        BMLog.API.info("Discovered {} potential plugin(s) in {}", discoveredAnnotations.size(), stopwatch.stop());
        return discoveredAnnotations;
    }
    
    @Nonnull
    public static List<Field> gatherInjections(final ASMDataTable dataTable) {
        final Stopwatch stopwatch = Stopwatch.createStarted();
        final List<Field> injectees = Lists.newArrayList();
        final Set<ASMDataTable.ASMData> discoveredInjectees = dataTable.getAll(BloodMagicPlugin.Inject.class.getName());
        for (final ASMDataTable.ASMData data : discoveredInjectees) {
            try {
                final Class<?> asmClass = Class.forName(data.getClassName());
                final Field toInject = asmClass.getDeclaredField(data.getObjectName());
                if (toInject.getType() != IBloodMagicAPI.class) {
                    BMLog.API.error("Mod requested API injection on field {}.{} which is an invalid type.", data.getClassName(), data.getObjectName());
                }
                else {
                    BMLog.API.info("Discovered injection request at {}.{}", data.getClassName(), data.getObjectName());
                    injectees.add(toInject);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        BMLog.API.info("Discovered {} potential API injection(s) in {}", injectees.size(), stopwatch.stop());
        return injectees;
    }
    
    public static void handlePluginStep(final RegistrationStep step) {
        final Stopwatch total = Stopwatch.createStarted();
        int errors = 0;
        for (final Pair<IBloodMagicPlugin, BloodMagicPlugin> plugin : BloodMagic.PLUGINS) {
            final Stopwatch per = Stopwatch.createStarted();
            try {
                step.getConsumer().accept(plugin);
            }
            catch (final Exception e) {
                ++errors;
                BMLog.DEFAULT.error("Error handling plugin step {} at {}: {}: {}", step, plugin.getLeft().getClass(), e.getClass().getSimpleName(), e.getMessage());
            }
            BMLog.API.info("Handled plugin step {} at {} in {}", step, plugin.getLeft().getClass(), per.stop());
        }
        BMLog.API.info("Handled {} plugin(s) at step {} with {} errors in {}", BloodMagic.PLUGINS.size() - errors, step, errors, total.stop());
    }
    
    public static void injectAPIInstances(final List<Field> injectees) {
        final Stopwatch total = Stopwatch.createStarted();
        int errors = 0;
        for (final Field injectee : injectees) {
            final Stopwatch per = Stopwatch.createStarted();
            if (!Modifier.isStatic(injectee.getModifiers())) {
                continue;
            }
            try {
                EnumHelper.setFailsafeFieldValue(injectee, (Object)null, (Object)BloodMagicAPI.INSTANCE);
            }
            catch (final Exception e) {
                ++errors;
                BMLog.DEFAULT.error("Error injecting API instance at {}.{}", injectee.getDeclaringClass().getCanonicalName(), injectee.getName());
            }
            BMLog.API.info("Injected API instance at {}.{} in {}", injectee.getDeclaringClass().getCanonicalName(), injectee.getName(), per.stop());
        }
        BMLog.API.info("Injected API {} times with {} errors in {}", injectees.size() - errors, errors, total.stop());
    }
    
    public enum RegistrationStep
    {
        PLUGIN_REGISTER(p -> ((IBloodMagicPlugin)p.getLeft()).register(BloodMagicAPI.INSTANCE)), 
        RECIPE_REGISTER(p -> ((IBloodMagicPlugin)p.getLeft()).registerRecipes(BloodMagicAPI.INSTANCE.getRecipeRegistrar()));
        
        private final Consumer<Pair<IBloodMagicPlugin, BloodMagicPlugin>> consumer;
        
        private RegistrationStep(final Consumer<Pair<IBloodMagicPlugin, BloodMagicPlugin>> consumer) {
            this.consumer = consumer;
        }
        
        @Nonnull
        public Consumer<Pair<IBloodMagicPlugin, BloodMagicPlugin>> getConsumer() {
            return this.consumer;
        }
    }
}
