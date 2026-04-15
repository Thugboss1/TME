// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api;

import com.jaquadro.minecraft.storagedrawers.api.registry.IWailaRegistry;
import com.jaquadro.minecraft.storagedrawers.api.registry.IRenderRegistry;

public interface IStorageDrawersApi
{
    IRenderRegistry renderRegistry();
    
    IWailaRegistry wailaRegistry();
}
