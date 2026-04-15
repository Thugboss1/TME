// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

public class OnetimeCaller
{
    private Runnable call;
    
    public static OnetimeCaller of(final Runnable r) {
        return new OnetimeCaller(r);
    }
    
    public OnetimeCaller(final Runnable run) {
        this.call = run;
    }
    
    public void call() {
        if (this.call != null) {
            this.call.run();
        }
        this.call = null;
    }
}
