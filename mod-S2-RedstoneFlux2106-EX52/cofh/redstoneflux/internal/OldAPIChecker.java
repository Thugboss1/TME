// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstoneflux.internal;

import com.google.common.collect.ImmutableSet;
import org.apache.logging.log4j.LogManager;
import java.net.URL;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Set;
import org.apache.logging.log4j.Logger;

public class OldAPIChecker
{
    private static final Logger LOGGER;
    private static final Set<String> oldAPIClasses;
    
    public static void check() {
        final boolean ignoreOldAPI = Boolean.parseBoolean(System.getProperty("cofh.rf.ignoreOldAPI", "false"));
        final boolean crashOnOldAPI = Boolean.parseBoolean(System.getProperty("cofh.rf.crashOnOldAPI", "true"));
        if (!ignoreOldAPI) {
            final Set<String> repackedAPIClasses = new HashSet<String>();
            for (final String clazz : OldAPIChecker.oldAPIClasses) {
                if (classExists(clazz)) {
                    repackedAPIClasses.add(clazz);
                }
            }
            if (!repackedAPIClasses.isEmpty()) {
                final StringBuilder builder = new StringBuilder();
                builder.append("\nRedstoneFlux has detected that the following OLD API classes from CoFHLib are being repacked!\n");
                for (final String clazz2 : repackedAPIClasses) {
                    builder.append("    ").append(clazz2);
                    builder.append(", loaded from: ").append(getLoadPath(clazz2));
                    builder.append("\n");
                }
                builder.append("\n");
                if (crashOnOldAPI) {
                    builder.append("To prevent this crash, add \"-Dcofh.rf.crashOnOldAPI=false\" to your command line arguments.");
                    builder.append("\n");
                }
                if (crashOnOldAPI) {
                    throw new RuntimeException(builder.toString());
                }
                OldAPIChecker.LOGGER.fatal(builder.toString());
            }
        }
    }
    
    private static boolean classExists(final String className) {
        try {
            Class.forName(className);
        }
        catch (final Exception e) {
            return false;
        }
        return true;
    }
    
    public static String getLoadPath(final String clazz) {
        String loadPath = "<unknown>";
        try {
            final Class c = Class.forName(clazz);
            ClassLoader loader = c.getClassLoader();
            if (loader == null) {
                for (loader = ClassLoader.getSystemClassLoader(); loader != null && loader.getParent() != null; loader = loader.getParent()) {}
            }
            if (loader != null) {
                final String name = c.getCanonicalName();
                final URL resource = loader.getResource(name.replace(".", "/") + ".class");
                if (resource != null) {
                    loadPath = resource.toString();
                    final int lastBang = loadPath.lastIndexOf("!");
                    loadPath = loadPath.substring(0, lastBang);
                    final int lastSlash = loadPath.lastIndexOf("/");
                    loadPath = loadPath.substring(lastSlash + 1);
                }
            }
        }
        catch (final Throwable t) {}
        return loadPath;
    }
    
    static {
        LOGGER = LogManager.getLogger("Redstone Flux");
        final ImmutableSet.Builder<String> builder = (ImmutableSet.Builder<String>)ImmutableSet.builder();
        builder.add((Object)"cofh.api.energy.EnergyStorage");
        builder.add((Object)"cofh.api.energy.IEnergyConnection");
        builder.add((Object)"cofh.api.energy.IEnergyContainerItem");
        builder.add((Object)"cofh.api.energy.IEnergyHandler");
        builder.add((Object)"cofh.api.energy.IEnergyProvider");
        builder.add((Object)"cofh.api.energy.IEnergyReceiver");
        builder.add((Object)"cofh.api.energy.IEnergyStorage");
        builder.add((Object)"cofh.api.energy.IEnergyTransport");
        builder.add((Object)"cofh.api.energy.ItemEnergyContainer");
        builder.add((Object)"cofh.api.energy.TileEnergyHandler");
        oldAPIClasses = (Set)builder.build();
    }
}
