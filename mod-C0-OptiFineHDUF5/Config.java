import org.apache.logging.log4j.LogManager;
import java.nio.IntBuffer;
import java.awt.Desktop;
import java.net.URI;
import java.io.FileOutputStream;
import net.optifine.gui.GuiMessage;
import java.util.Collection;
import java.lang.reflect.Array;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import org.apache.commons.io.IOUtils;
import java.nio.ByteBuffer;
import org.lwjgl.opengl.PixelFormat;
import java.io.ByteArrayOutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.File;
import net.optifine.util.TimedEvent;
import net.optifine.GlErrors;
import org.lwjgl.LWJGLException;
import java.util.HashSet;
import java.util.Set;
import java.util.Comparator;
import java.util.Arrays;
import net.optifine.util.DisplayModeComparator;
import java.util.StringTokenizer;
import java.awt.Dimension;
import net.optifine.reflect.Reflector;
import java.util.Iterator;
import java.util.ArrayList;
import java.io.IOException;
import java.util.List;
import java.util.Properties;
import net.optifine.util.PropertiesOrdered;
import net.optifine.VersionCheckThread;
import org.lwjgl.opengl.GL30;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.InputStream;
import net.optifine.util.TextureUtils;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.GL11;
import org.lwjgl.Sys;
import net.optifine.reflect.ReflectorForge;
import org.lwjgl.opengl.Display;
import net.optifine.shaders.Shaders;
import net.optifine.DynamicLights;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.DisplayMode;
import net.optifine.config.GlVersion;

// 
// Decompiled by Procyon v0.6.0
// 

public class Config
{
    public static final String OF_NAME = "OptiFine";
    public static final String MC_VERSION = "1.12.2";
    public static final String OF_EDITION = "HD_U";
    public static final String OF_RELEASE = "F5";
    public static final String VERSION = "OptiFine_1.12.2_HD_U_F5";
    private static String build;
    private static String newRelease;
    private static boolean notify64BitJava;
    public static String openGlVersion;
    public static String openGlRenderer;
    public static String openGlVendor;
    public static String[] openGlExtensions;
    public static GlVersion glVersion;
    public static GlVersion glslVersion;
    public static int minecraftVersionInt;
    public static boolean fancyFogAvailable;
    public static boolean occlusionAvailable;
    private static bid gameSettings;
    private static bib minecraft;
    private static boolean initialized;
    private static Thread minecraftThread;
    private static DisplayMode desktopDisplayMode;
    private static DisplayMode[] displayModes;
    private static int antialiasingLevel;
    private static int availableProcessors;
    public static boolean zoomMode;
    private static int texturePackClouds;
    public static boolean waterOpacityChanged;
    private static boolean fullscreenModeChecked;
    private static boolean desktopModeChecked;
    private static ceg defaultResourcePackLazy;
    public static final Float DEF_ALPHA_FUNC_LEVEL;
    private static final Logger LOGGER;
    public static final boolean logDetail;
    private static String mcDebugLast;
    private static int fpsMinLast;
    
    private Config() {
    }
    
    public static String getVersion() {
        return "OptiFine_1.12.2_HD_U_F5";
    }
    
    public static String getVersionDebug() {
        final StringBuffer sb = new StringBuffer(32);
        if (isDynamicLights()) {
            sb.append("DL: ");
            sb.append(String.valueOf(DynamicLights.getCount()));
            sb.append(", ");
        }
        sb.append("OptiFine_1.12.2_HD_U_F5");
        final String shaderPack = Shaders.getShaderPackName();
        if (shaderPack != null) {
            sb.append(", ");
            sb.append(shaderPack);
        }
        return sb.toString();
    }
    
    public static void initGameSettings(final bid settings) {
        if (Config.gameSettings != null) {
            return;
        }
        Config.gameSettings = settings;
        Config.desktopDisplayMode = Display.getDesktopDisplayMode();
        updateAvailableProcessors();
        ReflectorForge.putLaunchBlackboard("optifine.ForgeSplashCompatible", Boolean.TRUE);
    }
    
    public static void initDisplay() {
        checkInitialized();
        Config.antialiasingLevel = Config.gameSettings.ofAaLevel;
        checkDisplaySettings();
        checkDisplayMode();
        Config.minecraftThread = Thread.currentThread();
        updateThreadPriorities();
        Shaders.startup(bib.z());
    }
    
    public static void checkInitialized() {
        if (Config.initialized) {
            return;
        }
        if (!Display.isCreated()) {
            return;
        }
        Config.initialized = true;
        checkOpenGlCaps();
        startVersionCheckThread();
    }
    
    private static void checkOpenGlCaps() {
        log("");
        log(getVersion());
        log("Build: " + getBuild());
        log("OS: " + System.getProperty("os.name") + " (" + System.getProperty("os.arch") + ") version " + System.getProperty("os.version"));
        log("Java: " + System.getProperty("java.version") + ", " + System.getProperty("java.vendor"));
        log("VM: " + System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.info") + "), " + System.getProperty("java.vm.vendor"));
        log("LWJGL: " + Sys.getVersion());
        Config.openGlVersion = GL11.glGetString(7938);
        Config.openGlRenderer = GL11.glGetString(7937);
        Config.openGlVendor = GL11.glGetString(7936);
        log("OpenGL: " + Config.openGlRenderer + ", version " + Config.openGlVersion + ", " + Config.openGlVendor);
        log("OpenGL Version: " + getOpenGlVersionString());
        if (!GLContext.getCapabilities().OpenGL12) {
            log("OpenGL Mipmap levels: Not available (GL12.GL_TEXTURE_MAX_LEVEL)");
        }
        if (!(Config.fancyFogAvailable = GLContext.getCapabilities().GL_NV_fog_distance)) {
            log("OpenGL Fancy fog: Not available (GL_NV_fog_distance)");
        }
        if (!(Config.occlusionAvailable = GLContext.getCapabilities().GL_ARB_occlusion_query)) {
            log("OpenGL Occlussion culling: Not available (GL_ARB_occlusion_query)");
        }
        final int maxTexSize = TextureUtils.getGLMaximumTextureSize();
        dbg("Maximum texture size: " + maxTexSize + "x" + maxTexSize);
    }
    
    public static String getBuild() {
        if (Config.build == null) {
            try {
                final InputStream in = Config.class.getResourceAsStream("/buildof.txt");
                if (in == null) {
                    return null;
                }
                Config.build = readLines(in)[0];
            }
            catch (final Exception e) {
                warn("" + e.getClass().getName() + ": " + e.getMessage());
                Config.build = "";
            }
        }
        return Config.build;
    }
    
    public static boolean isFancyFogAvailable() {
        return Config.fancyFogAvailable;
    }
    
    public static boolean isOcclusionAvailable() {
        return Config.occlusionAvailable;
    }
    
    public static int getMinecraftVersionInt() {
        if (Config.minecraftVersionInt < 0) {
            final String[] verStrs = tokenize("1.12.2", ".");
            int ver = 0;
            if (verStrs.length > 0) {
                ver += 10000 * parseInt(verStrs[0], 0);
            }
            if (verStrs.length > 1) {
                ver += 100 * parseInt(verStrs[1], 0);
            }
            if (verStrs.length > 2) {
                ver += 1 * parseInt(verStrs[2], 0);
            }
            Config.minecraftVersionInt = ver;
        }
        return Config.minecraftVersionInt;
    }
    
    public static String getOpenGlVersionString() {
        final GlVersion ver = getGlVersion();
        final String verStr = "" + ver.getMajor() + "." + ver.getMinor() + "." + ver.getRelease();
        return verStr;
    }
    
    private static GlVersion getGlVersionLwjgl() {
        if (GLContext.getCapabilities().OpenGL44) {
            return new GlVersion(4, 4);
        }
        if (GLContext.getCapabilities().OpenGL43) {
            return new GlVersion(4, 3);
        }
        if (GLContext.getCapabilities().OpenGL42) {
            return new GlVersion(4, 2);
        }
        if (GLContext.getCapabilities().OpenGL41) {
            return new GlVersion(4, 1);
        }
        if (GLContext.getCapabilities().OpenGL40) {
            return new GlVersion(4, 0);
        }
        if (GLContext.getCapabilities().OpenGL33) {
            return new GlVersion(3, 3);
        }
        if (GLContext.getCapabilities().OpenGL32) {
            return new GlVersion(3, 2);
        }
        if (GLContext.getCapabilities().OpenGL31) {
            return new GlVersion(3, 1);
        }
        if (GLContext.getCapabilities().OpenGL30) {
            return new GlVersion(3, 0);
        }
        if (GLContext.getCapabilities().OpenGL21) {
            return new GlVersion(2, 1);
        }
        if (GLContext.getCapabilities().OpenGL20) {
            return new GlVersion(2, 0);
        }
        if (GLContext.getCapabilities().OpenGL15) {
            return new GlVersion(1, 5);
        }
        if (GLContext.getCapabilities().OpenGL14) {
            return new GlVersion(1, 4);
        }
        if (GLContext.getCapabilities().OpenGL13) {
            return new GlVersion(1, 3);
        }
        if (GLContext.getCapabilities().OpenGL12) {
            return new GlVersion(1, 2);
        }
        if (GLContext.getCapabilities().OpenGL11) {
            return new GlVersion(1, 1);
        }
        return new GlVersion(1, 0);
    }
    
    public static GlVersion getGlVersion() {
        if (Config.glVersion == null) {
            final String verStr = GL11.glGetString(7938);
            Config.glVersion = parseGlVersion(verStr, null);
            if (Config.glVersion == null) {
                Config.glVersion = getGlVersionLwjgl();
            }
            if (Config.glVersion == null) {
                Config.glVersion = new GlVersion(1, 0);
            }
        }
        return Config.glVersion;
    }
    
    public static GlVersion getGlslVersion() {
        if (Config.glslVersion == null) {
            final String verStr = GL11.glGetString(35724);
            Config.glslVersion = parseGlVersion(verStr, null);
            if (Config.glslVersion == null) {
                Config.glslVersion = new GlVersion(1, 10);
            }
        }
        return Config.glslVersion;
    }
    
    public static GlVersion parseGlVersion(final String versionString, final GlVersion def) {
        try {
            if (versionString == null) {
                return def;
            }
            final Pattern REGEXP_VERSION = Pattern.compile("([0-9]+)\\.([0-9]+)(\\.([0-9]+))?(.+)?");
            final Matcher matcher = REGEXP_VERSION.matcher(versionString);
            if (!matcher.matches()) {
                return def;
            }
            final int major = Integer.parseInt(matcher.group(1));
            final int minor = Integer.parseInt(matcher.group(2));
            final int release = (matcher.group(4) != null) ? Integer.parseInt(matcher.group(4)) : 0;
            final String suffix = matcher.group(5);
            return new GlVersion(major, minor, release, suffix);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return def;
        }
    }
    
    public static String[] getOpenGlExtensions() {
        if (Config.openGlExtensions == null) {
            Config.openGlExtensions = detectOpenGlExtensions();
        }
        return Config.openGlExtensions;
    }
    
    private static String[] detectOpenGlExtensions() {
        try {
            final GlVersion ver = getGlVersion();
            if (ver.getMajor() >= 3) {
                final int countExt = GL11.glGetInteger(33309);
                if (countExt > 0) {
                    final String[] exts = new String[countExt];
                    for (int i = 0; i < countExt; ++i) {
                        exts[i] = GL30.glGetStringi(7939, i);
                    }
                    return exts;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        try {
            final String extStr = GL11.glGetString(7939);
            final String[] exts2 = extStr.split(" ");
            return exts2;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return new String[0];
        }
    }
    
    public static void updateThreadPriorities() {
        updateAvailableProcessors();
        final int ELEVATED_PRIORITY = 8;
        if (isSingleProcessor()) {
            if (isSmoothWorld()) {
                Config.minecraftThread.setPriority(10);
                setThreadPriority("Server thread", 1);
            }
            else {
                Config.minecraftThread.setPriority(5);
                setThreadPriority("Server thread", 5);
            }
        }
        else {
            Config.minecraftThread.setPriority(10);
            setThreadPriority("Server thread", 5);
        }
    }
    
    private static void setThreadPriority(final String prefix, final int priority) {
        try {
            final ThreadGroup tg = Thread.currentThread().getThreadGroup();
            if (tg == null) {
                return;
            }
            final int num = (tg.activeCount() + 10) * 2;
            final Thread[] ts = new Thread[num];
            tg.enumerate(ts, false);
            for (int i = 0; i < ts.length; ++i) {
                final Thread t = ts[i];
                if (t != null) {
                    if (t.getName().startsWith(prefix)) {
                        t.setPriority(priority);
                    }
                }
            }
        }
        catch (final Throwable e) {
            warn(e.getClass().getName() + ": " + e.getMessage());
        }
    }
    
    public static boolean isMinecraftThread() {
        return Thread.currentThread() == Config.minecraftThread;
    }
    
    private static void startVersionCheckThread() {
        final VersionCheckThread vct = new VersionCheckThread();
        vct.start();
    }
    
    public static boolean isMipmaps() {
        return Config.gameSettings.K > 0;
    }
    
    public static int getMipmapLevels() {
        return Config.gameSettings.K;
    }
    
    public static int getMipmapType() {
        switch (Config.gameSettings.ofMipmapType) {
            case 0: {
                return 9986;
            }
            case 1: {
                return 9986;
            }
            case 2: {
                if (isMultiTexture()) {
                    return 9985;
                }
                return 9986;
            }
            case 3: {
                if (isMultiTexture()) {
                    return 9987;
                }
                return 9986;
            }
            default: {
                return 9986;
            }
        }
    }
    
    public static boolean isUseAlphaFunc() {
        final float alphaFuncLevel = getAlphaFuncLevel();
        return alphaFuncLevel > Config.DEF_ALPHA_FUNC_LEVEL + 1.0E-5f;
    }
    
    public static float getAlphaFuncLevel() {
        return Config.DEF_ALPHA_FUNC_LEVEL;
    }
    
    public static boolean isFogFancy() {
        return isFancyFogAvailable() && Config.gameSettings.ofFogType == 2;
    }
    
    public static boolean isFogFast() {
        return Config.gameSettings.ofFogType == 1;
    }
    
    public static boolean isFogOff() {
        return Config.gameSettings.ofFogType == 3;
    }
    
    public static boolean isFogOn() {
        return Config.gameSettings.ofFogType != 3;
    }
    
    public static float getFogStart() {
        return Config.gameSettings.ofFogStart;
    }
    
    public static void detail(final String s) {
        if (Config.logDetail) {
            Config.LOGGER.info("[OptiFine] " + s);
        }
    }
    
    public static void dbg(final String s) {
        Config.LOGGER.info("[OptiFine] " + s);
    }
    
    public static void warn(final String s) {
        Config.LOGGER.warn("[OptiFine] " + s);
    }
    
    public static void error(final String s) {
        Config.LOGGER.error("[OptiFine] " + s);
    }
    
    public static void log(final String s) {
        dbg(s);
    }
    
    public static int getUpdatesPerFrame() {
        return Config.gameSettings.ofChunkUpdates;
    }
    
    public static boolean isDynamicUpdates() {
        return Config.gameSettings.ofChunkUpdatesDynamic;
    }
    
    public static boolean isRainFancy() {
        if (Config.gameSettings.ofRain == 0) {
            return Config.gameSettings.k;
        }
        return Config.gameSettings.ofRain == 2;
    }
    
    public static boolean isRainOff() {
        return Config.gameSettings.ofRain == 3;
    }
    
    public static boolean isCloudsFancy() {
        if (Config.gameSettings.ofClouds != 0) {
            return Config.gameSettings.ofClouds == 2;
        }
        if (isShaders() && !Shaders.shaderPackClouds.isDefault()) {
            return Shaders.shaderPackClouds.isFancy();
        }
        if (Config.texturePackClouds != 0) {
            return Config.texturePackClouds == 2;
        }
        return Config.gameSettings.k;
    }
    
    public static boolean isCloudsOff() {
        if (Config.gameSettings.ofClouds != 0) {
            return Config.gameSettings.ofClouds == 3;
        }
        if (isShaders() && !Shaders.shaderPackClouds.isDefault()) {
            return Shaders.shaderPackClouds.isOff();
        }
        return Config.texturePackClouds != 0 && Config.texturePackClouds == 3;
    }
    
    public static void updateTexturePackClouds() {
        Config.texturePackClouds = 0;
        final cep rm = getResourceManager();
        if (rm == null) {
            return;
        }
        try {
            final InputStream in = rm.a(new nf("mcpatcher/color.properties")).b();
            if (in == null) {
                return;
            }
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            String cloudStr = props.getProperty("clouds");
            if (cloudStr == null) {
                return;
            }
            dbg("Texture pack clouds: " + cloudStr);
            cloudStr = cloudStr.toLowerCase();
            if (cloudStr.equals("fast")) {
                Config.texturePackClouds = 1;
            }
            if (cloudStr.equals("fancy")) {
                Config.texturePackClouds = 2;
            }
            if (cloudStr.equals("off")) {
                Config.texturePackClouds = 3;
            }
        }
        catch (final Exception ex) {}
    }
    
    public static cgc getModelManager() {
        return Config.minecraft.ad().modelManager;
    }
    
    public static boolean isTreesFancy() {
        if (Config.gameSettings.ofTrees == 0) {
            return Config.gameSettings.k;
        }
        return Config.gameSettings.ofTrees != 1;
    }
    
    public static boolean isTreesSmart() {
        return Config.gameSettings.ofTrees == 4;
    }
    
    public static boolean isCullFacesLeaves() {
        if (Config.gameSettings.ofTrees == 0) {
            return !Config.gameSettings.k;
        }
        return Config.gameSettings.ofTrees == 4;
    }
    
    public static boolean isDroppedItemsFancy() {
        if (Config.gameSettings.ofDroppedItems == 0) {
            return Config.gameSettings.k;
        }
        return Config.gameSettings.ofDroppedItems == 2;
    }
    
    public static int limit(final int val, final int min, final int max) {
        if (val < min) {
            return min;
        }
        if (val > max) {
            return max;
        }
        return val;
    }
    
    public static float limit(final float val, final float min, final float max) {
        if (val < min) {
            return min;
        }
        if (val > max) {
            return max;
        }
        return val;
    }
    
    public static double limit(final double val, final double min, final double max) {
        if (val < min) {
            return min;
        }
        if (val > max) {
            return max;
        }
        return val;
    }
    
    public static float limitTo1(final float val) {
        if (val < 0.0f) {
            return 0.0f;
        }
        if (val > 1.0f) {
            return 1.0f;
        }
        return val;
    }
    
    public static boolean isAnimatedWater() {
        return Config.gameSettings.ofAnimatedWater != 2;
    }
    
    public static boolean isGeneratedWater() {
        return Config.gameSettings.ofAnimatedWater == 1;
    }
    
    public static boolean isAnimatedPortal() {
        return Config.gameSettings.ofAnimatedPortal;
    }
    
    public static boolean isAnimatedLava() {
        return Config.gameSettings.ofAnimatedLava != 2;
    }
    
    public static boolean isGeneratedLava() {
        return Config.gameSettings.ofAnimatedLava == 1;
    }
    
    public static boolean isAnimatedFire() {
        return Config.gameSettings.ofAnimatedFire;
    }
    
    public static boolean isAnimatedRedstone() {
        return Config.gameSettings.ofAnimatedRedstone;
    }
    
    public static boolean isAnimatedExplosion() {
        return Config.gameSettings.ofAnimatedExplosion;
    }
    
    public static boolean isAnimatedFlame() {
        return Config.gameSettings.ofAnimatedFlame;
    }
    
    public static boolean isAnimatedSmoke() {
        return Config.gameSettings.ofAnimatedSmoke;
    }
    
    public static boolean isVoidParticles() {
        return Config.gameSettings.ofVoidParticles;
    }
    
    public static boolean isWaterParticles() {
        return Config.gameSettings.ofWaterParticles;
    }
    
    public static boolean isRainSplash() {
        return Config.gameSettings.ofRainSplash;
    }
    
    public static boolean isPortalParticles() {
        return Config.gameSettings.ofPortalParticles;
    }
    
    public static boolean isPotionParticles() {
        return Config.gameSettings.ofPotionParticles;
    }
    
    public static boolean isFireworkParticles() {
        return Config.gameSettings.ofFireworkParticles;
    }
    
    public static float getAmbientOcclusionLevel() {
        if (isShaders() && Shaders.aoLevel >= 0.0f) {
            return Shaders.aoLevel;
        }
        return Config.gameSettings.ofAoLevel;
    }
    
    public static String listToString(final List list) {
        return listToString(list, ", ");
    }
    
    public static String listToString(final List list, final String separator) {
        if (list == null) {
            return "";
        }
        final StringBuffer buf = new StringBuffer(list.size() * 5);
        for (int i = 0; i < list.size(); ++i) {
            final Object obj = list.get(i);
            if (i > 0) {
                buf.append(separator);
            }
            buf.append(String.valueOf(obj));
        }
        return buf.toString();
    }
    
    public static String arrayToString(final Object[] arr) {
        return arrayToString(arr, ", ");
    }
    
    public static String arrayToString(final Object[] arr, final String separator) {
        if (arr == null) {
            return "";
        }
        final StringBuffer buf = new StringBuffer(arr.length * 5);
        for (int i = 0; i < arr.length; ++i) {
            final Object obj = arr[i];
            if (i > 0) {
                buf.append(separator);
            }
            buf.append(String.valueOf(obj));
        }
        return buf.toString();
    }
    
    public static String arrayToString(final int[] arr) {
        return arrayToString(arr, ", ");
    }
    
    public static String arrayToString(final int[] arr, final String separator) {
        if (arr == null) {
            return "";
        }
        final StringBuffer buf = new StringBuffer(arr.length * 5);
        for (int i = 0; i < arr.length; ++i) {
            final int x = arr[i];
            if (i > 0) {
                buf.append(separator);
            }
            buf.append(String.valueOf(x));
        }
        return buf.toString();
    }
    
    public static String arrayToString(final float[] arr) {
        return arrayToString(arr, ", ");
    }
    
    public static String arrayToString(final float[] arr, final String separator) {
        if (arr == null) {
            return "";
        }
        final StringBuffer buf = new StringBuffer(arr.length * 5);
        for (int i = 0; i < arr.length; ++i) {
            final float x = arr[i];
            if (i > 0) {
                buf.append(separator);
            }
            buf.append(String.valueOf(x));
        }
        return buf.toString();
    }
    
    public static bib getMinecraft() {
        return Config.minecraft;
    }
    
    public static cdr getTextureManager() {
        return Config.minecraft.N();
    }
    
    public static cep getResourceManager() {
        return Config.minecraft.O();
    }
    
    public static InputStream getResourceStream(final nf location) throws IOException {
        return getResourceStream(Config.minecraft.O(), location);
    }
    
    public static InputStream getResourceStream(final cep resourceManager, final nf location) throws IOException {
        final ceo res = resourceManager.a(location);
        if (res == null) {
            return null;
        }
        return res.b();
    }
    
    public static ceo getResource(final nf location) throws IOException {
        return Config.minecraft.O().a(location);
    }
    
    public static boolean hasResource(final nf location) {
        if (location == null) {
            return false;
        }
        final cer rp = getDefiningResourcePack(location);
        return rp != null;
    }
    
    public static boolean hasResource(final cep resourceManager, final nf location) {
        try {
            final ceo res = resourceManager.a(location);
            return res != null;
        }
        catch (final IOException e) {
            return false;
        }
    }
    
    public static cer[] getResourcePacks() {
        final ceu rep = Config.minecraft.P();
        final List entries = rep.e();
        final List list = new ArrayList();
        for (final ceu.a entry : entries) {
            list.add(entry.c());
        }
        if (rep.g() != null) {
            list.add(rep.g());
        }
        final cer[] rps = list.toArray(new cer[list.size()]);
        return rps;
    }
    
    public static String getResourcePackNames() {
        if (Config.minecraft.P() == null) {
            return "";
        }
        final cer[] rps = getResourcePacks();
        if (rps.length <= 0) {
            return getDefaultResourcePack().b();
        }
        final String[] names = new String[rps.length];
        for (int i = 0; i < rps.length; ++i) {
            names[i] = rps[i].b();
        }
        final String nameStr = arrayToString(names);
        return nameStr;
    }
    
    public static ceg getDefaultResourcePack() {
        if (Config.defaultResourcePackLazy == null) {
            final bib mc = bib.z();
            Config.defaultResourcePackLazy = (ceg)Reflector.getFieldValue(mc, Reflector.Minecraft_defaultResourcePack);
            if (Config.defaultResourcePackLazy == null) {
                final ceu repository = mc.P();
                if (repository != null) {
                    Config.defaultResourcePackLazy = (ceg)repository.a;
                }
            }
        }
        return Config.defaultResourcePackLazy;
    }
    
    public static boolean isFromDefaultResourcePack(final nf loc) {
        final cer rp = getDefiningResourcePack(loc);
        return rp == getDefaultResourcePack();
    }
    
    public static cer getDefiningResourcePack(final nf location) {
        final ceu rep = Config.minecraft.P();
        final cer serverRp = rep.g();
        if (serverRp != null && serverRp.b(location)) {
            return serverRp;
        }
        final List<ceu.a> entries = rep.m;
        for (int i = entries.size() - 1; i >= 0; --i) {
            final ceu.a entry = entries.get(i);
            final cer rp = entry.c();
            if (rp.b(location)) {
                return rp;
            }
        }
        if (getDefaultResourcePack().b(location)) {
            return (cer)getDefaultResourcePack();
        }
        return null;
    }
    
    public static buy getRenderGlobal() {
        return Config.minecraft.g;
    }
    
    public static boolean isBetterGrass() {
        return Config.gameSettings.ofBetterGrass != 3;
    }
    
    public static boolean isBetterGrassFancy() {
        return Config.gameSettings.ofBetterGrass == 2;
    }
    
    public static boolean isWeatherEnabled() {
        return Config.gameSettings.ofWeather;
    }
    
    public static boolean isSkyEnabled() {
        return Config.gameSettings.ofSky;
    }
    
    public static boolean isSunMoonEnabled() {
        return Config.gameSettings.ofSunMoon;
    }
    
    public static boolean isSunTexture() {
        return isSunMoonEnabled() && (!isShaders() || Shaders.isSun());
    }
    
    public static boolean isMoonTexture() {
        return isSunMoonEnabled() && (!isShaders() || Shaders.isMoon());
    }
    
    public static boolean isVignetteEnabled() {
        if (isShaders() && !Shaders.isVignette()) {
            return false;
        }
        if (Config.gameSettings.ofVignette == 0) {
            return Config.gameSettings.k;
        }
        return Config.gameSettings.ofVignette == 2;
    }
    
    public static boolean isStarsEnabled() {
        return Config.gameSettings.ofStars;
    }
    
    public static void sleep(final long ms) {
        try {
            Thread.sleep(ms);
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public static boolean isTimeDayOnly() {
        return Config.gameSettings.ofTime == 1;
    }
    
    public static boolean isTimeDefault() {
        return Config.gameSettings.ofTime == 0;
    }
    
    public static boolean isTimeNightOnly() {
        return Config.gameSettings.ofTime == 2;
    }
    
    public static boolean isClearWater() {
        return Config.gameSettings.ofClearWater;
    }
    
    public static int getAnisotropicFilterLevel() {
        return Config.gameSettings.ofAfLevel;
    }
    
    public static boolean isAnisotropicFiltering() {
        return getAnisotropicFilterLevel() > 1;
    }
    
    public static int getAntialiasingLevel() {
        return Config.antialiasingLevel;
    }
    
    public static boolean isAntialiasing() {
        return getAntialiasingLevel() > 0;
    }
    
    public static boolean isAntialiasingConfigured() {
        return getGameSettings().ofAaLevel > 0;
    }
    
    public static boolean isMultiTexture() {
        return getAnisotropicFilterLevel() > 1 || getAntialiasingLevel() > 0;
    }
    
    public static boolean between(final int val, final int min, final int max) {
        return val >= min && val <= max;
    }
    
    public static boolean between(final float val, final float min, final float max) {
        return val >= min && val <= max;
    }
    
    public static boolean isDrippingWaterLava() {
        return Config.gameSettings.ofDrippingWaterLava;
    }
    
    public static boolean isBetterSnow() {
        return Config.gameSettings.ofBetterSnow;
    }
    
    public static Dimension getFullscreenDimension() {
        if (Config.desktopDisplayMode == null) {
            return null;
        }
        if (Config.gameSettings == null) {
            return new Dimension(Config.desktopDisplayMode.getWidth(), Config.desktopDisplayMode.getHeight());
        }
        final String dimStr = Config.gameSettings.ofFullscreenMode;
        if (dimStr.equals("Default")) {
            return new Dimension(Config.desktopDisplayMode.getWidth(), Config.desktopDisplayMode.getHeight());
        }
        final String[] dimStrs = tokenize(dimStr, " x");
        if (dimStrs.length < 2) {
            return new Dimension(Config.desktopDisplayMode.getWidth(), Config.desktopDisplayMode.getHeight());
        }
        return new Dimension(parseInt(dimStrs[0], -1), parseInt(dimStrs[1], -1));
    }
    
    public static int parseInt(String str, final int defVal) {
        try {
            if (str == null) {
                return defVal;
            }
            str = str.trim();
            return Integer.parseInt(str);
        }
        catch (final NumberFormatException e) {
            return defVal;
        }
    }
    
    public static float parseFloat(String str, final float defVal) {
        try {
            if (str == null) {
                return defVal;
            }
            str = str.trim();
            return Float.parseFloat(str);
        }
        catch (final NumberFormatException e) {
            return defVal;
        }
    }
    
    public static boolean parseBoolean(String str, final boolean defVal) {
        try {
            if (str == null) {
                return defVal;
            }
            str = str.trim();
            return Boolean.parseBoolean(str);
        }
        catch (final NumberFormatException e) {
            return defVal;
        }
    }
    
    public static Boolean parseBoolean(String str, final Boolean defVal) {
        try {
            if (str == null) {
                return defVal;
            }
            str = str.trim().toLowerCase();
            if (str.equals("true")) {
                return Boolean.TRUE;
            }
            if (str.equals("false")) {
                return Boolean.FALSE;
            }
            return defVal;
        }
        catch (final NumberFormatException e) {
            return defVal;
        }
    }
    
    public static String[] tokenize(final String str, final String delim) {
        final StringTokenizer tok = new StringTokenizer(str, delim);
        final List list = new ArrayList();
        while (tok.hasMoreTokens()) {
            final String token = tok.nextToken();
            list.add(token);
        }
        final String[] strs = list.toArray(new String[list.size()]);
        return strs;
    }
    
    public static DisplayMode getDesktopDisplayMode() {
        return Config.desktopDisplayMode;
    }
    
    public static DisplayMode[] getDisplayModes() {
        if (Config.displayModes == null) {
            try {
                final DisplayMode[] modes = Display.getAvailableDisplayModes();
                final Set<Dimension> setDimensions = getDisplayModeDimensions(modes);
                final List list = new ArrayList();
                for (final Dimension dim : setDimensions) {
                    final DisplayMode[] dimModes = getDisplayModes(modes, dim);
                    final DisplayMode dm = getDisplayMode(dimModes, Config.desktopDisplayMode);
                    if (dm != null) {
                        list.add(dm);
                    }
                }
                final DisplayMode[] fsModes = list.toArray(new DisplayMode[list.size()]);
                Arrays.sort(fsModes, new DisplayModeComparator());
                return fsModes;
            }
            catch (final Exception e) {
                e.printStackTrace();
                Config.displayModes = new DisplayMode[] { Config.desktopDisplayMode };
            }
        }
        return Config.displayModes;
    }
    
    public static DisplayMode getLargestDisplayMode() {
        final DisplayMode[] modes = getDisplayModes();
        if (modes == null || modes.length < 1) {
            return Config.desktopDisplayMode;
        }
        final DisplayMode mode = modes[modes.length - 1];
        if (Config.desktopDisplayMode.getWidth() > mode.getWidth()) {
            return Config.desktopDisplayMode;
        }
        if (Config.desktopDisplayMode.getWidth() == mode.getWidth() && Config.desktopDisplayMode.getHeight() > mode.getHeight()) {
            return Config.desktopDisplayMode;
        }
        return mode;
    }
    
    private static Set<Dimension> getDisplayModeDimensions(final DisplayMode[] modes) {
        final Set<Dimension> set = new HashSet<Dimension>();
        for (int i = 0; i < modes.length; ++i) {
            final DisplayMode mode = modes[i];
            final Dimension dim = new Dimension(mode.getWidth(), mode.getHeight());
            set.add(dim);
        }
        return set;
    }
    
    private static DisplayMode[] getDisplayModes(final DisplayMode[] modes, final Dimension dim) {
        final List list = new ArrayList();
        for (int i = 0; i < modes.length; ++i) {
            final DisplayMode mode = modes[i];
            if (mode.getWidth() == dim.getWidth()) {
                if (mode.getHeight() == dim.getHeight()) {
                    list.add(mode);
                }
            }
        }
        final DisplayMode[] dimModes = list.toArray(new DisplayMode[list.size()]);
        return dimModes;
    }
    
    private static DisplayMode getDisplayMode(final DisplayMode[] modes, final DisplayMode desktopMode) {
        if (desktopMode != null) {
            for (int i = 0; i < modes.length; ++i) {
                final DisplayMode mode = modes[i];
                if (mode.getBitsPerPixel() == desktopMode.getBitsPerPixel()) {
                    if (mode.getFrequency() == desktopMode.getFrequency()) {
                        return mode;
                    }
                }
            }
        }
        if (modes.length <= 0) {
            return null;
        }
        Arrays.sort(modes, new DisplayModeComparator());
        return modes[modes.length - 1];
    }
    
    public static String[] getDisplayModeNames() {
        final DisplayMode[] modes = getDisplayModes();
        final String[] names = new String[modes.length];
        for (int i = 0; i < modes.length; ++i) {
            final DisplayMode mode = modes[i];
            final String name = "" + mode.getWidth() + "x" + mode.getHeight();
            names[i] = name;
        }
        return names;
    }
    
    public static DisplayMode getDisplayMode(final Dimension dim) throws LWJGLException {
        final DisplayMode[] modes = getDisplayModes();
        for (int i = 0; i < modes.length; ++i) {
            final DisplayMode dm = modes[i];
            if (dm.getWidth() == dim.width) {
                if (dm.getHeight() == dim.height) {
                    return dm;
                }
            }
        }
        return Config.desktopDisplayMode;
    }
    
    public static boolean isAnimatedTerrain() {
        return Config.gameSettings.ofAnimatedTerrain;
    }
    
    public static boolean isAnimatedTextures() {
        return Config.gameSettings.ofAnimatedTextures;
    }
    
    public static boolean isSwampColors() {
        return Config.gameSettings.ofSwampColors;
    }
    
    public static boolean isRandomEntities() {
        return Config.gameSettings.ofRandomEntities;
    }
    
    public static void checkGlError(final String loc) {
        final int errorCode = bus.L();
        if (errorCode != 0 && GlErrors.isEnabled(errorCode)) {
            final String errorText = getGlErrorString(errorCode);
            final String messageLog = String.format("OpenGL error: %s (%s), at: %s", errorCode, errorText, loc);
            error(messageLog);
            if (isShowGlErrors() && TimedEvent.isActive("ShowGlError", 10000L)) {
                final String message = cey.a("of.message.openglError", new Object[] { errorCode, errorText });
                Config.minecraft.q.d().a((hh)new ho(message));
            }
        }
    }
    
    public static boolean isSmoothBiomes() {
        return Config.gameSettings.ofSmoothBiomes;
    }
    
    public static boolean isCustomColors() {
        return Config.gameSettings.ofCustomColors;
    }
    
    public static boolean isCustomSky() {
        return Config.gameSettings.ofCustomSky;
    }
    
    public static boolean isCustomFonts() {
        return Config.gameSettings.ofCustomFonts;
    }
    
    public static boolean isShowCapes() {
        return Config.gameSettings.ofShowCapes;
    }
    
    public static boolean isConnectedTextures() {
        return Config.gameSettings.ofConnectedTextures != 3;
    }
    
    public static boolean isNaturalTextures() {
        return Config.gameSettings.ofNaturalTextures;
    }
    
    public static boolean isEmissiveTextures() {
        return Config.gameSettings.ofEmissiveTextures;
    }
    
    public static boolean isConnectedTexturesFancy() {
        return Config.gameSettings.ofConnectedTextures == 2;
    }
    
    public static boolean isFastRender() {
        return Config.gameSettings.ofFastRender;
    }
    
    public static boolean isTranslucentBlocksFancy() {
        if (Config.gameSettings.ofTranslucentBlocks == 0) {
            return Config.gameSettings.k;
        }
        return Config.gameSettings.ofTranslucentBlocks == 2;
    }
    
    public static boolean isShaders() {
        return Shaders.shaderPackLoaded;
    }
    
    public static String[] readLines(final File file) throws IOException {
        final FileInputStream fis = new FileInputStream(file);
        return readLines(fis);
    }
    
    public static String[] readLines(final InputStream is) throws IOException {
        final List list = new ArrayList();
        final InputStreamReader isr = new InputStreamReader(is, "ASCII");
        final BufferedReader br = new BufferedReader(isr);
        while (true) {
            final String line = br.readLine();
            if (line == null) {
                break;
            }
            list.add(line);
        }
        final String[] lines = list.toArray(new String[list.size()]);
        return lines;
    }
    
    public static String readFile(final File file) throws IOException {
        final FileInputStream fin = new FileInputStream(file);
        return readInputStream(fin, "ASCII");
    }
    
    public static String readInputStream(final InputStream in) throws IOException {
        return readInputStream(in, "ASCII");
    }
    
    public static String readInputStream(final InputStream in, final String encoding) throws IOException {
        final InputStreamReader inr = new InputStreamReader(in, encoding);
        final BufferedReader br = new BufferedReader(inr);
        final StringBuffer sb = new StringBuffer();
        while (true) {
            final String line = br.readLine();
            if (line == null) {
                break;
            }
            sb.append(line);
            sb.append("\n");
        }
        return sb.toString();
    }
    
    public static byte[] readAll(final InputStream is) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        final byte[] buf = new byte[1024];
        while (true) {
            final int len = is.read(buf);
            if (len < 0) {
                break;
            }
            baos.write(buf, 0, len);
        }
        is.close();
        final byte[] bytes = baos.toByteArray();
        return bytes;
    }
    
    public static bid getGameSettings() {
        return Config.gameSettings;
    }
    
    public static String getNewRelease() {
        return Config.newRelease;
    }
    
    public static void setNewRelease(final String newRelease) {
        Config.newRelease = newRelease;
    }
    
    public static int compareRelease(final String rel1, final String rel2) {
        final String[] rels1 = splitRelease(rel1);
        final String[] rels2 = splitRelease(rel2);
        final String branch1 = rels1[0];
        final String branch2 = rels2[0];
        if (!branch1.equals(branch2)) {
            return branch1.compareTo(branch2);
        }
        final int rev1 = parseInt(rels1[1], -1);
        final int rev2 = parseInt(rels2[1], -1);
        if (rev1 != rev2) {
            return rev1 - rev2;
        }
        final String suf1 = rels1[2];
        final String suf2 = rels2[2];
        if (!suf1.equals(suf2)) {
            if (suf1.isEmpty()) {
                return 1;
            }
            if (suf2.isEmpty()) {
                return -1;
            }
        }
        return suf1.compareTo(suf2);
    }
    
    private static String[] splitRelease(final String relStr) {
        if (relStr == null || relStr.length() <= 0) {
            return new String[] { "", "", "" };
        }
        final Pattern p = Pattern.compile("([A-Z])([0-9]+)(.*)");
        final Matcher m = p.matcher(relStr);
        if (!m.matches()) {
            return new String[] { "", "", "" };
        }
        final String branch = normalize(m.group(1));
        final String revision = normalize(m.group(2));
        final String suffix = normalize(m.group(3));
        return new String[] { branch, revision, suffix };
    }
    
    public static int intHash(int x) {
        x = (x ^ 0x3D ^ x >> 16);
        x += x << 3;
        x ^= x >> 4;
        x *= 668265261;
        x ^= x >> 15;
        return x;
    }
    
    public static int getRandom(final et blockPos, final int face) {
        int rand = intHash(face + 37);
        rand = intHash(rand + blockPos.p());
        rand = intHash(rand + blockPos.r());
        rand = intHash(rand + blockPos.q());
        return rand;
    }
    
    public static int getAvailableProcessors() {
        return Config.availableProcessors;
    }
    
    public static void updateAvailableProcessors() {
        Config.availableProcessors = Runtime.getRuntime().availableProcessors();
    }
    
    public static boolean isSingleProcessor() {
        return getAvailableProcessors() <= 1;
    }
    
    public static boolean isSmoothWorld() {
        return Config.gameSettings.ofSmoothWorld;
    }
    
    public static boolean isLazyChunkLoading() {
        return Config.gameSettings.ofLazyChunkLoading;
    }
    
    public static boolean isDynamicFov() {
        return Config.gameSettings.ofDynamicFov;
    }
    
    public static boolean isAlternateBlocks() {
        return Config.gameSettings.ofAlternateBlocks;
    }
    
    public static int getChunkViewDistance() {
        if (Config.gameSettings == null) {
            return 10;
        }
        final int chunkDistance = Config.gameSettings.e;
        return chunkDistance;
    }
    
    public static boolean equals(final Object o1, final Object o2) {
        return o1 == o2 || (o1 != null && o1.equals(o2));
    }
    
    public static boolean equalsOne(final Object a, final Object[] bs) {
        if (bs == null) {
            return false;
        }
        for (int i = 0; i < bs.length; ++i) {
            final Object b = bs[i];
            if (equals(a, b)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean equalsOne(final int val, final int[] vals) {
        for (int i = 0; i < vals.length; ++i) {
            if (vals[i] == val) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isSameOne(final Object a, final Object[] bs) {
        if (bs == null) {
            return false;
        }
        for (int i = 0; i < bs.length; ++i) {
            final Object b = bs[i];
            if (a == b) {
                return true;
            }
        }
        return false;
    }
    
    public static String normalize(final String s) {
        if (s == null) {
            return "";
        }
        return s;
    }
    
    public static void checkDisplaySettings() {
        final int samples = getAntialiasingLevel();
        if (samples > 0) {
            final DisplayMode displayMode = Display.getDisplayMode();
            dbg("FSAA Samples: " + samples);
            try {
                Display.destroy();
                Display.setDisplayMode(displayMode);
                Display.create(new PixelFormat().withDepthBits(24).withSamples(samples));
                Display.setResizable(false);
                Display.setResizable(true);
            }
            catch (final LWJGLException e) {
                warn("Error setting FSAA: " + samples + "x");
                e.printStackTrace();
                try {
                    Display.setDisplayMode(displayMode);
                    Display.create(new PixelFormat().withDepthBits(24));
                    Display.setResizable(false);
                    Display.setResizable(true);
                }
                catch (final LWJGLException e2) {
                    e2.printStackTrace();
                    try {
                        Display.setDisplayMode(displayMode);
                        Display.create();
                        Display.setResizable(false);
                        Display.setResizable(true);
                    }
                    catch (final LWJGLException e3) {
                        e3.printStackTrace();
                    }
                }
            }
            if (!bib.a && getDefaultResourcePack() != null) {
                InputStream var2 = null;
                InputStream var3 = null;
                try {
                    var2 = getDefaultResourcePack().c(new nf("icons/icon_16x16.png"));
                    var3 = getDefaultResourcePack().c(new nf("icons/icon_32x32.png"));
                    if (var2 != null && var3 != null) {
                        Display.setIcon(new ByteBuffer[] { readIconImage(var2), readIconImage(var3) });
                    }
                }
                catch (final IOException var4) {
                    warn("Error setting window icon: " + var4.getClass().getName() + ": " + var4.getMessage());
                }
                finally {
                    IOUtils.closeQuietly(var2);
                    IOUtils.closeQuietly(var3);
                }
            }
        }
    }
    
    private static ByteBuffer readIconImage(final InputStream is) throws IOException {
        final BufferedImage var2 = ImageIO.read(is);
        final int[] var3 = var2.getRGB(0, 0, var2.getWidth(), var2.getHeight(), null, 0, var2.getWidth());
        final ByteBuffer var4 = ByteBuffer.allocate(4 * var3.length);
        final int[] var5 = var3;
        for (int var6 = var3.length, var7 = 0; var7 < var6; ++var7) {
            final int var8 = var5[var7];
            var4.putInt(var8 << 8 | (var8 >> 24 & 0xFF));
        }
        var4.flip();
        return var4;
    }
    
    public static void checkDisplayMode() {
        try {
            if (Config.minecraft.J()) {
                if (Config.fullscreenModeChecked) {
                    return;
                }
                Config.fullscreenModeChecked = true;
                Config.desktopModeChecked = false;
                final DisplayMode mode = Display.getDisplayMode();
                final Dimension dim = getFullscreenDimension();
                if (dim == null) {
                    return;
                }
                if (mode.getWidth() == dim.width && mode.getHeight() == dim.height) {
                    return;
                }
                final DisplayMode newMode = getDisplayMode(dim);
                if (newMode == null) {
                    return;
                }
                Display.setDisplayMode(newMode);
                Config.minecraft.d = Display.getDisplayMode().getWidth();
                Config.minecraft.e = Display.getDisplayMode().getHeight();
                if (Config.minecraft.d <= 0) {
                    Config.minecraft.d = 1;
                }
                if (Config.minecraft.e <= 0) {
                    Config.minecraft.e = 1;
                }
                if (Config.minecraft.m != null) {
                    final bit sr = new bit(Config.minecraft);
                    final int sw = sr.a();
                    final int sh = sr.b();
                    Config.minecraft.m.a(Config.minecraft, sw, sh);
                }
                updateFramebufferSize();
                Display.setFullscreen(true);
                Config.minecraft.t.updateVSync();
                bus.y();
            }
            else {
                if (Config.desktopModeChecked) {
                    return;
                }
                Config.desktopModeChecked = true;
                Config.fullscreenModeChecked = false;
                Config.minecraft.t.updateVSync();
                Display.update();
                bus.y();
                Display.setResizable(false);
                Display.setResizable(true);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
            Config.gameSettings.ofFullscreenMode = "Default";
            Config.gameSettings.saveOfOptions();
        }
    }
    
    public static void updateFramebufferSize() {
        Config.minecraft.b().a(Config.minecraft.d, Config.minecraft.e);
        if (Config.minecraft.o != null) {
            Config.minecraft.o.a(Config.minecraft.d, Config.minecraft.e);
        }
        Config.minecraft.n = new bie(Config.minecraft);
    }
    
    public static Object[] addObjectToArray(final Object[] arr, final Object obj) {
        if (arr == null) {
            throw new NullPointerException("The given array is NULL");
        }
        final int arrLen = arr.length;
        final int newLen = arrLen + 1;
        final Object[] newArr = (Object[])Array.newInstance(arr.getClass().getComponentType(), newLen);
        System.arraycopy(arr, 0, newArr, 0, arrLen);
        newArr[arrLen] = obj;
        return newArr;
    }
    
    public static Object[] addObjectToArray(final Object[] arr, final Object obj, final int index) {
        final List list = new ArrayList(Arrays.asList(arr));
        list.add(index, obj);
        final Object[] newArr = (Object[])Array.newInstance(arr.getClass().getComponentType(), list.size());
        return list.toArray(newArr);
    }
    
    public static Object[] addObjectsToArray(final Object[] arr, final Object[] objs) {
        if (arr == null) {
            throw new NullPointerException("The given array is NULL");
        }
        if (objs.length == 0) {
            return arr;
        }
        final int arrLen = arr.length;
        final int newLen = arrLen + objs.length;
        final Object[] newArr = (Object[])Array.newInstance(arr.getClass().getComponentType(), newLen);
        System.arraycopy(arr, 0, newArr, 0, arrLen);
        System.arraycopy(objs, 0, newArr, arrLen, objs.length);
        return newArr;
    }
    
    public static Object[] removeObjectFromArray(final Object[] arr, final Object obj) {
        final List list = new ArrayList(Arrays.asList(arr));
        list.remove(obj);
        final Object[] newArr = collectionToArray(list, arr.getClass().getComponentType());
        return newArr;
    }
    
    public static Object[] collectionToArray(final Collection coll, final Class elementClass) {
        if (coll == null) {
            return null;
        }
        if (elementClass == null) {
            return null;
        }
        if (elementClass.isPrimitive()) {
            throw new IllegalArgumentException("Can not make arrays with primitive elements (int, double), element class: " + elementClass);
        }
        final Object[] array = (Object[])Array.newInstance(elementClass, coll.size());
        return coll.toArray(array);
    }
    
    public static boolean isCustomItems() {
        return Config.gameSettings.ofCustomItems;
    }
    
    public static void drawFps() {
        final int fps = bib.af();
        final String updates = getUpdates(Config.minecraft.D);
        final int renderersActive = Config.minecraft.g.getCountActiveRenderers();
        final int entities = Config.minecraft.g.getCountEntitiesRendered();
        final int tileEntities = Config.minecraft.g.getCountTileEntitiesRendered();
        final String fpsStr = "" + fps + "/" + getFpsMin() + " fps, C: " + renderersActive + ", E: " + entities + "+" + tileEntities + ", U: " + updates;
        Config.minecraft.k.a(fpsStr, 2, 2, -2039584);
    }
    
    public static int getFpsMin() {
        if (Config.minecraft.D == Config.mcDebugLast) {
            return Config.fpsMinLast;
        }
        Config.mcDebugLast = Config.minecraft.D;
        final rb ft = Config.minecraft.ag();
        final long[] frames = ft.c();
        final int index = ft.b();
        final int indexEnd = ft.a();
        if (index == indexEnd) {
            return Config.fpsMinLast;
        }
        int fps = bib.af();
        if (fps <= 0) {
            fps = 1;
        }
        long timeMaxNs;
        final long timeAvgNs = timeMaxNs = (long)(1.0 / fps * 1.0E9);
        long timeTotalNs = 0L;
        long timeNs;
        for (int ix = rk.b(index - 1, frames.length); ix != indexEnd && timeTotalNs < 1.0E9; timeTotalNs += timeNs, ix = rk.b(ix - 1, frames.length)) {
            timeNs = frames[ix];
            if (timeNs > timeMaxNs) {
                timeMaxNs = timeNs;
            }
        }
        final double timeMaxSec = timeMaxNs / 1.0E9;
        return Config.fpsMinLast = (int)(1.0 / timeMaxSec);
    }
    
    private static String getUpdates(final String str) {
        final int pos1 = str.indexOf(40);
        if (pos1 < 0) {
            return "";
        }
        final int pos2 = str.indexOf(32, pos1);
        if (pos2 < 0) {
            return "";
        }
        return str.substring(pos1 + 1, pos2);
    }
    
    public static int getBitsOs() {
        final String progFiles86 = System.getenv("ProgramFiles(X86)");
        if (progFiles86 != null) {
            return 64;
        }
        return 32;
    }
    
    public static int getBitsJre() {
        final String[] propNames = { "sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch" };
        for (int i = 0; i < propNames.length; ++i) {
            final String propName = propNames[i];
            final String propVal = System.getProperty(propName);
            if (propVal != null) {
                if (propVal.contains("64")) {
                    return 64;
                }
            }
        }
        return 32;
    }
    
    public static boolean isNotify64BitJava() {
        return Config.notify64BitJava;
    }
    
    public static void setNotify64BitJava(final boolean flag) {
        Config.notify64BitJava = flag;
    }
    
    public static boolean isConnectedModels() {
        return false;
    }
    
    public static void showGuiMessage(final String line1, final String line2) {
        final GuiMessage gui = new GuiMessage(Config.minecraft.m, line1, line2);
        Config.minecraft.a((blk)gui);
    }
    
    public static int[] addIntToArray(final int[] intArray, final int intValue) {
        return addIntsToArray(intArray, new int[] { intValue });
    }
    
    public static int[] addIntsToArray(final int[] intArray, final int[] copyFrom) {
        if (intArray == null || copyFrom == null) {
            throw new NullPointerException("The given array is NULL");
        }
        final int arrLen = intArray.length;
        final int newLen = arrLen + copyFrom.length;
        final int[] newArray = new int[newLen];
        System.arraycopy(intArray, 0, newArray, 0, arrLen);
        for (int index = 0; index < copyFrom.length; ++index) {
            newArray[index + arrLen] = copyFrom[index];
        }
        return newArray;
    }
    
    public static cdg getMojangLogoTexture(final cdg texDefault) {
        try {
            final nf locationMojangPng = new nf("textures/gui/title/mojang.png");
            final InputStream in = getResourceStream(locationMojangPng);
            if (in == null) {
                return texDefault;
            }
            final BufferedImage bi = ImageIO.read(in);
            if (bi == null) {
                return texDefault;
            }
            final cdg dt = new cdg(bi);
            return dt;
        }
        catch (final Exception e) {
            warn(e.getClass().getName() + ": " + e.getMessage());
            return texDefault;
        }
    }
    
    public static void writeFile(final File file, final String str) throws IOException {
        final FileOutputStream fos = new FileOutputStream(file);
        final byte[] bytes = str.getBytes("ASCII");
        fos.write(bytes);
        fos.close();
    }
    
    public static cdp getTextureMap() {
        return getMinecraft().R();
    }
    
    public static boolean isDynamicLights() {
        return Config.gameSettings.ofDynamicLights != 3;
    }
    
    public static boolean isDynamicLightsFast() {
        return Config.gameSettings.ofDynamicLights == 1;
    }
    
    public static boolean isDynamicHandLight() {
        return isDynamicLights() && (!isShaders() || Shaders.isDynamicHandLight());
    }
    
    public static boolean isCustomEntityModels() {
        return Config.gameSettings.ofCustomEntityModels;
    }
    
    public static boolean isCustomGuis() {
        return Config.gameSettings.ofCustomGuis;
    }
    
    public static int getScreenshotSize() {
        return Config.gameSettings.ofScreenshotSize;
    }
    
    public static int[] toPrimitive(final Integer[] arr) {
        if (arr == null) {
            return null;
        }
        if (arr.length == 0) {
            return new int[0];
        }
        final int[] intArr = new int[arr.length];
        for (int i = 0; i < intArr.length; ++i) {
            intArr[i] = arr[i];
        }
        return intArr;
    }
    
    public static boolean isRenderRegions() {
        return Config.gameSettings.ofRenderRegions;
    }
    
    public static boolean isVbo() {
        return cii.f();
    }
    
    public static boolean isSmoothFps() {
        return Config.gameSettings.ofSmoothFps;
    }
    
    public static boolean openWebLink(final URI uri) {
        try {
            Desktop.getDesktop().browse(uri);
            return true;
        }
        catch (final Exception e) {
            warn("Error opening link: " + uri);
            warn(e.getClass().getName() + ": " + e.getMessage());
            return false;
        }
    }
    
    public static boolean isShowGlErrors() {
        return Config.gameSettings.ofShowGlErrors;
    }
    
    public static String arrayToString(final boolean[] arr, final String separator) {
        if (arr == null) {
            return "";
        }
        final StringBuffer buf = new StringBuffer(arr.length * 5);
        for (int i = 0; i < arr.length; ++i) {
            final boolean x = arr[i];
            if (i > 0) {
                buf.append(separator);
            }
            buf.append(String.valueOf(x));
        }
        return buf.toString();
    }
    
    public static boolean isIntegratedServerRunning() {
        return Config.minecraft.F() != null && Config.minecraft.D();
    }
    
    public static IntBuffer createDirectIntBuffer(final int capacity) {
        return bia.c(capacity << 2).asIntBuffer();
    }
    
    public static String getGlErrorString(final int err) {
        switch (err) {
            case 0: {
                return "No error";
            }
            case 1280: {
                return "Invalid enum";
            }
            case 1281: {
                return "Invalid value";
            }
            case 1282: {
                return "Invalid operation";
            }
            case 1286: {
                return "Invalid framebuffer operation";
            }
            case 1285: {
                return "Out of memory";
            }
            case 1284: {
                return "Stack underflow";
            }
            case 1283: {
                return "Stack overflow";
            }
            default: {
                return "Unknown";
            }
        }
    }
    
    public static boolean isTrue(final Boolean val) {
        return val != null && val;
    }
    
    public static boolean isQuadsToTriangles() {
        return isShaders() && !Shaders.canRenderQuads();
    }
    
    static {
        Config.build = null;
        Config.newRelease = null;
        Config.notify64BitJava = false;
        Config.openGlVersion = null;
        Config.openGlRenderer = null;
        Config.openGlVendor = null;
        Config.openGlExtensions = null;
        Config.glVersion = null;
        Config.glslVersion = null;
        Config.minecraftVersionInt = -1;
        Config.fancyFogAvailable = false;
        Config.occlusionAvailable = false;
        Config.gameSettings = null;
        Config.minecraft = bib.z();
        Config.initialized = false;
        Config.minecraftThread = null;
        Config.desktopDisplayMode = null;
        Config.displayModes = null;
        Config.antialiasingLevel = 0;
        Config.availableProcessors = 0;
        Config.zoomMode = false;
        Config.texturePackClouds = 0;
        Config.waterOpacityChanged = false;
        Config.fullscreenModeChecked = false;
        Config.desktopModeChecked = false;
        Config.defaultResourcePackLazy = null;
        DEF_ALPHA_FUNC_LEVEL = 0.1f;
        LOGGER = LogManager.getLogger();
        logDetail = System.getProperty("log.detail", "false").equals("true");
        Config.mcDebugLast = null;
        Config.fpsMinLast = 0;
    }
}
