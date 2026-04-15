// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.shader;

import codechicken.lib.render.OpenGLUtils;
import org.lwjgl.opengl.GL20;
import java.util.function.IntConsumer;

public class ShaderObject
{
    private ShaderType shaderType;
    protected String shaderSource;
    int shaderID;
    private IntConsumer onLink;
    private ShaderProgram.IUniformCallback useCallback;
    private boolean isCompiled;
    private boolean recompileRequested;
    
    public ShaderObject(final ShaderType shaderType, final String shaderSource) {
        this(shaderType);
        this.shaderSource = shaderSource;
    }
    
    protected ShaderObject(final ShaderType shaderType) {
        this.onLink = (i -> {});
        this.useCallback = (cache -> {});
        this.shaderType = shaderType;
        if (!shaderType.isSupported()) {
            throw new RuntimeException(String.format("Unable to create ShaderObject with type %s, Type not supported in current OpenGL context!", shaderType));
        }
        this.shaderID = GL20.glCreateShader(shaderType.glCode);
        if (this.shaderID == 0) {
            throw new RuntimeException("Unable to create new ShaderObject! GL Allocation has failed.");
        }
    }
    
    public ShaderObject compileShader() {
        if (!this.isCompiled || this.recompileRequested) {
            this.isCompiled = false;
            GL20.glShaderSource(this.shaderID, (CharSequence)this.getShaderSource());
            GL20.glCompileShader(this.shaderID);
            if (GL20.glGetShaderi(this.shaderID, 35713) == 0) {
                throw new IllegalStateException(String.format("Unable to compile %s shader object:\n%s", this.shaderType.name(), OpenGLUtils.glGetShaderInfoLog(this.shaderID)));
            }
            this.isCompiled = true;
        }
        return this;
    }
    
    public ShaderObject addLinkCallback(final IntConsumer callback) {
        this.onLink = this.onLink.andThen(callback);
        return this;
    }
    
    public ShaderObject addUseCallback(final ShaderProgram.IUniformCallback callback) {
        this.useCallback = this.useCallback.with(callback);
        return this;
    }
    
    public ShaderObject disposeObject() {
        GL20.glDeleteShader(this.shaderID);
        return this;
    }
    
    public ShaderObject requestRecompile() {
        this.recompileRequested = true;
        return this;
    }
    
    public boolean isRecompileRequested() {
        return this.recompileRequested;
    }
    
    protected String getShaderSource() {
        return this.shaderSource;
    }
    
    void onShaderLink(final int program) {
        if (this.onLink != null) {
            this.onLink.accept(program);
        }
    }
    
    void onShaderUse(final ShaderProgram.UniformCache cache) {
        if (this.useCallback != null) {
            this.useCallback.apply(cache);
        }
    }
    
    public enum ShaderType
    {
        VERTEX(35633, OpenGLUtils.openGL20), 
        FRAGMENT(35632, OpenGLUtils.openGL20), 
        GEOMETRY(36313, OpenGLUtils.openGL32), 
        TESS_CONTROL(36488, OpenGLUtils.openGL40), 
        TESS_EVAL(36487, OpenGLUtils.openGL40), 
        COMPUTE(37305, OpenGLUtils.openGL43);
        
        private int glCode;
        private boolean isSupported;
        
        private ShaderType(final int glCode, final boolean isSupported) {
            this.glCode = glCode;
            this.isSupported = isSupported;
        }
        
        public boolean isSupported() {
            return this.isSupported;
        }
    }
}
