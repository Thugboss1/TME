// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.ResourceLocation;

public class DLResourceLocation extends ResourceLocation
{
    private final String url;
    public volatile int width;
    public volatile int height;
    public volatile boolean sizeSet;
    public volatile boolean dlFailed;
    public volatile boolean dlFinished;
    public boolean lastCheckStatus;
    
    public DLResourceLocation(final String resourceDomainIn, final String url) {
        super(resourceDomainIn, url);
        this.width = 0;
        this.height = 0;
        this.sizeSet = false;
        this.dlFailed = false;
        this.dlFinished = false;
        this.lastCheckStatus = false;
        this.url = url;
    }
    
    public boolean dlStateChanged() {
        return this.dlFinished && !this.lastCheckStatus && (this.lastCheckStatus = true);
    }
}
