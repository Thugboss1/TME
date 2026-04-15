// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Bits
{
    private static final int MAX_BYTE = 255;
    private static final int MAX_SHORT = 65535;
    private static final long MAX_INT = 4294967295L;
    
    public static boolean getFlag(final int flags, final int flag) {
        return (flags & flag) != 0x0;
    }
    
    public static int setFlag(final int flags, final int flag, final boolean v) {
        if (v) {
            return flags | flag;
        }
        return flags & ~flag;
    }
    
    public static int toInt(final boolean[] b) {
        int d = 0;
        for (int i = 0; i < b.length; ++i) {
            d |= (b[i] ? 1 : 0) << i;
        }
        return d;
    }
    
    public static void toBool(final boolean[] b, final int d) {
        for (int j = 0; j < b.length; ++j) {
            b[j] = ((d >> j & 0x1) == 0x1);
        }
    }
    
    public static long intsToLong(final int a, final int b) {
        return (long)a << 32 | ((long)b & 0xFFFFFFFFL);
    }
    
    public static int intFromLongA(final long l) {
        return (int)(l >> 32);
    }
    
    public static int intFromLongB(final long l) {
        return (int)l;
    }
    
    public static int shortsToInt(final int a, final int b) {
        return (short)a << 16 | ((short)b & 0xFFFF);
    }
    
    public static short shortFromIntA(final int i) {
        return (short)(i >> 16);
    }
    
    public static short shortFromIntB(final int i) {
        return (short)(i & 0xFFFF);
    }
    
    public static short bytesToShort(final int a, final int b) {
        return (short)((a & 0xFF) << 8 | (b & 0xFF));
    }
    
    public static byte byteFromShortA(final short s) {
        return (byte)(s >> 8 & 0xFF);
    }
    
    public static byte byteFromShortB(final short s) {
        return (byte)(s & 0xFF);
    }
    
    public static int toUShort(final byte[] b, final int off) {
        final int ch1 = b[off] & 0xFF;
        final int ch2 = b[off + 1] & 0xFF;
        return (ch1 << 8) + ch2;
    }
    
    public static int toInt(final byte[] b, final int off) {
        final int ch1 = b[off] & 0xFF;
        final int ch2 = b[off + 1] & 0xFF;
        final int ch3 = b[off + 2] & 0xFF;
        final int ch4 = b[off + 3] & 0xFF;
        return (ch1 << 24) + (ch2 << 16) + (ch3 << 8) + ch4;
    }
    
    public static long toLong(final byte[] b, final int off) {
        return ((long)b[off] << 56) + ((long)(b[off + 1] & 0xFF) << 48) + ((long)(b[off + 2] & 0xFF) << 40) + ((long)(b[off + 3] & 0xFF) << 32) + ((long)(b[off + 4] & 0xFF) << 24) + ((b[off + 5] & 0xFF) << 16) + ((b[off + 6] & 0xFF) << 8) + (b[off + 7] & 0xFF);
    }
    
    public static UUID toUUID(final byte[] b, final int off) {
        final long msb = toLong(b, off);
        final long lsb = toLong(b, off + 8);
        return new UUID(msb, lsb);
    }
    
    public static List<UUID> toUUIDList(final byte[] b) {
        if (b.length == 0) {
            return Collections.emptyList();
        }
        final List<UUID> list = new ArrayList<UUID>(b.length / 16);
        for (int i = 0; i < b.length; i += 16) {
            list.add(toUUID(b, i));
        }
        return list;
    }
    
    public static void fromUShort(final byte[] b, final int off, final int v) {
        b[off] = (byte)(v >>> 8);
        b[off + 1] = (byte)v;
    }
    
    public static void fromInt(final byte[] b, final int off, final int v) {
        b[off] = (byte)(v >>> 24);
        b[off + 1] = (byte)(v >>> 16);
        b[off + 2] = (byte)(v >>> 8);
        b[off + 3] = (byte)v;
    }
    
    public static void fromLong(final byte[] b, final int off, final long v) {
        b[off] = (byte)(v >>> 56);
        b[off + 1] = (byte)(v >>> 48);
        b[off + 2] = (byte)(v >>> 40);
        b[off + 3] = (byte)(v >>> 32);
        b[off + 4] = (byte)(v >>> 24);
        b[off + 5] = (byte)(v >>> 16);
        b[off + 6] = (byte)(v >>> 8);
        b[off + 7] = (byte)v;
    }
    
    public static void fromUUID(final byte[] b, final int off, final UUID uuid) {
        fromLong(b, off, uuid.getMostSignificantBits());
        fromLong(b, off + 8, uuid.getLeastSignificantBits());
    }
    
    public static byte[] fromUUIDList(final Collection<UUID> c) {
        final byte[] b = new byte[c.size() * 16];
        int idx = 0;
        for (final UUID id : c) {
            fromUUID(b, idx, id);
            idx += 16;
        }
        return b;
    }
}
