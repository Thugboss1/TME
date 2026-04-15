// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.yeast;

import java.util.HashMap;
import java.util.Date;
import java.util.Map;

public final class Yeast
{
    private static char[] alphabet;
    private static int length;
    private static int seed;
    private static String prev;
    private static Map<Character, Integer> map;
    
    private Yeast() {
    }
    
    public static String encode(final long num) {
        final StringBuilder encoded = new StringBuilder();
        long dividedNum = num;
        do {
            encoded.insert(0, Yeast.alphabet[(int)(dividedNum % Yeast.length)]);
            dividedNum /= Yeast.length;
        } while (dividedNum > 0L);
        return encoded.toString();
    }
    
    public static long decode(final String str) {
        long decoded = 0L;
        for (final char c : str.toCharArray()) {
            decoded = decoded * Yeast.length + Yeast.map.get(c);
        }
        return decoded;
    }
    
    public static String yeast() {
        final String now = encode(new Date().getTime());
        if (!now.equals(Yeast.prev)) {
            Yeast.seed = 0;
            return Yeast.prev = now;
        }
        return now + "." + encode(Yeast.seed++);
    }
    
    static {
        Yeast.alphabet = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".toCharArray();
        Yeast.length = Yeast.alphabet.length;
        Yeast.seed = 0;
        Yeast.map = new HashMap<Character, Integer>(Yeast.length);
        for (int i = 0; i < Yeast.length; ++i) {
            Yeast.map.put(Yeast.alphabet[i], i);
        }
    }
}
