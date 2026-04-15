// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import alexiil.mc.mod.load.json.serial.FactoryDeserialiser;
import alexiil.mc.mod.load.json.serial.VariableArrayDeserialiser;
import alexiil.mc.mod.load.json.serial.InstructionDeserialiser;
import alexiil.mc.mod.load.json.serial.ImageDeserialiser;
import alexiil.mc.mod.load.json.serial.RenderingPartDeserialiser;
import java.lang.reflect.Type;
import alexiil.mc.mod.load.json.serial.ConfigDeserialiser;
import com.google.gson.GsonBuilder;
import net.minecraft.client.Minecraft;
import com.google.common.collect.Maps;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import com.google.gson.JsonSyntaxException;
import org.apache.commons.lang3.StringUtils;
import java.io.FileNotFoundException;
import net.minecraft.client.resources.IResource;
import alexiil.mc.mod.load.ClsManager;
import alexiil.mc.mod.load.CLSLog;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.io.File;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import java.util.Map;
import com.google.gson.Gson;

public class ConfigManager
{
    public static final Gson GSON_ADAPTORS;
    public static final Gson GSON_DEFAULT;
    private static final Map<Class<? extends JsonConfigurable<?, ?>>, EType> types;
    private static IResourceManager resManager;
    private static final Map<ResourceLocation, String> cache;
    private static final Map<ResourceLocation, String> failedCache;
    
    private static String getFirst(final ResourceLocation identifier, final boolean firstAttempt, final boolean hasDefaut) {
        if (identifier == null) {
            throw new NullPointerException("Identifier provided shouldn't have been null!");
        }
        if ("config".equals(identifier.func_110624_b())) {
            final File file = new File("config/customloadingscreen", identifier.func_110623_a());
            try (final FileInputStream fis = new FileInputStream(file)) {
                return IOUtils.toString((InputStream)fis, StandardCharsets.UTF_8);
            }
            catch (final IOException e) {
                if (firstAttempt) {
                    String real = file.toString();
                    try {
                        real = file.getCanonicalPath();
                    }
                    catch (final IOException ex) {}
                    if (!hasDefaut) {
                        CLSLog.warn("Tried to get the resource but failed! (" + real + ") because " + e.getClass());
                    }
                }
                return null;
            }
        }
        try (final IResource res = ClsManager.getResource(identifier)) {
            try (final InputStream stream = res.func_110527_b()) {
                return IOUtils.toString(stream, StandardCharsets.UTF_8);
            }
            catch (final IOException e2) {
                CLSLog.warn("Tried to access \"" + identifier + "\", but an IO exception occoured!", e2);
                final Throwable t5 = null;
                return (String)t5;
            }
        }
        catch (final IOException e3) {
            if (firstAttempt && !hasDefaut) {
                CLSLog.warn("Tried to get the resource but failed! (" + identifier + ") because " + e3.getClass());
            }
            return null;
        }
    }
    
    public static InputStream getInputStream(final ResourceLocation identifier) throws FileNotFoundException {
        if (identifier == null) {
            throw new NullPointerException("Identifier provided shouldn't have been null!");
        }
        if ("config".equals(identifier.func_110624_b())) {
            final File file = new File("config/customloadingscreen", identifier.func_110623_a());
            try {
                return new FileInputStream(file);
            }
            catch (final FileNotFoundException fnfe) {
                throw fnfe;
            }
            catch (final IOException io) {
                final FileNotFoundException fnfe2 = new FileNotFoundException();
                fnfe2.initCause(io);
                throw fnfe2;
            }
        }
        try {
            final IResource res = ClsManager.getResource(identifier);
            return new ResourceWrappingInputStream(res);
        }
        catch (final FileNotFoundException fnfe3) {
            throw fnfe3;
        }
        catch (final IOException io2) {
            final FileNotFoundException fnfe = new FileNotFoundException();
            fnfe.initCause(io2);
            throw fnfe;
        }
    }
    
    private static String getTextResource(final ResourceLocation identifier, final boolean hasDefaut) {
        if (identifier == null) {
            throw new NullPointerException("Identifier provided shouldn't have been null!");
        }
        if (ConfigManager.cache.containsKey(identifier)) {
            return ConfigManager.cache.get(identifier);
        }
        if (ConfigManager.failedCache.containsKey(identifier)) {
            final String attempt = getFirst(identifier, false, hasDefaut);
            if (attempt != null) {
                ConfigManager.failedCache.remove(identifier);
                ConfigManager.cache.put(identifier, attempt);
            }
            return attempt;
        }
        final String actual = getFirst(identifier, true, hasDefaut);
        if (actual == null) {
            ConfigManager.failedCache.put(identifier, null);
        }
        else {
            ConfigManager.cache.put(identifier, actual);
        }
        return actual;
    }
    
    static <T extends JsonConfigurable<T, ?>> T getAsT(final EType type, final String location) throws InvalidExpressionException {
        if (StringUtils.isEmpty((CharSequence)location)) {
            CLSLog.warn("Location was given as null!", new Throwable());
            throw new JsonSyntaxException("Invalid location '" + location + "'");
        }
        CLSLog.info("Getting " + location + " as " + type);
        final ResourceLocation loc = getLocation(type, location);
        final String text = getTextResource(loc, type.hasDefault());
        if (text == null) {
            final JsonConfigurable<?, ?> failed = type.getNotFound(location);
            if (failed != null) {
                failed.setLocation(loc);
                return (T)failed;
            }
            CLSLog.warn("The text inside of \"" + loc + "\" was null!");
            throw new JsonSyntaxException("Invalid location '" + location + "': the text inside it was null!");
        }
        else {
            try {
                final T t = (T)ConfigManager.GSON_ADAPTORS.fromJson(text, (Class)type.clazz);
                t.setLocation(loc);
                t.setSource(text);
                return t;
            }
            catch (final JsonSyntaxException t2) {
                throw new InvalidSourceException("Failed to read from " + loc + "\n" + text, (Throwable)t2);
            }
        }
    }
    
    public static JsonRenderingPart getAsRenderingPart(final String location) throws InvalidExpressionException {
        return getAsT(EType.RENDERING_PART, location);
    }
    
    public static JsonFactory getAsFactory(final String location) throws InvalidExpressionException {
        return getAsT(EType.FACTORY, location);
    }
    
    public static JsonRender getAsImage(final String location) throws InvalidExpressionException {
        return getAsT(EType.IMAGE, location);
    }
    
    public static JsonInsn getAsInsn(final String location) throws InvalidExpressionException {
        return getAsT(EType.INSTRUCTION, location);
    }
    
    public static JsonAction getAsAction(final String location) throws InvalidExpressionException {
        return getAsT(EType.ACTION, location);
    }
    
    public static JsonConfig getAsConfig(final String location) throws InvalidExpressionException {
        return getAsT(EType.CONFIG, location);
    }
    
    public static void getAsScript(final String location) {
    }
    
    public static ResourceLocation getLocation(final EType type, String base) {
        String namespace = "customloadingscreen";
        final int colon = base.indexOf(58);
        final int slash = base.indexOf(47);
        String path;
        if (colon > 0 && (colon < slash || slash < 0)) {
            namespace = base.substring(0, colon);
            base = base.substring(colon + 1);
            if ("config".equals(namespace) && type == EType.CONFIG) {
                path = base;
            }
            else {
                path = type.resourceBase + "/" + base;
            }
        }
        else if (base.startsWith("builtin/")) {
            path = "builtin/" + type.resourceBase + base.substring(slash);
        }
        else if (base.startsWith("sample/")) {
            path = "sample/" + type.resourceBase + base.substring(slash);
        }
        else if (base.startsWith("config/")) {
            if (type == EType.CONFIG) {
                path = base.substring(slash + 1);
            }
            else {
                path = type.resourceBase + base.substring(slash);
            }
            namespace = "config";
        }
        else {
            path = type.resourceBase + "/" + base;
        }
        return new ResourceLocation(namespace, path + ".json");
    }
    
    static {
        types = Maps.newHashMap();
        ConfigManager.resManager = Minecraft.func_71410_x().func_110442_L();
        cache = Maps.newHashMap();
        failedCache = Maps.newHashMap();
        GSON_ADAPTORS = new GsonBuilder().registerTypeAdapter((Type)JsonConfig.class, (Object)ConfigDeserialiser.INSTANCE).registerTypeAdapter((Type)JsonRenderingPart.class, (Object)RenderingPartDeserialiser.INSTANCE).registerTypeAdapter((Type)JsonRender.class, (Object)ImageDeserialiser.INSTANCE).registerTypeAdapter((Type)JsonInsn.class, (Object)InstructionDeserialiser.INSTANCE).registerTypeAdapter((Type)JsonVariable[].class, (Object)VariableArrayDeserialiser.VARIABLES).registerTypeAdapter((Type)JsonVariable.JsonConstant[].class, (Object)VariableArrayDeserialiser.CONSTANTS).registerTypeAdapter((Type)JsonFactory.class, (Object)FactoryDeserialiser.INSTANCE).registerTypeAdapter((Type)Area.class, (Object)Area.DESERIALISER).create();
        GSON_DEFAULT = new GsonBuilder().setPrettyPrinting().create();
    }
    
    public enum EType
    {
        FACTORY((Class<T>)JsonFactory.class, "factory"), 
        ACTION((Class<T>)JsonAction.class, "action"), 
        RENDERING_PART((Class<T>)JsonRenderingPart.class, "imagemeta"), 
        IMAGE((Class<T>)JsonRender.class, "image"), 
        INSTRUCTION((Class<T>)JsonInsn.class, "instruction"), 
        CONFIG((Class<T>)JsonConfig.class, "config");
        
        public final Class<? extends JsonConfigurable<?, ?>> clazz;
        public final String resourceBase;
        
        public static EType valueOf(final Class<? extends JsonConfigurable<?, ?>> configurable) {
            return ConfigManager.types.get(configurable);
        }
        
        private <T extends JsonConfigurable<T, ?>> EType(final Class<T> clazz, final String resourceBase) {
            this.clazz = clazz;
            this.resourceBase = resourceBase;
            ConfigManager.types.put(clazz, this);
        }
        
        public boolean hasDefault() {
            return this == EType.RENDERING_PART;
        }
        
        public JsonConfigurable<?, ?> getNotFound(final String location) throws InvalidExpressionException {
            if (this == EType.RENDERING_PART) {
                final JsonRender ji = ConfigManager.getAsImage(location);
                if (ji != null) {
                    final JsonRenderingPart jrp = new JsonRenderingPart(ji, new JsonInsn[0], "true");
                    jrp.setSource(("{#-'image':'" + location + "'#}").replace('\'', '\"').replace('#', '\n').replace('-', '\t'));
                    jrp.setLocation(ji.resourceLocation);
                    return jrp;
                }
            }
            return null;
        }
    }
}
