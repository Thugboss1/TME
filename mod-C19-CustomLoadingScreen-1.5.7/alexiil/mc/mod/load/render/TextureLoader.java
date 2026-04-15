// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import org.lwjgl.opengl.KHRDebug;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.texture.TextureManager;
import javax.annotation.Nullable;
import java.util.zip.ZipEntry;
import java.util.Iterator;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.FolderResourcePack;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.FileResourcePack;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.LegacyV2Adapter;
import net.minecraft.client.resources.IResourcePack;
import java.util.List;
import net.minecraft.client.resources.FallbackResourceManager;
import java.util.Map;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import java.io.IOException;
import alexiil.mc.mod.load.json.ResourceWrappingInputStream;
import net.minecraft.client.Minecraft;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.File;
import alexiil.mc.mod.load.CLSLog;
import alexiil.mc.mod.load.CustomLoadingScreen;
import java.io.InputStream;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Method;
import java.lang.reflect.Field;

public final class TextureLoader
{
    private static final Field FIELD_RES_MANAGER_MAP;
    private static final Field FIELD_FALLBACK_LIST;
    private static final Field FIELD_ABS_PACK_FILE;
    private static final Field FIELD_LEGACY_ADAPTOR_PACK;
    private static final Method METHOD_FILE_PACK_GETTER;
    
    private static Field getField(final Class<?> in, final Class<?> fldType) {
        for (final Field f : in.getDeclaredFields()) {
            if ((f.getModifiers() & 0x8) == 0x0) {
                if (f.getType().equals(fldType)) {
                    f.setAccessible(true);
                    return f;
                }
            }
        }
        throw new IllegalStateException("Failed to find a field!");
    }
    
    @Nullable
    public static InputStream openResourceStream(final ResourceLocation location) throws IOException {
        if (CustomLoadingScreen.debugResourceLoading) {
            CLSLog.info("[debug] Opening resource " + location);
        }
        Label_0163: {
            if ("config".equals(location.func_110624_b())) {
                final File fle = new File("config/customloadingscreen/" + location.func_110623_a());
                if (fle.exists()) {
                    if (CustomLoadingScreen.debugResourceLoading) {
                        CLSLog.info("[debug]   - Found resource file at " + fle);
                    }
                    try {
                        return new FileInputStream(fle);
                    }
                    catch (final FileNotFoundException fnfe) {
                        if (CustomLoadingScreen.debugResourceLoading) {
                            CLSLog.warn("[debug]   x Missing file!!", fnfe);
                        }
                        break Label_0163;
                    }
                }
                if (CustomLoadingScreen.debugResourceLoading) {
                    CLSLog.info("[debug]   x Missing file at " + fle + ", falling back to resources.");
                }
            }
        }
        final IResourceManager resManager = Minecraft.func_71410_x().func_110442_L();
        try {
            final IResource res = resManager.func_110536_a(location);
            if (res != null) {
                if (CustomLoadingScreen.debugResourceLoading) {
                    CLSLog.info("[debug]   - Found resource: " + res.func_177240_d() + " : " + res);
                }
                return new ResourceWrappingInputStream(res);
            }
        }
        catch (final IOException e) {
            if (CustomLoadingScreen.debugResourceLoading) {
                CLSLog.warn("[debug]   x Failed to find resource, falling back to manual iteration....", e);
            }
        }
        if (resManager instanceof SimpleReloadableResourceManager) {
            final SimpleReloadableResourceManager srm = (SimpleReloadableResourceManager)resManager;
            if (CustomLoadingScreen.debugResourceLoading) {
                CLSLog.info("[debug]   Manually interating over MC's SimpleResourceManager");
            }
            Map<?, ?> map;
            try {
                map = (Map)TextureLoader.FIELD_RES_MANAGER_MAP.get(srm);
            }
            catch (final IllegalArgumentException | IllegalAccessException e2) {
                if (CustomLoadingScreen.debugResourceLoading) {
                    CLSLog.warn("[debug]   x Failed to retrieve the map!", e2);
                }
                return null;
            }
            final Object value = map.get(location.func_110624_b());
            if (value == null) {
                if (CustomLoadingScreen.debugResourceLoading) {
                    CLSLog.info("[debug]   - Found no entry for the domain!");
                }
                return null;
            }
            if (CustomLoadingScreen.debugResourceLoading) {
                CLSLog.info("[debug]   - Looking at " + value);
            }
            final FallbackResourceManager fallback = (FallbackResourceManager)value;
            List<?> list;
            try {
                list = (List)TextureLoader.FIELD_FALLBACK_LIST.get(fallback);
            }
            catch (final IllegalArgumentException | IllegalAccessException e3) {
                CLSLog.warn("[debug]    x Failed to retrieve the list!", e3);
                return null;
            }
            for (final Object o : list) {
                IResourcePack pack = (IResourcePack)o;
                if (pack instanceof LegacyV2Adapter) {
                    try {
                        pack = (IResourcePack)TextureLoader.FIELD_LEGACY_ADAPTOR_PACK.get(pack);
                    }
                    catch (final IllegalArgumentException | IllegalAccessException e4) {
                        CLSLog.warn("[debug]    x Failed to retrieve the backing resource pack!", e4);
                    }
                }
                if (pack instanceof AbstractResourcePack) {
                    File file;
                    try {
                        file = (File)TextureLoader.FIELD_ABS_PACK_FILE.get(pack);
                    }
                    catch (final IllegalArgumentException | IllegalAccessException e5) {
                        CLSLog.warn("[debug]     x Failed to retrieve the file!", e5);
                        continue;
                    }
                    final String realPath = "assets/" + location.func_110624_b() + "/" + location.func_110623_a();
                    if (pack instanceof FileResourcePack) {
                        final FileResourcePack frp = (FileResourcePack)pack;
                        CLSLog.info("[debug]   - Looking at FileResourcePack " + file);
                        ZipFile zip;
                        try {
                            zip = (ZipFile)TextureLoader.METHOD_FILE_PACK_GETTER.invoke(pack, new Object[0]);
                        }
                        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e6) {
                            CLSLog.warn("[debug]     x Failed to retrieve the ZipFile!", e6);
                            continue;
                        }
                        final ZipEntry entry = zip.getEntry(realPath);
                        if (entry == null) {
                            continue;
                        }
                        if (CustomLoadingScreen.debugResourceLoading) {
                            CLSLog.info("[debug]   - Found ZipEntry " + entry);
                        }
                        try {
                            return zip.getInputStream(entry);
                        }
                        catch (final IOException e7) {
                            CLSLog.warn("[debug]   - Failed to open ZipEntry ", e7);
                            continue;
                        }
                    }
                    if (pack instanceof FolderResourcePack) {
                        final FolderResourcePack fldr = (FolderResourcePack)pack;
                        if (CustomLoadingScreen.debugResourceLoading) {
                            CLSLog.info("[debug]   - Looking at FolderResourcePack " + file);
                        }
                        final File target = new File(file, realPath);
                        if (target.isFile()) {
                            if (CustomLoadingScreen.debugResourceLoading) {
                                CLSLog.info("[debug]   - Found target file " + target);
                            }
                            return new FileInputStream(target);
                        }
                        continue;
                    }
                }
                if (CustomLoadingScreen.debugResourceLoading) {
                    CLSLog.info("[debug]   - Looking at unknown ResourcePack " + pack.getClass());
                }
                try {
                    return pack.func_110590_a(location);
                }
                catch (final IOException e8) {
                    CLSLog.warn("[debug]   - Failed to open stream as " + e8.getClass() + ":" + e8.getMessage());
                    continue;
                }
                break;
            }
        }
        else if (CustomLoadingScreen.debugResourceLoading) {
            CLSLog.info("[debug]   Unknown IResourceManager " + resManager.getClass() + ", aborting manual iteration!");
        }
        return null;
    }
    
    public static void bindTexture(final TextureManager manager, final ResourceLocation location) {
        final ITextureObject current = manager.func_110581_b(location);
        if (current != null) {
            GL11.glBindTexture(3553, current.func_110552_b());
            return;
        }
        final SimpleTexture texture = new ClsTexture(location);
        if (GLContext.getCapabilities().GL_KHR_debug) {
            KHRDebug.glPushDebugGroup(33354, 10, (CharSequence)"CLS_LoadCustomTexture");
        }
        manager.func_110579_a(location, (ITextureObject)texture);
        GL11.glBindTexture(3553, texture.func_110552_b());
        if (GLContext.getCapabilities().GL_KHR_debug) {
            KHRDebug.glPopDebugGroup();
        }
        if (GLContext.getCapabilities().GL_KHR_debug) {
            KHRDebug.glPushDebugGroup(33354, 10, (CharSequence)"CLS_Render");
        }
    }
    
    public static PreScannedImageData preScan(final ResourceLocation res) {
        try {
            final ClsTexture clsTexture = new ClsTexture(res);
            clsTexture.loadImage(Minecraft.func_71410_x().func_110442_L());
            return new PreScannedImageData(clsTexture);
        }
        catch (final IOException io) {
            CLSLog.warn("Failed to pre-load the texture " + res, io);
            return null;
        }
    }
    
    static {
        final Class<FileResourcePack> filePack = FileResourcePack.class;
        Method filePackGetter = null;
        FIELD_RES_MANAGER_MAP = getField(SimpleReloadableResourceManager.class, Map.class);
        FIELD_FALLBACK_LIST = getField(FallbackResourceManager.class, List.class);
        FIELD_ABS_PACK_FILE = getField(AbstractResourcePack.class, File.class);
        FIELD_LEGACY_ADAPTOR_PACK = getField(LegacyV2Adapter.class, IResourcePack.class);
        for (final Method m : filePack.getDeclaredMethods()) {
            if ((m.getModifiers() & 0x8) == 0x0) {
                if (m.getReturnType().equals(ZipFile.class)) {
                    if (m.getParameterCount() == 0) {
                        filePackGetter = m;
                        break;
                    }
                }
            }
        }
        filePackGetter.setAccessible(true);
        METHOD_FILE_PACK_GETTER = filePackGetter;
    }
    
    public static class PreScannedImageData
    {
        public final ClsTexture texture;
        
        public PreScannedImageData(final ClsTexture texture) {
            this.texture = texture;
        }
        
        public void bind(final TextureManager manager) {
            final ITextureObject current = manager.func_110581_b(this.texture.location());
            if (current != null) {
                GL11.glBindTexture(3553, current.func_110552_b());
            }
            else {
                manager.func_110579_a(this.texture.location(), (ITextureObject)this.texture);
            }
        }
    }
}
