// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import cofh.CoFHCore;
import cofh.core.init.CoreProps;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import gnu.trove.map.hash.TIntFloatHashMap;

public final class ShaderHelper
{
    private static final int VERT = 35633;
    private static final int FRAG = 35632;
    public static int gameTicks;
    public static float midGameTick;
    private static TIntFloatHashMap prevTime;
    
    public static void initShaders() {
        if (!useShaders()) {
            return;
        }
        MinecraftForge.EVENT_BUS.register((Object)new ShaderHelper());
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
        if (gui == null || !gui.func_73868_f()) {
            ++ShaderHelper.gameTicks;
        }
    }
    
    @SubscribeEvent
    public void renderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        ShaderHelper.midGameTick = event.renderTickTime;
    }
    
    public static void useShader(final int shader, final ShaderCallback callback) {
        if (!useShaders()) {
            return;
        }
        ARBShaderObjects.glUseProgramObjectARB(shader);
        if (shader != 0) {
            final float frameTime = ShaderHelper.gameTicks + ShaderHelper.midGameTick;
            final boolean newFrame = frameTime != ShaderHelper.prevTime.get(shader);
            if (newFrame) {
                final int time = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"time");
                ARBShaderObjects.glUniform1fARB(time, frameTime);
                ShaderHelper.prevTime.put(shader, frameTime);
            }
            if (callback != null) {
                callback.call(shader, newFrame);
            }
        }
    }
    
    public static void useShader(final int shader) {
        useShader(shader, null);
    }
    
    public static void releaseShader() {
        useShader(0);
    }
    
    public static boolean useShaders() {
        return OpenGlHelper.field_148824_g && CoreProps.enableShaderEffects;
    }
    
    public static int createProgram(final String vert, final String frag) {
        int vertId = 0;
        int fragId = 0;
        int program = 0;
        if (vert != null) {
            vertId = createShader(vert, 35633);
        }
        if (frag != null) {
            fragId = createShader(frag, 35632);
        }
        program = ARBShaderObjects.glCreateProgramObjectARB();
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
            CoFHCore.LOG.error(getLogInfo(program));
            ARBShaderObjects.glDeleteObjectARB(program);
            return 0;
        }
        ARBShaderObjects.glValidateProgramARB(program);
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35715) == 0) {
            CoFHCore.LOG.error(getLogInfo(program));
            ARBShaderObjects.glDeleteObjectARB(program);
            return 0;
        }
        ShaderHelper.prevTime.put(program, -1.0f);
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
        final StringBuilder source = new StringBuilder();
        final InputStream in = ShaderHelper.class.getResourceAsStream(filename);
        Exception exception = null;
        BufferedReader reader = null;
        if (in == null) {
            return "";
        }
        try {
            try {
                reader = new BufferedReader(new InputStreamReader(in, "UTF-8"));
                try {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        source.append(line).append('\n');
                    }
                }
                catch (final Exception exc) {
                    exception = exc;
                }
            }
            catch (final Exception exc) {
                exception = exc;
            }
            finally {
                in.close();
            }
        }
        finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            }
            finally {
                if (exception != null) {
                    throw exception;
                }
            }
        }
        return source.toString();
    }
    
    static {
        ShaderHelper.gameTicks = 0;
        ShaderHelper.midGameTick = 0.0f;
        ShaderHelper.prevTime = new TIntFloatHashMap();
    }
    
    public abstract static class ShaderCallback
    {
        public abstract void call(final int p0, final boolean p1);
    }
}
