// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render.shader;

import org.lwjgl.opengl.GL20;
import java.util.Objects;
import org.lwjgl.BufferUtils;
import javax.annotation.Nullable;
import java.util.function.Supplier;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.Matrix4f;
import net.minecraft.util.math.Vec3i;
import io.github.phantamanta44.libnine.util.math.Vec2i;
import org.lwjgl.util.vector.Quaternion;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec2f;

public class UniformType<T, C>
{
    public static final UniformType<Float, Void> FLOAT;
    public static final UniformType<Vec2f, Void> FLOAT2;
    public static final UniformType<Vec3d, Void> FLOAT3;
    public static final UniformType<Quaternion, Void> FLOAT4;
    public static final UniformType<Integer, Void> INT;
    public static final UniformType<Vec2i, Void> INT2;
    public static final UniformType<Vec3i, Void> INT3;
    public static final UniformType<Matrix4f, FloatBuffer> MAT4;
    private final UniformWriter<T, C> writer;
    @Nullable
    private final Supplier<C> contextFactory;
    
    public UniformType(final UniformWriter<T, C> writer, @Nullable final Supplier<C> contextFactory) {
        this.writer = writer;
        this.contextFactory = contextFactory;
    }
    
    public UniformType(final UniformWriter<T, C> writer) {
        this(writer, null);
    }
    
    @Nullable
    public C generateContext() {
        return (this.contextFactory != null) ? this.contextFactory.get() : null;
    }
    
    public void set(final int location, final T value, @Nullable final C context) {
        this.writer.write(location, value, context);
    }
    
    static {
        FLOAT = new UniformType<Float, Void>((l, v, c) -> GL20.glUniform1f(l, (float)v));
        FLOAT2 = new UniformType<Vec2f, Void>((l, v, c) -> GL20.glUniform2f(l, v.field_189982_i, v.field_189983_j));
        FLOAT3 = new UniformType<Vec3d, Void>((l, v, c) -> GL20.glUniform3f(l, (float)v.field_72450_a, (float)v.field_72448_b, (float)v.field_72449_c));
        FLOAT4 = new UniformType<Quaternion, Void>((l, v, c) -> GL20.glUniform4f(l, v.x, v.y, v.z, v.w));
        INT = new UniformType<Integer, Void>((l, v, c) -> GL20.glUniform1i(l, (int)v));
        INT2 = new UniformType<Vec2i, Void>((l, v, c) -> GL20.glUniform2i(l, v.getX(), v.getY()));
        INT3 = new UniformType<Vec3i, Void>((l, v, c) -> GL20.glUniform3i(l, v.func_177958_n(), v.func_177956_o(), v.func_177952_p()));
        MAT4 = new UniformType<Matrix4f, FloatBuffer>((l, v, c) -> {
            Objects.requireNonNull(c);
            c.position(0);
            c.put(v.m00);
            c.put(v.m01);
            c.put(v.m02);
            c.put(v.m03);
            c.put(v.m10);
            c.put(v.m11);
            c.put(v.m12);
            c.put(v.m13);
            c.put(v.m20);
            c.put(v.m21);
            c.put(v.m22);
            c.put(v.m23);
            c.put(v.m30);
            c.put(v.m31);
            c.put(v.m32);
            c.put(v.m33);
            GL20.glUniformMatrix4(l, true, c);
        }, () -> BufferUtils.createFloatBuffer(16));
    }
    
    @FunctionalInterface
    public interface UniformWriter<T, C>
    {
        void write(final int p0, final T p1, @Nullable final C p2);
    }
}
