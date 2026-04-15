// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.core.util;

import java.net.URI;
import java.util.Iterator;
import java.net.URISyntaxException;
import net.minecraftforge.fml.common.LoaderException;
import net.minecraftforge.fml.common.FMLLog;
import java.net.URL;
import net.minecraft.launchwrapper.LaunchClassLoader;
import java.util.jar.Manifest;
import java.util.List;
import java.io.IOException;
import java.util.Collection;
import java.util.jar.JarFile;
import com.bloodnbonesgaming.bnbgamingcore.core.BNBGamingCorePlugin;
import net.minecraftforge.fml.relauncher.FileListHelper;
import com.google.common.collect.ObjectArrays;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.io.File;
import java.util.jar.Attributes;

public class ModuleDisableHandler
{
    private static final Attributes.Name requiresEventAttribute;
    
    public static void init(final File mcLocation) {
        final List<String> modulesToEnable = new ArrayList<String>();
        final File modDir = new File(mcLocation, "mods");
        final FilenameFilter jarFilter = new FilenameFilter() {
            @Override
            public boolean accept(final File dir, final String name) {
                return name.endsWith(".jar");
            }
        };
        File[] modList = modDir.listFiles(jarFilter);
        final File[] parentSources = getParentSources();
        final List<File> parentSourcesList = new ArrayList<File>();
        for (int i = 0; i < parentSources.length; ++i) {
            if (parentSources[i].getName().endsWith(".jar")) {
                parentSourcesList.add(parentSources[i]);
            }
        }
        modList = (File[])ObjectArrays.concat((Object[])modList, (Object[])parentSourcesList.toArray(new File[0]), (Class)File.class);
        final File versionedModDir = new File(modDir, "1.12.2");
        if (versionedModDir.isDirectory()) {
            final File[] versionedCoreMods = versionedModDir.listFiles(jarFilter);
            modList = (File[])ObjectArrays.concat((Object[])modList, (Object[])versionedCoreMods, (Class)File.class);
        }
        modList = FileListHelper.sortFileList(modList);
        BNBGamingCorePlugin.log.debug("Found " + modList.length + " mods.");
        for (final File mod : modList) {
            try (final JarFile modJar = new JarFile(mod)) {
                if (modJar != null) {
                    final Manifest manifest = modJar.getManifest();
                    if (manifest != null) {
                        final Attributes attributes = manifest.getMainAttributes();
                        if (attributes.containsKey(ModuleDisableHandler.requiresEventAttribute)) {
                            BNBGamingCorePlugin.log.debug("Found mod with correct manifest attribute. " + modJar.getName());
                            final String string = attributes.getValue(ModuleDisableHandler.requiresEventAttribute);
                            BNBGamingCorePlugin.log.debug("Attribute string: " + string);
                            final String[] events = string.split(",");
                            for (int j = 0; j < events.length; ++j) {
                                final List<String> modules = BNBCoreEvents.getModulesToEnable(events[j]);
                                if (modules != null) {
                                    modulesToEnable.addAll(modules);
                                }
                            }
                        }
                    }
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        BNBGamingClassTransformer.disableAllTransformerModulesExcept(modulesToEnable);
    }
    
    public static File[] getParentSources() {
        try {
            final LaunchClassLoader loader = (LaunchClassLoader)ModuleDisableHandler.class.getClassLoader();
            final List<File> files = new ArrayList<File>();
            for (final URL url : loader.getSources()) {
                final URI uri = url.toURI();
                if (uri.getScheme().equals("file")) {
                    files.add(new File(uri));
                }
            }
            return files.toArray(new File[0]);
        }
        catch (final URISyntaxException e) {
            FMLLog.log.error("Unable to process our input to locate the minecraft code", (Throwable)e);
            throw new LoaderException((Throwable)e);
        }
    }
    
    static {
        requiresEventAttribute = new Attributes.Name("RequiresBNBCoreEvent");
    }
}
