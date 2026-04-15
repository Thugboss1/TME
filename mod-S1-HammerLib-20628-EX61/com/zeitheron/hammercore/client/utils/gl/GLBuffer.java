// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.gl;

import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import com.zeitheron.hammercore.utils.base.Cast;
import sun.nio.ch.DirectBuffer;
import org.lwjgl.BufferUtils;
import java.nio.FloatBuffer;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL15;

public class GLBuffer
{
    public final int buffer;
    private boolean disposed;
    public int drawType;
    public int bufferKind;
    
    public GLBuffer() {
        this.disposed = false;
        this.drawType = 35040;
        this.bufferKind = 35345;
        this.buffer = RenderUtil.glTask(() -> GL15.glGenBuffers());
        this.disposed = false;
    }
    
    private void dispose() {
        if (this.disposed) {
            return;
        }
        RenderUtil.glTaskAsync(() -> GL15.glDeleteBuffers(this.buffer));
        this.disposed = true;
    }
    
    public void bindBuffer() {
        GL15.glBindBuffer(this.bufferKind, this.buffer);
    }
    
    public void bufferData(final FloatBuffer data) {
        RenderUtil.glTask(() -> {
            this.bindBuffer();
            GL15.glBufferData(this.bufferKind, data, this.drawType);
        });
    }
    
    public <T extends IGLWritable> void bufferData(final T... writables) {
        final int size = writables[0].getFloatSize() * writables.length;
        final FloatBuffer buf = BufferUtils.createFloatBuffer(size);
        for (final T w : writables) {
            w.writeFloats(buf::put);
        }
        buf.flip();
        this.bufferData(buf);
        if (buf instanceof DirectBuffer) {
            final DirectBuffer db = (DirectBuffer)buf;
            if (db.cleaner() != null) {
                db.cleaner().clean();
            }
            else {
                Cast.optionally(db.attachment(), DirectBuffer.class).ifPresent(b2 -> {
                    if (b2.cleaner() != null) {
                        b2.cleaner().clean();
                    }
                });
            }
        }
    }
    
    public void bindToShader(final int program, final int blockBinding, final String bufBlockName) {
        GL31.glUniformBlockBinding(program, GL31.glGetUniformBlockIndex(program, (CharSequence)bufBlockName), blockBinding);
        GL30.glBindBufferBase(this.bufferKind, 0, this.buffer);
    }
    
    @Override
    protected void finalize() throws Throwable {
        this.dispose();
        super.finalize();
    }
}
