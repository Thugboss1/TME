// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render.shader;

import java.util.ArrayList;
import java.util.Iterator;
import gnu.trove.map.hash.TObjectIntHashMap;
import gnu.trove.map.TObjectIntMap;
import java.util.List;
import java.util.HashSet;
import net.minecraft.client.resources.IResourceManager;
import org.lwjgl.opengl.GL20;
import java.io.IOException;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.libnine.util.helper.ResourceUtils;
import net.minecraft.util.ResourceLocation;
import io.github.phantamanta44.libnine.util.render.RenderUtils;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import java.util.Set;

public class ShaderUtils
{
    private static final Set<ShaderProgramImpl> validShaders;
    
    public static void registerReloadHook() {
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a(manager -> reloadShaders());
    }
    
    public static IShader newShader(final ShaderType type, final Supplier<String> src) {
        return RenderUtils.checkOptifine() ? NoopShader.INSTANCE : new ShaderImpl(type, src);
    }
    
    public static IShader newShader(final ShaderType type, final String src) {
        return newShader(type, () -> src);
    }
    
    public static IShader newShader(final ShaderType type, final ResourceLocation resource) {
        return newShader(type, () -> {
            try {
                return ResourceUtils.getAsString(resource);
            }
            catch (final IOException e) {
                LibNine.LOGGER.error("Could not retrieve shader {}!", (Object)resource);
                LibNine.LOGGER.error((Object)e);
                return "";
            }
        });
    }
    
    public static IShaderProgram.Source newShaderProgram() {
        return RenderUtils.checkOptifine() ? NoopShaderProgramSource.INSTANCE : new ShaderProgramSourceImpl();
    }
    
    public static void clearShaderProgram() {
        if (RenderUtils.checkOptifine()) {
            return;
        }
        GL20.glUseProgram(0);
    }
    
    public static void reloadShaders() {
        ShaderUtils.validShaders.forEach(s -> {
            s.clean();
            s.compile();
        });
    }
    
    static {
        validShaders = new HashSet<ShaderProgramImpl>();
    }
    
    private static class ShaderImpl implements IShader
    {
        private final ShaderType type;
        private final Supplier<String> source;
        
        ShaderImpl(final ShaderType type, final Supplier<String> source) {
            this.type = type;
            this.source = source;
        }
        
        @Override
        public ShaderType getType() {
            return this.type;
        }
        
        @Override
        public String getSource() {
            return this.source.get();
        }
    }
    
    private static class NoopShader implements IShader
    {
        static final NoopShader INSTANCE;
        
        @Override
        public ShaderType getType() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public String getSource() {
            throw new UnsupportedOperationException();
        }
        
        static {
            INSTANCE = new NoopShader();
        }
    }
    
    private static class ShaderProgramImpl implements IShaderProgram
    {
        private final List<IShader> shaderSources;
        private final List<Uniform<?, ?>> uniforms;
        private final int[] shaderIds;
        private int programId;
        private final TObjectIntMap<Uniform<?, ?>> unifMapping;
        
        ShaderProgramImpl(final List<IShader> shaderSources, final List<Uniform<?, ?>> uniforms) {
            this.programId = -1;
            this.unifMapping = (TObjectIntMap<Uniform<?, ?>>)new TObjectIntHashMap();
            this.shaderSources = shaderSources;
            this.uniforms = uniforms;
            this.shaderIds = new int[shaderSources.size()];
        }
        
        @Override
        public IShaderProgram use() {
            if (this.programId != -1) {
                GL20.glUseProgram(this.programId);
            }
            return this;
        }
        
        @Override
        public <T> IShaderProgram setUniform(final Uniform<T, ?> uniform, final T value) {
            if (this.programId != -1) {
                setUniform0(uniform, this.unifMapping.get((Object)uniform), value);
            }
            return this;
        }
        
        private static <T, C> void setUniform0(final Uniform<T, C> uniform, final int location, final T value) {
            uniform.getType().set(location, value, uniform.getContext());
        }
        
        void compile() {
            this.programId = GL20.glCreateProgram();
            for (int i = 0; i < this.shaderSources.size(); ++i) {
                final String source = this.shaderSources.get(i).getSource();
                if (!source.isEmpty()) {
                    final int[] shaderIds = this.shaderIds;
                    final int n = i;
                    final int glCreateShader = GL20.glCreateShader(this.shaderSources.get(i).getType().getGlConstant());
                    shaderIds[n] = glCreateShader;
                    final int shaderId = glCreateShader;
                    GL20.glShaderSource(shaderId, (CharSequence)source);
                    GL20.glCompileShader(shaderId);
                    if (GL20.glGetShaderi(shaderId, 35713) == 0) {
                        LibNine.LOGGER.warn("Compilation failed for one or more shaders! Ignoring...\n{}", (Object)GL20.glGetShaderInfoLog(shaderId, GL20.glGetShaderi(shaderId, 35716)));
                    }
                    else {
                        GL20.glAttachShader(this.programId, shaderId);
                    }
                }
            }
            GL20.glLinkProgram(this.programId);
            if (GL20.glGetProgrami(this.programId, 35714) == 0) {
                LibNine.LOGGER.warn("Compilation failed for shader program! Ignoring...\n{}", (Object)GL20.glGetProgramInfoLog(this.programId, GL20.glGetProgrami(this.programId, 35716)));
                this.programId = -1;
            }
            else {
                for (final Uniform<?, ?> unif : this.uniforms) {
                    this.unifMapping.put((Object)unif, unif.computeLocation(this.programId));
                }
            }
        }
        
        void clean() {
            if (this.programId != -1) {
                for (final int shaderId : this.shaderIds) {
                    GL20.glDeleteShader(shaderId);
                }
                GL20.glDeleteProgram(this.programId);
                this.programId = -1;
                this.unifMapping.clear();
            }
        }
    }
    
    private static class ShaderProgramSourceImpl implements IShaderProgram.Source
    {
        private final List<IShader> shaderSources;
        private final List<Uniform<?, ?>> uniforms;
        
        private ShaderProgramSourceImpl() {
            this.shaderSources = new ArrayList<IShader>();
            this.uniforms = new ArrayList<Uniform<?, ?>>();
        }
        
        @Override
        public IShaderProgram.Source withShader(final IShader shader) {
            this.shaderSources.add(shader);
            return this;
        }
        
        @Override
        public <T> Uniform<T, ?> getUniform(final UniformType<T, ?> type, final String name) {
            final Uniform<T, ?> uniform = new Uniform<T, Object>(type, name);
            this.uniforms.add(uniform);
            return uniform;
        }
        
        @Override
        public IShaderProgram compile() {
            final ShaderProgramImpl program = new ShaderProgramImpl(this.shaderSources, this.uniforms);
            program.compile();
            ShaderUtils.validShaders.add(program);
            return program;
        }
    }
    
    private static class NoopShaderProgram implements IShaderProgram
    {
        static final NoopShaderProgram INSTANCE;
        
        @Override
        public <T> IShaderProgram setUniform(final Uniform<T, ?> uniform, final T value) {
            return this;
        }
        
        @Override
        public IShaderProgram use() {
            return this;
        }
        
        static {
            INSTANCE = new NoopShaderProgram();
        }
    }
    
    private static class NoopShaderProgramSource implements IShaderProgram.Source
    {
        static final NoopShaderProgramSource INSTANCE;
        
        @Override
        public IShaderProgram.Source withShader(final IShader shader) {
            return NoopShaderProgramSource.INSTANCE;
        }
        
        @Override
        public <T> Uniform<T, ?> getUniform(final UniformType<T, ?> type, final String name) {
            return NoopUniform.INSTANCE;
        }
        
        @Override
        public IShaderProgram compile() {
            return NoopShaderProgram.INSTANCE;
        }
        
        static {
            INSTANCE = new NoopShaderProgramSource();
        }
    }
    
    private static class NoopUniform extends Uniform
    {
        private static final UniformType DUMMY_TYPE;
        static final NoopUniform INSTANCE;
        
        private NoopUniform() {
            super(NoopUniform.DUMMY_TYPE, "<noop>");
        }
        
        static {
            DUMMY_TYPE = new UniformType((l, v, c) -> {});
            INSTANCE = new NoopUniform();
        }
    }
}
