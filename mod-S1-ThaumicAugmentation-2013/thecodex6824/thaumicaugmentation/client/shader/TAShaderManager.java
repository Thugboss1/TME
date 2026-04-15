// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.shader;

import java.util.Iterator;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import net.minecraft.client.renderer.OpenGlHelper;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import org.lwjgl.opengl.ARBShaderObjects;
import java.io.IOException;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;

public final class TAShaderManager
{
    private static final String EMPTY_SHADER_NAME = "__reserved_empty_shader";
    private static final HashMap<String, Shader> SHADERS;
    private static boolean disabled;
    
    private TAShaderManager() {
    }
    
    private static String loadFile(final ResourceLocation file, final String ext) {
        final StringBuilder builder = new StringBuilder();
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(TAShaderManager.class.getResourceAsStream("/assets/" + file.func_110624_b() + "/shaders/" + file.func_110623_a() + ext), StandardCharsets.UTF_8))) {
            reader.lines().forEach(str -> builder.append(str).append('\n'));
            return builder.toString();
        }
        catch (final IOException ex) {
            ThaumicAugmentation.getLogger().error((Object)ex);
            return "";
        }
    }
    
    private static String getExtensionForType(final int type) {
        if (type == 35633) {
            return ".vert";
        }
        if (type == 35632) {
            return ".frag";
        }
        return "";
    }
    
    private static int loadShader(final ResourceLocation path, final int type) {
        final int id = ARBShaderObjects.glCreateShaderObjectARB(type);
        if (id == 0) {
            return 0;
        }
        ARBShaderObjects.glShaderSourceARB(id, (CharSequence)loadFile(path, getExtensionForType(type)));
        ARBShaderObjects.glCompileShaderARB(id);
        if (ARBShaderObjects.glGetObjectParameteriARB(id, 35713) == 0) {
            ThaumicAugmentation.getLogger().error("OpenGL shader error: " + ARBShaderObjects.glGetInfoLogARB(id, ARBShaderObjects.glGetObjectParameteriARB(id, 35716)));
            ARBShaderObjects.glDeleteObjectARB(id);
            return 0;
        }
        return id;
    }
    
    private static int loadShaderProgram(final ResourceLocation path) {
        final int vert = loadShader(path, 35633);
        final int frag = loadShader(path, 35632);
        if (vert == 0 || frag == 0) {
            return 0;
        }
        final int program = ARBShaderObjects.glCreateProgramObjectARB();
        ARBShaderObjects.glAttachObjectARB(program, vert);
        ARBShaderObjects.glAttachObjectARB(program, frag);
        ARBShaderObjects.glLinkProgramARB(program);
        ARBShaderObjects.glDeleteObjectARB(vert);
        ARBShaderObjects.glDeleteObjectARB(frag);
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35714) == 0) {
            ThaumicAugmentation.getLogger().error("OpenGL shader errror: " + ARBShaderObjects.glGetInfoLogARB(program, ARBShaderObjects.glGetObjectParameteriARB(program, 35716)));
            return 0;
        }
        ARBShaderObjects.glValidateProgramARB(program);
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35715) == 0) {
            ThaumicAugmentation.getLogger().error("OpenGL shader errror: " + ARBShaderObjects.glGetInfoLogARB(program, ARBShaderObjects.glGetObjectParameteriARB(program, 35716)));
            return 0;
        }
        return program;
    }
    
    public static void init() {
        TAShaderManager.disabled = TAConfig.disableShaders.getValue();
    }
    
    public static boolean shouldUseShaders() {
        return OpenGlHelper.field_148824_g && !TAShaderManager.disabled;
    }
    
    public static Shader registerShader(final ResourceLocation shader) {
        if (!shouldUseShaders()) {
            return TAShaderManager.SHADERS.get("__reserved_empty_shader");
        }
        if (shader.toString().equals("__reserved_empty_shader")) {
            throw new RuntimeException("Invalid usage of empty shader name (use literally anything else): __reserved_empty_shader");
        }
        final Shader toAdd = new Shader(loadShaderProgram(shader));
        TAShaderManager.SHADERS.put(shader.toString(), toAdd);
        return toAdd;
    }
    
    public static void enableShader(final Shader shader) {
        enableShader(shader, null);
    }
    
    public static void enableShader(final Shader shader, @Nullable final Consumer<Shader> callback) {
        if (shouldUseShaders() && shader.getID() != 0) {
            ARBShaderObjects.glUseProgramObjectARB(shader.getID());
            final int timeUniform = ARBShaderObjects.glGetUniformLocationARB(shader.getID(), (CharSequence)"time");
            ARBShaderObjects.glUniform1iARB(timeUniform, (Minecraft.func_71410_x().func_175606_aa() != null) ? Minecraft.func_71410_x().func_175606_aa().field_70173_aa : Minecraft.func_71410_x().field_71439_g.field_70173_aa);
            if (callback != null) {
                callback.accept(shader);
            }
        }
    }
    
    public static void disableShader() {
        if (shouldUseShaders()) {
            ARBShaderObjects.glUseProgramObjectARB(0);
        }
    }
    
    public static void destroyShaders() {
        for (final Shader shader : TAShaderManager.SHADERS.values()) {
            if (shader.getID() != 0) {
                ARBShaderObjects.glDeleteObjectARB(shader.getID());
            }
        }
        TAShaderManager.SHADERS.clear();
        TAShaderManager.SHADERS.put(new ResourceLocation("thaumicaugmentation", "__reserved_empty_shader").toString(), new Shader(0));
    }
    
    static {
        SHADERS = new HashMap<String, Shader>();
        TAShaderManager.disabled = false;
        TAShaderManager.SHADERS.put(new ResourceLocation("thaumicaugmentation", "__reserved_empty_shader").toString(), new Shader(0));
    }
    
    public static final class Shader
    {
        private int id;
        
        protected Shader(final int id) {
            this.id = id;
        }
        
        public int getID() {
            return this.id;
        }
    }
}
