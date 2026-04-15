// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io;

import java.io.OutputStream;
import java.io.PrintStream;

public class PrintStreamHelper
{
    public static PrintStream merge(final PrintStream... streams) {
        return new PrintStream(new MultiOutputStream((OutputStream[])streams));
    }
}
