// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.helper;

import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.ARBShaderObjects;

public final class ShaderHelper
{
    private static final int VERT_ST = 35633;
    private static final int FRAG_ST = 35632;
    private static final int VERT = 1;
    private static final int FRAG = 2;
    private static final String VERT_EXTENSION = ".vsh";
    private static final String FRAG_EXTENSION = ".frag";
    public static int psiBar;
    
    public static void init() {
        if (!useShaders()) {
            return;
        }
        ShaderHelper.psiBar = createProgram("/assets/bloodmagic/shaders/beam", 2);
    }
    
    public static void useShader(final int shader, final int ticks) {
        if (!useShaders()) {
            return;
        }
        ARBShaderObjects.glUseProgramObjectARB(shader);
        if (shader != 0) {
            final int time = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"time");
            ARBShaderObjects.glUniform1iARB(time, ticks);
        }
    }
    
    public static void releaseShader() {
        useShader(0, 0);
    }
    
    public static boolean useShaders() {
        return OpenGlHelper.field_148824_g;
    }
    
    private static int createProgram(final String s, final int sides) {
        final boolean vert = (sides & 0x1) != 0x0;
        final boolean frag = (sides & 0x2) != 0x0;
        return createProgram(vert ? (s + ".vsh") : null, frag ? (s + ".frag") : null);
    }
    
    private static int createProgram(final String vert, final String frag) {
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
            FMLLog.log(Level.ERROR, getLogInfo(program), new Object[0]);
            return 0;
        }
        ARBShaderObjects.glValidateProgramARB(program);
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35715) == 0) {
            FMLLog.log(Level.ERROR, getLogInfo(program), new Object[0]);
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
        final StringBuilder source = new StringBuilder();
        final InputStream in = ShaderHelper.class.getResourceAsStream(filename);
        Exception exception = null;
        if (in == null) {
            return "";
        }
        try {
            final BufferedReader reader = new BufferedReader(new InputStreamReader(in, "UTF-8"));
            Exception innerExc = null;
            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    source.append(line).append('\n');
                }
            }
            catch (final Exception exc) {
                exception = exc;
                try {
                    reader.close();
                }
                catch (final Exception exc) {
                    if (innerExc == null) {
                        innerExc = exc;
                    }
                    else {
                        exc.printStackTrace();
                    }
                }
            }
            finally {
                try {
                    reader.close();
                }
                catch (final Exception exc2) {
                    if (innerExc == null) {
                        innerExc = exc2;
                    }
                    else {
                        exc2.printStackTrace();
                    }
                }
            }
            if (innerExc != null) {
                throw innerExc;
            }
        }
        catch (final Exception exc3) {
            exception = exc3;
        }
        finally {
            try {
                in.close();
            }
            catch (final Exception exc4) {
                if (exception == null) {
                    exception = exc4;
                }
                else {
                    exc4.printStackTrace();
                }
            }
            if (exception != null) {
                throw exception;
            }
        }
        return source.toString();
    }
}
