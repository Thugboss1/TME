// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.data;

import java.io.IOException;
import io.netty.handler.codec.EncoderException;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.DataInput;

public class MCDataInputWrapper implements MCDataInput
{
    private DataInput input;
    
    public MCDataInputWrapper(final DataInput input) {
        this.input = input;
    }
    
    public MCDataInputWrapper(final InputStream input) {
        this.input = new DataInputStream(input);
    }
    
    @Override
    public long readLong() {
        try {
            return this.input.readLong();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public int readInt() {
        try {
            return this.input.readInt();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public short readShort() {
        try {
            return this.input.readShort();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public int readUShort() {
        try {
            return this.input.readUnsignedShort();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public byte readByte() {
        try {
            return this.input.readByte();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public short readUByte() {
        try {
            return (short)this.input.readUnsignedByte();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public double readDouble() {
        try {
            return this.input.readDouble();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public float readFloat() {
        try {
            return this.input.readFloat();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public boolean readBoolean() {
        try {
            return this.input.readBoolean();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public char readChar() {
        try {
            return this.input.readChar();
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
    
    @Override
    public byte[] readArray(final int length) {
        try {
            final byte[] bytes = new byte[length];
            this.input.readFully(bytes);
            return bytes;
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
}
