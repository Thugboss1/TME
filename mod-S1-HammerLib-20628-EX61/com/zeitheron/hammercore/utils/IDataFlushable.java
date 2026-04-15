// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.lang.reflect.Constructor;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;

public interface IDataFlushable
{
    void load(final DataInputStream p0) throws IOException;
    
    void save(final DataOutputStream p0) throws IOException;
    
    public static class IO
    {
        public static IDataFlushable readFlushable(final DataInputStream in) throws IOException, ClassNotFoundException {
            final byte[] buf = new byte[in.readShort()];
            in.readFully(buf);
            try {
                final Constructor<? extends IDataFlushable> data = (Constructor<? extends IDataFlushable>)Class.forName(new String(buf)).getConstructor((Class<?>[])new Class[0]);
                data.setAccessible(true);
                final IDataFlushable fl = (IDataFlushable)data.newInstance(new Object[0]);
                fl.load(in);
                return fl;
            }
            catch (final SecurityException | ReflectiveOperationException | IllegalArgumentException e) {
                throw new IOException(e);
            }
        }
        
        public static void writeFlushable(final DataOutputStream out, final IDataFlushable fl) throws IOException {
            final byte[] buf = fl.getClass().getName().getBytes();
            out.writeShort(buf.length);
            out.write(buf);
            fl.save(out);
        }
        
        public static void writeStringB(final DataOutputStream dos, final String str) throws IOException {
            final byte[] data = str.getBytes();
            if (data.length > 127) {
                return;
            }
            dos.writeByte(data.length);
            dos.write(data);
        }
        
        public static void writeStringS(final DataOutputStream dos, final String str) throws IOException {
            final byte[] data = str.getBytes();
            if (data.length > 32767) {
                return;
            }
            dos.writeShort(data.length);
            dos.write(data);
        }
        
        public static void writeString(final DataOutputStream dos, final String str) throws IOException {
            final byte[] data = str.getBytes();
            dos.writeInt(data.length);
            dos.write(data);
        }
        
        public static String readStringB(final DataInputStream dis) throws IOException {
            final byte[] buf = new byte[dis.readByte()];
            dis.readFully(buf);
            return new String(buf);
        }
        
        public static String readStringS(final DataInputStream dis) throws IOException {
            final byte[] buf = new byte[dis.readShort()];
            dis.readFully(buf);
            return new String(buf);
        }
        
        public static String readString(final DataInputStream dis) throws IOException {
            final byte[] buf = new byte[dis.readInt()];
            dis.readFully(buf);
            return new String(buf);
        }
    }
}
