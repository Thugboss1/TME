// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import java.io.BufferedReader;

public class BufferedReaderUtils
{
    public static void forEachLine(final BufferedReader reader, final IIntent intent) {
        try {
            for (String ln = reader.readLine(); ln != null; ln = reader.readLine()) {
                intent.run(0, ln);
            }
        }
        catch (final Throwable t) {}
    }
}
