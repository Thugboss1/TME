// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.hardwareinfo;

import oshi.SystemInfo;

public final class Hardware
{
    public long getMemory() {
        return new SystemInfo().getHardware().getMemory().getTotal();
    }
    
    public static long bytesToMb(final long bytes) {
        return bytes / 1024L / 1024L;
    }
}
