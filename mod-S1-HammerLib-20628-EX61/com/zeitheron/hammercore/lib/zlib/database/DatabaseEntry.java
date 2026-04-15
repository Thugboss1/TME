// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.database;

import java.io.ObjectStreamException;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.security.SecureRandom;
import java.util.Arrays;
import java.io.Serializable;

public class DatabaseEntry implements Serializable
{
    private static final long serialVersionUID = 4272837444934151609L;
    byte[] data;
    EnumDBType type;
    
    public DatabaseEntry(final byte[] data, final EnumDBType type) {
        this.type = type;
        if (type == EnumDBType.KEY_VALUE) {
            this.data = data;
        }
        else if (type == EnumDBType.MATCHER) {
            this.data = recode(data, data.length);
        }
    }
    
    public DatabaseEntry(final byte[] data, final byte[] code, final EnumDBType type) {
        if (type != EnumDBType.KEY_VALUE) {
            throw new UnsupportedOperationException("Cannot create db with key and value of type " + type.ordinal());
        }
        this.type = type;
        this.set(data, code);
    }
    
    public byte[] get(byte[] code) {
        if (this.type != EnumDBType.KEY_VALUE) {
            throw new UnsupportedOperationException("Cannot obtain data in db of type " + this.type.ordinal());
        }
        code = recode(code, this.data.length);
        final byte[] decr = new byte[this.data.length];
        for (int i = 0; i < this.data.length; ++i) {
            decr[i] = (byte)(this.data[i] - code[i]);
        }
        return decr;
    }
    
    public String get(final String code) {
        return new String(this.get(code.getBytes()));
    }
    
    public void set(final byte[] data, byte[] code) {
        if (this.type != EnumDBType.KEY_VALUE) {
            throw new UnsupportedOperationException("Cannot set data in db of type " + this.type.ordinal());
        }
        code = recode(code, data.length);
        this.data = new byte[data.length];
        for (int i = 0; i < data.length; ++i) {
            this.data[i] = (byte)(data[i] + code[i]);
        }
    }
    
    public void set(final String data, final String code) {
        this.set(data.getBytes(), code.getBytes());
    }
    
    public boolean matches(byte[] data) {
        if (this.type != EnumDBType.MATCHER) {
            throw new UnsupportedOperationException("Cannot compare data in db of type " + this.type.ordinal());
        }
        if (data.length != this.data.length) {
            return false;
        }
        data = recode(data, this.data.length);
        return Arrays.equals(data, this.data);
    }
    
    public boolean matches(final String data) {
        return this.matches(data.getBytes());
    }
    
    private static byte[] recode(final byte[] key, final int size) {
        final SecureRandom coder = new SecureRandom(key);
        final byte[] buf = new byte[size];
        coder.nextBytes(buf);
        return buf;
    }
    
    private void writeObject(final ObjectOutputStream out) throws IOException {
        out.writeInt(this.type.ordinal());
        out.writeObject(this.data);
    }
    
    private void readObject(final ObjectInputStream in) throws IOException, ClassNotFoundException {
        this.type = EnumDBType.values()[in.readInt()];
        this.data = (byte[])in.readObject();
    }
    
    private void readObjectNoData() throws ObjectStreamException {
    }
}
