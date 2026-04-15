// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.gl;

public interface IGLWritable
{
    int getFloatSize();
    
    void writeFloats(final IGLBufferStream<Float> p0);
}
