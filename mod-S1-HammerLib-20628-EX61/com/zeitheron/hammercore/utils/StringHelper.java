// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.util.UUID;

public class StringHelper
{
    public static String insertChar(final String str, final int at, final char c) {
        return str.substring(0, at) + c + str.substring(at);
    }
    
    public static String trimUUID(final UUID uuid) {
        return uuid.toString().replaceAll("-", "");
    }
    
    public static UUID untrimUUID(final String uuid) {
        String untrimmed = insertChar(uuid, 8, '-');
        untrimmed = insertChar(untrimmed, 13, '-');
        untrimmed = insertChar(untrimmed, 18, '-');
        untrimmed = insertChar(untrimmed, 23, '-');
        return UUID.fromString(untrimmed);
    }
}
