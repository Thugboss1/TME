// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import codechicken.lib.internal.CCLLog;
import org.apache.logging.log4j.Level;
import java.util.function.BooleanSupplier;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.GLContext;

public class OpenGLUtils
{
    public static boolean openGL20;
    public static boolean openGL32;
    public static boolean openGL40;
    public static boolean openGL43;
    public static boolean openGL44;
    public static boolean openGL45;
    
    public static void loadCaps() {
        final ContextCapabilities caps = GLContext.getCapabilities();
        OpenGLUtils.openGL20 = caps.OpenGL20;
        OpenGLUtils.openGL32 = caps.OpenGL32;
        OpenGLUtils.openGL40 = tryGet(() -> caps.OpenGL40, "LWJGL Outdated, OpenGL 4.0 is not supported.");
        OpenGLUtils.openGL43 = tryGet(() -> caps.OpenGL43, "LWJGL Outdated, OpenGL 4.3 is not supported.");
        OpenGLUtils.openGL44 = tryGet(() -> caps.OpenGL44, "LWJGL Outdated, OpenGL 4.4 is not supported.");
        OpenGLUtils.openGL45 = tryGet(() -> caps.OpenGL45, "LWJGL Outdated, OpenGL 4.5 is not supported.");
    }
    
    public static String glGetProgramInfoLog(final int program) {
        final int maxLength = GL20.glGetProgrami(program, 35716);
        return GL20.glGetProgramInfoLog(program, maxLength);
    }
    
    public static String glGetShaderInfoLog(final int shader) {
        final int maxLength = GL20.glGetShaderi(shader, 35716);
        return GL20.glGetShaderInfoLog(shader, maxLength);
    }
    
    private static boolean tryGet(final BooleanSupplier sup, final String log) {
        try {
            return sup.getAsBoolean();
        }
        catch (final Throwable ignored) {
            CCLLog.log(Level.INFO, (Object)log);
            return false;
        }
    }
}
