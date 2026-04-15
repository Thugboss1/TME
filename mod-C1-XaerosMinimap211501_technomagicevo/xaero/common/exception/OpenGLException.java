// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.exception;

import org.lwjgl.opengl.GL11;

public class OpenGLException extends RuntimeException
{
    private static final long serialVersionUID = 1L;
    
    public OpenGLException(final int error) {
        super("OpenGL error: " + error);
    }
    
    public static void checkGLError() throws OpenGLException {
        final int error = GL11.glGetError();
        if (error != 0) {
            throw new OpenGLException(error);
        }
    }
}
