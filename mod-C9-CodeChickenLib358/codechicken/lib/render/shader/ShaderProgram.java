// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.shader;

import org.apache.commons.lang3.tuple.Pair;
import java.util.function.Predicate;
import java.util.function.Function;
import org.apache.commons.lang3.tuple.ImmutablePair;
import codechicken.lib.vec.Matrix4;
import java.nio.FloatBuffer;
import gnu.trove.map.hash.TObjectIntHashMap;
import gnu.trove.map.hash.TIntObjectHashMap;
import codechicken.lib.render.OpenGLUtils;
import org.lwjgl.opengl.GL20;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.IntConsumer;

public class ShaderProgram
{
    public static final IUniformCallback NULL_UNIFORM_CONSUMER;
    public static final IntConsumer NULL_INT_CONSUMER;
    private Set<ShaderObject> shaderObjects;
    private int programID;
    private UniformCache uniformCache;
    private boolean isInvalid;
    private IUniformCallback globalUniformCallback;
    private IntConsumer onLink;
    
    public ShaderProgram() {
        this(ShaderProgram.NULL_INT_CONSUMER);
    }
    
    public ShaderProgram(final IntConsumer onLink) {
        this.shaderObjects = new LinkedHashSet<ShaderObject>();
        this.uniformCache = new UniformCache();
        this.globalUniformCallback = ShaderProgram.NULL_UNIFORM_CONSUMER;
        this.onLink = onLink;
        this.programID = GL20.glCreateProgram();
        if (this.programID == 0) {
            throw new RuntimeException("Unable to create new ShaderProgram! GL Allocation has failed.");
        }
    }
    
    public void attachShader(final ShaderObject shaderObject) {
        if (this.shaderObjects.contains(shaderObject)) {
            throw new IllegalStateException("Unable to attach ShaderObject. Object is already attached!");
        }
        this.shaderObjects.add(shaderObject);
        GL20.glAttachShader(this.programID, shaderObject.shaderID);
        this.isInvalid = true;
    }
    
    public void checkValidation() {
        if (this.isInvalid) {
            this.uniformCache.invalidateCache();
            GL20.glLinkProgram(this.programID);
            this.onLink.accept(this.programID);
            this.shaderObjects.forEach(shaderObject -> shaderObject.onShaderLink(this.programID));
            if (GL20.glGetProgrami(this.programID, 35714) == 0) {
                throw new RuntimeException(String.format("ShaderProgram validation has failed!\n%s", OpenGLUtils.glGetProgramInfoLog(this.programID)));
            }
            this.isInvalid = false;
        }
    }
    
    public void addGlobalUniformCallback(final IUniformCallback callback) {
        this.globalUniformCallback = this.globalUniformCallback.with(callback);
    }
    
    public void useShader() {
        this.useShader(ShaderProgram.NULL_UNIFORM_CONSUMER);
    }
    
    public void useShader(final IUniformCallback callback) {
        this.shaderObjects.forEach(ShaderObject::compileShader);
        this.checkValidation();
        GL20.glUseProgram(this.programID);
        this.shaderObjects.forEach(shaderObject -> shaderObject.onShaderUse(this.uniformCache));
        this.globalUniformCallback.apply(this.uniformCache);
        callback.apply(this.uniformCache);
    }
    
    public void releaseShader() {
        GL20.glUseProgram(0);
    }
    
    static {
        NULL_UNIFORM_CONSUMER = (cache -> {});
        NULL_INT_CONSUMER = (i -> {});
    }
    
    public class UniformCache
    {
        private TIntObjectHashMap<UniformEntry> uniformObjectCache;
        private TObjectIntHashMap<String> uniformLocationCache;
        
        public UniformCache() {
            this.uniformObjectCache = (TIntObjectHashMap<UniformEntry>)new TIntObjectHashMap();
            this.uniformLocationCache = (TObjectIntHashMap<String>)new TObjectIntHashMap();
        }
        
        private void invalidateCache() {
            this.uniformLocationCache.clear();
            this.uniformObjectCache.clear();
        }
        
        private int getUniformLocation(final String name) {
            int uniformLocation;
            if (this.uniformLocationCache.containsKey((Object)name)) {
                uniformLocation = this.uniformLocationCache.get((Object)name);
            }
            else {
                uniformLocation = GL20.glGetUniformLocation(ShaderProgram.this.programID, (CharSequence)name);
                this.uniformLocationCache.put((Object)name, uniformLocation);
            }
            return uniformLocation;
        }
        
        public void glUniform1F(final String location, final float v0) {
            this.glUniformF(location, loc -> GL20.glUniform1f(loc, v0), v0);
        }
        
        public void glUniform2F(final String location, final float v0, final float v1) {
            this.glUniformF(location, loc -> GL20.glUniform2f(loc, v0, v1), v0, v1);
        }
        
        public void glUniform3F(final String location, final float v0, final float v1, final float v2) {
            this.glUniformF(location, loc -> GL20.glUniform3f(loc, v0, v1, v2), v0, v1, v2);
        }
        
        public void glUniform4F(final String location, final float v0, final float v1, final float v2, final float v3) {
            this.glUniformF(location, loc -> GL20.glUniform4f(loc, v0, v1, v2, v3), v0, v1, v2, v3);
        }
        
        private void glUniformF(final String location, final IGLUniformCallback callback, final float... values) {
            this.glUniform(location, UniformEntry.IS_FLOAT, UniformEntry.FloatUniformEntry.NEW, callback, values);
        }
        
        public void glUniform1I(final String location, final int v0) {
            this.glUniformI(location, loc -> GL20.glUniform1i(loc, v0), v0);
        }
        
        public void glUniform2I(final String location, final int v0, final int v1) {
            this.glUniformI(location, loc -> GL20.glUniform2i(loc, v0, v1), v0, v1);
        }
        
        public void glUniform3I(final String location, final int v0, final int v1, final int v2) {
            this.glUniformI(location, loc -> GL20.glUniform3i(loc, v0, v1, v2), v0, v1, v2);
        }
        
        public void glUniform4I(final String location, final int v0, final int v1, final int v2, final int v3) {
            this.glUniformI(location, loc -> GL20.glUniform4i(loc, v0, v1, v2, v3), v0, v1, v2, v3);
        }
        
        private void glUniformI(final String location, final IGLUniformCallback callback, final int... values) {
            this.glUniform(location, UniformEntry.IS_INT, UniformEntry.IntUniformEntry.NEW, callback, values);
        }
        
        public void glUniformMatrix2(final String location, final boolean transpose, final FloatBuffer matrix) {
            this.glUniformMatrix(location, loc -> GL20.glUniformMatrix2(loc, transpose, matrix), transpose, matrix);
        }
        
        public void glUniformMatrix4(final String location, final boolean transpose, final Matrix4 matrix) {
            this.glUniformMatrix(location, loc -> GL20.glUniformMatrix4(loc, transpose, matrix.toFloatBuffer()), transpose, matrix.toFloatBuffer());
        }
        
        public void glUniformMatrix4(final String location, final boolean transpose, final FloatBuffer matrix) {
            this.glUniformMatrix(location, loc -> GL20.glUniformMatrix4(loc, transpose, matrix), transpose, matrix);
        }
        
        public void glUniformMatrix(final String location, final IGLUniformCallback callback, final boolean transpose, final FloatBuffer matrix) {
            this.glUniform(location, UniformEntry.IS_MATRIX, (Function<Object, UniformEntry<Object>>)UniformEntry.MatrixUniformEntry.NEW, callback, ImmutablePair.of((Object)matrix, (Object)transpose));
        }
        
        public void glUniformBoolean(final String location, final boolean value) {
            this.glUniform(location, UniformEntry.IS_BOOLEAN, UniformEntry.BooleanUniformEntry.NEW, loc -> GL20.glUniform1i(loc, (int)(value ? 1 : 0)), value);
        }
        
        private <T> void glUniform(final String location, final Predicate<UniformEntry> isType, final Function<T, UniformEntry<T>> createUniform, final IGLUniformCallback applyCallback, final T value) {
            final int loc = this.getUniformLocation(location);
            boolean update = true;
            if (this.uniformObjectCache.containsKey(loc)) {
                final UniformEntry uniformEntry = (UniformEntry)this.uniformObjectCache.get(loc);
                if (isType.test(uniformEntry)) {
                    update = !uniformEntry.check(value);
                }
            }
            if (update) {
                final UniformEntry<T> entry = createUniform.apply(value);
                applyCallback.apply(loc);
                this.uniformObjectCache.put(loc, (Object)entry);
            }
        }
    }
    
    public abstract static class UniformEntry<T>
    {
        public static Predicate<UniformEntry> IS_INT;
        public static Predicate<UniformEntry> IS_FLOAT;
        public static Predicate<UniformEntry> IS_MATRIX;
        public static Predicate<UniformEntry> IS_BOOLEAN;
        
        public abstract boolean check(final T p0);
        
        static {
            UniformEntry.IS_INT = (uniformEntry -> uniformEntry instanceof IntUniformEntry);
            UniformEntry.IS_FLOAT = (uniformEntry -> uniformEntry instanceof FloatUniformEntry);
            UniformEntry.IS_MATRIX = (uniformEntry -> uniformEntry instanceof MatrixUniformEntry);
            UniformEntry.IS_BOOLEAN = (uniformEntry -> uniformEntry instanceof BooleanUniformEntry);
        }
        
        public static class IntUniformEntry extends UniformEntry<int[]>
        {
            public static Function<int[], UniformEntry<int[]>> NEW;
            private int[] cache;
            
            public IntUniformEntry(final int... cache) {
                this.cache = cache;
            }
            
            @Override
            public boolean check(final int... other) {
                if (this.cache.length != other.length) {
                    return false;
                }
                for (int i = 0; i < this.cache.length; ++i) {
                    if (this.cache[i] != other[i]) {
                        return false;
                    }
                }
                return true;
            }
            
            static {
                IntUniformEntry.NEW = (Function<int[], UniformEntry<int[]>>)IntUniformEntry::new;
            }
        }
        
        public static class FloatUniformEntry extends UniformEntry<float[]>
        {
            public static Function<float[], UniformEntry<float[]>> NEW;
            private float[] cache;
            
            public FloatUniformEntry(final float... cache) {
                this.cache = cache;
            }
            
            @Override
            public boolean check(final float... other) {
                if (this.cache.length != other.length) {
                    return false;
                }
                for (int i = 0; i < this.cache.length; ++i) {
                    if (this.cache[i] != other[i]) {
                        return false;
                    }
                }
                return true;
            }
            
            static {
                FloatUniformEntry.NEW = (Function<float[], UniformEntry<float[]>>)FloatUniformEntry::new;
            }
        }
        
        public static class MatrixUniformEntry extends UniformEntry<Pair<FloatBuffer, Boolean>>
        {
            public static Function<Pair<FloatBuffer, Boolean>, UniformEntry<Pair<FloatBuffer, Boolean>>> NEW;
            FloatBuffer matrix;
            boolean transpose;
            
            public MatrixUniformEntry(final Pair<FloatBuffer, Boolean> other) {
                this.matrix = (FloatBuffer)other.getKey();
                this.transpose = (boolean)other.getValue();
            }
            
            @Override
            public boolean check(final Pair<FloatBuffer, Boolean> other) {
                return this.matrix.equals(other.getKey()) && this.transpose == (boolean)other.getValue();
            }
            
            static {
                MatrixUniformEntry.NEW = (Function<Pair<FloatBuffer, Boolean>, UniformEntry<Pair<FloatBuffer, Boolean>>>)MatrixUniformEntry::new;
            }
        }
        
        public static class BooleanUniformEntry extends UniformEntry<Boolean>
        {
            public static Function<Boolean, UniformEntry<Boolean>> NEW;
            private boolean bool;
            
            public BooleanUniformEntry(final boolean bool) {
                this.bool = bool;
            }
            
            @Override
            public boolean check(final Boolean other) {
                return this.bool == other;
            }
            
            static {
                BooleanUniformEntry.NEW = (Function<Boolean, UniformEntry<Boolean>>)BooleanUniformEntry::new;
            }
        }
    }
    
    @FunctionalInterface
    public interface IUniformCallback
    {
        void apply(final UniformCache p0);
        
        default IUniformCallback with(final IUniformCallback callback) {
            return cache -> {
                this.apply(cache);
                callback.apply(cache);
            };
        }
    }
    
    private interface IGLUniformCallback
    {
        void apply(final int p0);
    }
}
