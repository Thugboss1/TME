// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.database;

import java.util.BitSet;
import java.security.SecureRandom;
import java.util.Iterator;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.io.DataOutputStream;
import java.util.function.Supplier;
import java.util.Map;

public class CheckingDatabase
{
    public Map<String, byte[]> data;
    private Supplier<DataOutputStream> dos;
    
    public CheckingDatabase setAutoSave(final Supplier<DataOutputStream> dos) {
        this.dos = dos;
        return this;
    }
    
    public CheckingDatabase() {
        this.data = new HashMap<String, byte[]>();
        this.dos = null;
    }
    
    public CheckingDatabase(final InputStream in) throws IOException {
        this((in instanceof DataInputStream) ? ((DataInputStream)in) : new DataInputStream(new GZIPInputStream(in)));
    }
    
    public CheckingDatabase(final DataInputStream d) throws IOException {
        this.data = new HashMap<String, byte[]>();
        this.dos = null;
        for (int entries = d.readInt(), i = 0; i < entries; ++i) {
            final TwoTuple<String, byte[]> t = readEntry(d);
            this.data.put(t.get1(), t.get2());
        }
    }
    
    public boolean matches(final String key, final byte[] password) {
        return this.data.containsKey(key) && new String(translate(this.data.get(key), password)).trim().equals(key);
    }
    
    public boolean isRegistered(final String key) {
        return this.data.containsKey(key);
    }
    
    public boolean register(final String key, final byte[] password) {
        if (this.data.containsKey(key)) {
            return false;
        }
        this.data.put(key, translate((key + "  ").getBytes(), password));
        this.autosave();
        return true;
    }
    
    public void autosave() {
        new Thread(() -> {
            if (this.dos != null) {
                DataOutputStream d = null;
                try {
                    d = this.dos.get();
                    if (d != null) {
                        this.save(d);
                    }
                }
                catch (final IOException e) {
                    e.printStackTrace();
                    if (d != null) {
                        try {
                            d.close();
                        }
                        catch (final IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                finally {
                    if (d != null) {
                        try {
                            d.close();
                        }
                        catch (final IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
            }
        }).start();
    }
    
    public boolean remove(final String key, final byte[] password) {
        if (this.matches(key, password)) {
            final boolean removed = this.data.remove(key) != null;
            if (removed) {
                this.autosave();
            }
            return removed;
        }
        return false;
    }
    
    public void save(final DataOutputStream d) throws IOException {
        d.writeInt(this.data.size());
        for (final String key : this.data.keySet()) {
            writeEntry(d, key, this.data.get(key));
        }
    }
    
    public static byte[] translate(final byte[] data, final byte[] seed) {
        final SecureRandom r = new SecureRandom();
        r.setSeed(seed);
        final BitSet bits = BitSet.valueOf(data);
        for (int i = 0; i < bits.length(); ++i) {
            final boolean bit = bits.get(i);
            if (r.nextBoolean()) {
                bits.set(i, !bit);
            }
        }
        return bits.toByteArray();
    }
    
    public static TwoTuple<String, byte[]> readEntry(final DataInputStream d) throws IOException {
        final byte[] b1 = new byte[d.readShort()];
        d.readFully(b1);
        final byte[] b2 = new byte[d.readShort()];
        d.readFully(b2);
        return new TwoTuple<String, byte[]>(new String(b1), b2);
    }
    
    public static void writeEntry(final DataOutputStream d, final String key, final byte[] encrypted) throws IOException {
        final byte[] k = key.getBytes();
        d.writeShort(k.length);
        d.write(k);
        d.writeShort(encrypted.length);
        d.write(encrypted);
    }
}
