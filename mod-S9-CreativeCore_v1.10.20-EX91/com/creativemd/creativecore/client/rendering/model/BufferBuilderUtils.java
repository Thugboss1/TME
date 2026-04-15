// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.apache.logging.log4j.LogManager;
import java.nio.FloatBuffer;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.util.math.MathHelper;
import java.nio.IntBuffer;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.client.renderer.BufferBuilder;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import org.apache.logging.log4j.Logger;

public class BufferBuilderUtils
{
    private static final Logger LOGGER;
    public static Field byteBufferField;
    public static Field rawIntBufferField;
    public static Field rawFloatBufferField;
    public static Field rawShortBufferField;
    public static Field vertexCountField;
    public static Method growBuffer;
    private static Field quadSpritesField;
    private static Field quadSpritesPrevField;
    
    public static void growBuffer(final BufferBuilder builder, final int size) {
        try {
            BufferBuilderUtils.growBuffer.invoke(builder, size);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e1) {
            e1.printStackTrace();
        }
    }
    
    public static void growBufferSmall(final BufferBuilder builder, final int size) {
        try {
            final ByteBuffer oldByteBuffer = builder.func_178966_f();
            final IntBuffer intBuffer = (IntBuffer)BufferBuilderUtils.rawIntBufferField.get(builder);
            if (MathHelper.func_154354_b(size, 4) / 4 > intBuffer.remaining() || BufferBuilderUtils.vertexCountField.getInt(builder) * builder.func_178973_g().func_177338_f() + size > oldByteBuffer.capacity()) {
                final int i = oldByteBuffer.capacity();
                final int j = i + size;
                final int k = intBuffer.position();
                final ByteBuffer byteBuffer = GLAllocation.func_74524_c(j);
                oldByteBuffer.position(0);
                byteBuffer.put(oldByteBuffer);
                byteBuffer.rewind();
                BufferBuilderUtils.byteBufferField.set(builder, byteBuffer);
                FloatBuffer floatBuffer = byteBuffer.asFloatBuffer();
                if (!FMLClientHandler.instance().hasOptifine()) {
                    floatBuffer = floatBuffer.asReadOnlyBuffer();
                }
                BufferBuilderUtils.rawFloatBufferField.set(builder, floatBuffer);
                BufferBuilderUtils.rawIntBufferField.set(builder, byteBuffer.asIntBuffer());
                ((IntBuffer)BufferBuilderUtils.rawIntBufferField.get(builder)).position(k);
                BufferBuilderUtils.rawShortBufferField.set(builder, byteBuffer.asShortBuffer());
                ((ShortBuffer)BufferBuilderUtils.rawShortBufferField.get(builder)).position(k << 1);
            }
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    private static int getBufferQuadSize(final BufferBuilder builder) {
        try {
            return ((IntBuffer)BufferBuilderUtils.rawIntBufferField.get(builder)).capacity() * 4 / (builder.func_178973_g().func_181719_f() * 4);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static int getBufferSize(final BufferBuilder builder) {
        return builder.func_178973_g().func_181719_f() * builder.func_178989_h();
    }
    
    public static int get(final BufferBuilder builder, final int index) {
        try {
            return ((IntBuffer)BufferBuilderUtils.rawIntBufferField.get(builder)).get(index);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public static void addVertexDataSmall(final BufferBuilder builder, final int[] vertexData) {
        growBufferSmall(builder, vertexData.length * 4 + builder.func_178973_g().func_177338_f());
        try {
            final IntBuffer intBuffer = (IntBuffer)BufferBuilderUtils.rawIntBufferField.get(builder);
            intBuffer.position(getBufferSize(builder));
            intBuffer.put(vertexData);
            BufferBuilderUtils.vertexCountField.setInt(builder, BufferBuilderUtils.vertexCountField.getInt(builder) + vertexData.length / builder.func_178973_g().func_181719_f());
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    public static void addBuffer(final BufferBuilder buffer, final BufferBuilder toAdd) {
        final int size = toAdd.func_178973_g().func_181719_f() * toAdd.func_178989_h();
        try {
            final IntBuffer rawIntBuffer = (IntBuffer)BufferBuilderUtils.rawIntBufferField.get(toAdd);
            rawIntBuffer.rewind();
            rawIntBuffer.limit(size);
            final IntBuffer chunkIntBuffer = (IntBuffer)BufferBuilderUtils.rawIntBufferField.get(buffer);
            chunkIntBuffer.position(getBufferSize(buffer));
            chunkIntBuffer.put(rawIntBuffer);
            BufferBuilderUtils.vertexCountField.setInt(buffer, buffer.func_178989_h() + toAdd.func_178989_h());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        LOGGER = LogManager.getLogger();
        BufferBuilderUtils.byteBufferField = ReflectionHelper.findField((Class)BufferBuilder.class, new String[] { "byteBuffer", "field_179001_a" });
        BufferBuilderUtils.rawIntBufferField = ReflectionHelper.findField((Class)BufferBuilder.class, new String[] { "rawIntBuffer", "field_178999_b" });
        BufferBuilderUtils.rawFloatBufferField = ReflectionHelper.findField((Class)BufferBuilder.class, new String[] { "rawFloatBuffer", "field_179000_c" });
        BufferBuilderUtils.rawShortBufferField = ReflectionHelper.findField((Class)BufferBuilder.class, new String[] { "rawShortBuffer", "field_181676_c" });
        BufferBuilderUtils.vertexCountField = ReflectionHelper.findField((Class)BufferBuilder.class, new String[] { "vertexCount", "field_178997_d" });
        BufferBuilderUtils.growBuffer = ReflectionHelper.findMethod((Class)BufferBuilder.class, "growBuffer", "func_181670_b", new Class[] { Integer.TYPE });
        if (FMLClientHandler.instance().hasOptifine()) {
            BufferBuilderUtils.quadSpritesField = ReflectionHelper.findField((Class)BufferBuilder.class, new String[] { "quadSprites", "quadSprites" });
            BufferBuilderUtils.quadSpritesPrevField = ReflectionHelper.findField((Class)BufferBuilder.class, new String[] { "quadSpritesPrev", "quadSpritesPrev" });
        }
    }
}
