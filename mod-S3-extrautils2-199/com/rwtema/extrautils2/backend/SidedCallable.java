// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.ExtraUtils2;
import java.util.concurrent.Callable;

public abstract class SidedCallable<V> implements Callable<V>
{
    @Override
    public V call() throws Exception {
        return this.callUnchecked();
    }
    
    public V callUnchecked() {
        return ExtraUtils2.proxy.call(this);
    }
    
    @SideOnly(Side.CLIENT)
    public abstract V callClient();
    
    @SideOnly(Side.SERVER)
    public abstract V callServer();
}
