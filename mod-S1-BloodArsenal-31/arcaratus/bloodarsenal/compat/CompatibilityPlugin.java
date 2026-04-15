// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat;

import java.util.Iterator;
import arcaratus.bloodarsenal.util.BALog;
import net.minecraftforge.fml.common.Loader;
import com.google.common.collect.Sets;
import com.google.common.base.Stopwatch;
import java.util.Set;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface CompatibilityPlugin {
    String value();
    
    public static class Gather
    {
        public static Set<ICompatibilityPlugin> gather(final ASMDataTable dataTable) {
            final Stopwatch stopwatch = Stopwatch.createStarted();
            final Set<ICompatibilityPlugin> loaders = Sets.newHashSet();
            final Set<ASMDataTable.ASMData> discoveredLoaders = dataTable.getAll(CompatibilityPlugin.class.getName());
            for (final ASMDataTable.ASMData data : discoveredLoaders) {
                try {
                    if (!Loader.isModLoaded((String)data.getAnnotationInfo().get("value"))) {
                        continue;
                    }
                    final Class<?> asmClass = Class.forName(data.getClassName());
                    if (!ICompatibilityPlugin.class.isAssignableFrom(asmClass)) {
                        BALog.DEFAULT.error("Class at {} was annotated with @CompatibilityPlugin but is not an ICompatibilityPlugin.", data.getClassName());
                    }
                    else {
                        BALog.DEBUG.info("Discovered a compatibility plugin at {}", data.getClassName());
                        loaders.add((ICompatibilityPlugin)asmClass.newInstance());
                    }
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            BALog.DEBUG.info("Discovered {} plugin(s) in {}", loaders.size(), stopwatch.stop());
            return loaders;
        }
    }
}
