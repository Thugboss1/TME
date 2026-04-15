// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.concurrent.atomic.AtomicBoolean;

public class InitFlag
{
    private AtomicBoolean flag;
    
    public InitFlag() {
        this.flag = new AtomicBoolean();
    }
    
    public boolean init() {
        final AtomicBoolean flag = this.flag;
        if (flag == null || flag.get() || !flag.compareAndSet(false, true)) {
            return true;
        }
        this.flag = null;
        return true;
    }
}
