// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.helper;

import net.minecraft.client.resources.IResourceManager;
import java.io.InputStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import vazkii.botania.common.Botania;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.client.renderer.OpenGlHelper;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import vazkii.botania.api.internal.ShaderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import org.lwjgl.opengl.ARBShaderObjects;

public final class ShaderHelper
{
    private static final int VERT = 35633;
    private static final int FRAG = 35632;
    public static int pylonGlow;
    public static int enchanterRune;
    public static int manaPool;
    public static int doppleganger;
    public static int halo;
    public static int dopplegangerBar;
    public static int terraPlateRune;
    public static int filmGrain;
    public static int gold;
    public static int categoryButton;
    public static int alpha;
    private static boolean hasIncompatibleMods;
    private static boolean checkedIncompatibility;
    private static boolean lighting;
    
    private static void deleteShader(final int id) {
        if (id != 0) {
            ARBShaderObjects.glDeleteObjectARB(id);
        }
    }
    
    public static void initShaders() {
        if (Minecraft.func_71410_x().func_110442_L() instanceof SimpleReloadableResourceManager) {
            ((SimpleReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a(manager -> {
                deleteShader(ShaderHelper.pylonGlow);
                ShaderHelper.pylonGlow = 0;
                deleteShader(ShaderHelper.enchanterRune);
                ShaderHelper.enchanterRune = 0;
                deleteShader(ShaderHelper.manaPool);
                ShaderHelper.manaPool = 0;
                deleteShader(ShaderHelper.doppleganger);
                ShaderHelper.doppleganger = 0;
                deleteShader(ShaderHelper.halo);
                ShaderHelper.halo = 0;
                deleteShader(ShaderHelper.dopplegangerBar);
                ShaderHelper.dopplegangerBar = 0;
                deleteShader(ShaderHelper.terraPlateRune);
                ShaderHelper.terraPlateRune = 0;
                deleteShader(ShaderHelper.filmGrain);
                ShaderHelper.filmGrain = 0;
                deleteShader(ShaderHelper.gold);
                ShaderHelper.gold = 0;
                deleteShader(ShaderHelper.categoryButton);
                ShaderHelper.categoryButton = 0;
                deleteShader(ShaderHelper.alpha);
                ShaderHelper.alpha = 0;
                loadShaders();
            });
        }
    }
    
    private static void loadShaders() {
        if (!useShaders()) {
            return;
        }
        ShaderHelper.pylonGlow = createProgram(null, "/assets/botania/shader/pylon_glow.frag");
        ShaderHelper.enchanterRune = createProgram(null, "/assets/botania/shader/enchanter_rune.frag");
        ShaderHelper.manaPool = createProgram(null, "/assets/botania/shader/mana_pool.frag");
        ShaderHelper.doppleganger = createProgram("/assets/botania/shader/doppleganger.vert", "/assets/botania/shader/doppleganger.frag");
        ShaderHelper.halo = createProgram(null, "/assets/botania/shader/halo.frag");
        ShaderHelper.dopplegangerBar = createProgram(null, "/assets/botania/shader/doppleganger_bar.frag");
        ShaderHelper.terraPlateRune = createProgram(null, "/assets/botania/shader/terra_plate_rune.frag");
        ShaderHelper.filmGrain = createProgram(null, "/assets/botania/shader/film_grain.frag");
        ShaderHelper.gold = createProgram(null, "/assets/botania/shader/gold.frag");
        ShaderHelper.categoryButton = createProgram(null, "/assets/botania/shader/category_button.frag");
        ShaderHelper.alpha = createProgram("/assets/botania/shader/alpha.vert", "/assets/botania/shader/alpha.frag");
    }
    
    public static void useShader(final int shader, final ShaderCallback callback) {
        if (!useShaders()) {
            return;
        }
        ShaderHelper.lighting = GL11.glGetBoolean(2896);
        GlStateManager.func_179140_f();
        ARBShaderObjects.glUseProgramObjectARB(shader);
        if (shader != 0) {
            final int time = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"time");
            ARBShaderObjects.glUniform1iARB(time, ClientTickHandler.ticksInGame);
            if (callback != null) {
                callback.call(shader);
            }
        }
    }
    
    public static void useShader(final int shader) {
        useShader(shader, null);
    }
    
    public static void releaseShader() {
        if (ShaderHelper.lighting) {
            GlStateManager.func_179145_e();
        }
        useShader(0);
    }
    
    public static boolean useShaders() {
        return ConfigHandler.useShaders && OpenGlHelper.field_148824_g && checkIncompatibleMods();
    }
    
    private static boolean checkIncompatibleMods() {
        if (!ShaderHelper.checkedIncompatibility) {
            ShaderHelper.hasIncompatibleMods = Loader.isModLoaded("optifine");
            ShaderHelper.checkedIncompatibility = true;
        }
        return !ShaderHelper.hasIncompatibleMods;
    }
    
    private static int createProgram(final String vert, final String frag) {
        int vertId = 0;
        int fragId = 0;
        if (vert != null) {
            vertId = createShader(vert, 35633);
        }
        if (frag != null) {
            fragId = createShader(frag, 35632);
        }
        final int program = ARBShaderObjects.glCreateProgramObjectARB();
        if (program == 0) {
            return 0;
        }
        if (vert != null) {
            ARBShaderObjects.glAttachObjectARB(program, vertId);
        }
        if (frag != null) {
            ARBShaderObjects.glAttachObjectARB(program, fragId);
        }
        ARBShaderObjects.glLinkProgramARB(program);
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35714) == 0) {
            Botania.LOGGER.error(getLogInfo(program));
            return 0;
        }
        ARBShaderObjects.glValidateProgramARB(program);
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35715) == 0) {
            Botania.LOGGER.error(getLogInfo(program));
            return 0;
        }
        return program;
    }
    
    private static int createShader(final String filename, final int shaderType) {
        int shader = 0;
        try {
            shader = ARBShaderObjects.glCreateShaderObjectARB(shaderType);
            if (shader == 0) {
                return 0;
            }
            ARBShaderObjects.glShaderSourceARB(shader, (CharSequence)readFileAsString(filename));
            ARBShaderObjects.glCompileShaderARB(shader);
            if (ARBShaderObjects.glGetObjectParameteriARB(shader, 35713) == 0) {
                throw new RuntimeException("Error creating shader: " + getLogInfo(shader));
            }
            return shader;
        }
        catch (final Exception e) {
            ARBShaderObjects.glDeleteObjectARB(shader);
            e.printStackTrace();
            return -1;
        }
    }
    
    private static String getLogInfo(final int obj) {
        return ARBShaderObjects.glGetInfoLogARB(obj, ARBShaderObjects.glGetObjectParameteriARB(obj, 35716));
    }
    
    private static String readFileAsString(final String filename) throws Exception {
        final InputStream in = ShaderHelper.class.getResourceAsStream(filename);
        if (in == null) {
            return "";
        }
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(in, "UTF-8"))) {
            return reader.lines().collect(Collectors.joining("\n"));
        }
    }
    
    static {
        ShaderHelper.pylonGlow = 0;
        ShaderHelper.enchanterRune = 0;
        ShaderHelper.manaPool = 0;
        ShaderHelper.doppleganger = 0;
        ShaderHelper.halo = 0;
        ShaderHelper.dopplegangerBar = 0;
        ShaderHelper.terraPlateRune = 0;
        ShaderHelper.filmGrain = 0;
        ShaderHelper.gold = 0;
        ShaderHelper.categoryButton = 0;
        ShaderHelper.alpha = 0;
        ShaderHelper.hasIncompatibleMods = false;
        ShaderHelper.checkedIncompatibility = false;
    }
}
