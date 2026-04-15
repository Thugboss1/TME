// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import net.minecraftforge.fml.common.event.FMLStateEvent;

public interface IInitListener
{
    void onInitStep(final Step p0, final FMLStateEvent p1);
    
    public enum Step
    {
        PRE_INIT, 
        INIT, 
        POST_INIT;
    }
}
