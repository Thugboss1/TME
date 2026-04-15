// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.ArrayList;
import com.google.common.base.Stopwatch;
import com.zeitheron.hammercore.HammerCore;

public class Symbols
{
    private static final transient char[] chars;
    
    public static Character getSymbolForNum(final Integer curr) {
        return new Character(Symbols.chars[curr % Symbols.chars.length]);
    }
    
    public static String convert(final String chars) {
        String m = "";
        for (int i = 0; i < chars.length(); ++i) {
            if (chars.charAt(i) == ' ') {
                m += " ";
            }
            else {
                m = m + "" + getSymbolForNum(Math.abs(i * chars.length() + chars.hashCode() * chars.hashCode()));
            }
        }
        return m;
    }
    
    static {
        HammerCore.LOG.info("[SYMBOLS] Loading symbols...");
        final Stopwatch t = Stopwatch.createStarted();
        final List<Character> charS = new ArrayList<Character>();
        for (int i = 13312; i < 20415; ++i) {
            charS.add((char)i);
        }
        chars = new char[charS.size()];
        for (int ind = 0; ind < Symbols.chars.length; ++ind) {
            Symbols.chars[ind] = charS.get(ind);
        }
        t.stop();
        HammerCore.LOG.info("[SYMBOLS] Loaded " + charS.size() + " symbols in " + t.elapsed(TimeUnit.MILLISECONDS) + " ms");
    }
}
