// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.nashorn;

import javax.annotation.Nonnull;

public class JSCallbackInfo
{
    public final Object returned;
    public final boolean functionExists;
    public final boolean callSuccessful;
    public final Throwable error;
    
    public JSCallbackInfo(final Object returned) {
        this.returned = returned;
        this.functionExists = true;
        this.callSuccessful = true;
        this.error = null;
    }
    
    public JSCallbackInfo(final boolean functionExists, final boolean callSuccessful, @Nonnull final Throwable e) {
        this.returned = null;
        this.functionExists = functionExists;
        this.callSuccessful = callSuccessful;
        this.error = e;
    }
    
    @Override
    public String toString() {
        return "JSCallbackInfo{returned=" + this.returned + ", functionExists=" + this.functionExists + ", callSuccessful=" + this.callSuccessful + ", error=" + this.error + '}';
    }
}
