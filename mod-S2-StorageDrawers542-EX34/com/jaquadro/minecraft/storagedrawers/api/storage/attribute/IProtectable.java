// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage.attribute;

import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;
import java.util.UUID;

public interface IProtectable
{
    UUID getOwner();
    
    boolean setOwner(final UUID p0);
    
    ISecurityProvider getSecurityProvider();
    
    boolean setSecurityProvider(final ISecurityProvider p0);
}
