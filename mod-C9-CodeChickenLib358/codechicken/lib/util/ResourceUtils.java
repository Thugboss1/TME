// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import java.io.File;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.util.ResourceLocation;

public class ResourceUtils
{
    public static InputStream getResourceAsStream(final ResourceLocation resource) throws IOException {
        return getResource(resource).func_110527_b();
    }
    
    public static IReloadableResourceManager getResourceManager() {
        return (IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L();
    }
    
    public static IResource getResource(final String location) throws IOException {
        return getResource(new ResourceLocation(location));
    }
    
    public static IResource getResource(final ResourceLocation location) throws IOException {
        return getResourceManager().func_110536_a(location);
    }
    
    public static void registerReloadListener(final IResourceManagerReloadListener reloadListener) {
        getResourceManager().func_110542_a(reloadListener);
    }
    
    @Deprecated
    public static void tryCreateFile(final File file) {
        if (!file.getParentFile().exists()) {
            tryCreateDirectory(file.getParentFile());
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    throw new Exception("createNewFile returned false.");
                }
            }
            catch (final Exception e) {
                throw new RuntimeException("Unable to create file: " + file.getAbsolutePath(), e);
            }
        }
    }
    
    public static File ensureExists(final File file) {
        if (!file.exists()) {
            try {
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                file.createNewFile();
            }
            catch (final IOException e) {
                throw new RuntimeException("Error whilst creating file!", e);
            }
        }
        return file;
    }
    
    @Deprecated
    public static void tryCreateDirectory(final File dir) {
        if (!dir.exists()) {
            try {
                if (!dir.mkdirs()) {
                    throw new Exception("mkdirs returned false.");
                }
            }
            catch (final Exception e) {
                throw new RuntimeException("Unable to create directory: " + dir.getAbsolutePath(), e);
            }
        }
    }
}
