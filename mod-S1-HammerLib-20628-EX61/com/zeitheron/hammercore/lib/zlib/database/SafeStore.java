// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.database;

import java.security.SecureRandom;
import java.util.Arrays;

public class SafeStore
{
    private final byte[] store;
    
    public SafeStore(final byte[] store) {
        this.store = store;
    }
    
    public boolean matches(final byte[] contents) {
        return this.equals(of(contents, this.store.length));
    }
    
    public boolean matches(final CharSequence contents) {
        return this.matches(((Object)contents + "").getBytes());
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof SafeStore && Arrays.equals(((SafeStore)a).store, this.store);
    }
    
    public static SafeStore of(final CharSequence contents) {
        return of(((Object)contents + "").getBytes());
    }
    
    public static SafeStore of(final byte[] contents) {
        return of(contents, 32);
    }
    
    public static SafeStore of(final CharSequence contents, final int storeLen) {
        return of(((Object)contents + "").getBytes(), storeLen);
    }
    
    public static SafeStore of(final byte[] contents, final int storeLen) {
        final SecureRandom rand = new SecureRandom(contents);
        final byte[] data = new byte[storeLen];
        rand.nextBytes(data);
        return new SafeStore(data);
    }
}
