// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client;

import java.io.InputStream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUtil
{
    private static final int VERT = 35633;
    private static final int FRAG = 35632;
    public static int alpha;
    
    public static void init() {
        ShaderUtil.alpha = createShader(null, "/assets/immersivepetroleum/shaders/alpha.frag");
    }
    
    public static void alpha_static(final float av, final float ticks) {
        ARBShaderObjects.glUseProgramObjectARB(ShaderUtil.alpha);
        int a = ARBShaderObjects.glGetUniformLocationARB(ShaderUtil.alpha, (CharSequence)"alpha");
        ARBShaderObjects.glUniform1fARB(a, av);
        a = ARBShaderObjects.glGetUniformLocationARB(ShaderUtil.alpha, (CharSequence)"time");
        ARBShaderObjects.glUniform1fARB(a, ticks);
    }
    
    public static void releaseShader() {
        ARBShaderObjects.glUseProgramObjectARB(0);
    }
    
    private static int createShader(final String vert, final String frag) {
        int fragid = 0;
        int vertid = 0;
        if (frag != null) {
            fragid = createShader(frag, 35632);
        }
        if (vert != null) {
            vertid = createShader(vert, 35633);
        }
        final int program = ARBShaderObjects.glCreateProgramObjectARB();
        if (program == 0) {
            return 0;
        }
        if (frag != null) {
            ARBShaderObjects.glAttachObjectARB(program, fragid);
        }
        if (vert != null) {
            ARBShaderObjects.glAttachObjectARB(program, vertid);
        }
        ARBShaderObjects.glLinkProgramARB(program);
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35714) == 0) {
            System.out.println("BAD: " + getLogInfo(program));
            return 0;
        }
        if (ARBShaderObjects.glGetObjectParameteriARB(program, 35715) == 0) {
            System.out.println("BAD: " + getLogInfo(program));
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
    
    private static String readFileAsString(final String filename) throws Exception {
        final InputStream in = ShaderUtil.class.getResourceAsStream(filename);
        if (in == null) {
            return "";
        }
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(in, "UTF-8"))) {
            return reader.lines().collect(Collectors.joining("\n"));
        }
    }
    
    private static String getLogInfo(final int obj) {
        return ARBShaderObjects.glGetInfoLogARB(obj, ARBShaderObjects.glGetObjectParameteriARB(obj, 35716));
    }
    
    static {
        ShaderUtil.alpha = 0;
    }
}
