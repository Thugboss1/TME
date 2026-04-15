// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.timeline;

public interface IAnimationHandler
{
    void loop(final boolean p0);
    
    void play();
    
    void pause();
    
    void stop();
    
    void set(final int p0);
    
    int get();
}
