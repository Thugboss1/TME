// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.security;

import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import com.mojang.authlib.GameProfile;

public interface ISecurityProvider
{
    String getProviderID();
    
    boolean hasOwnership(final GameProfile p0, final IProtectable p1);
    
    boolean hasAccess(final GameProfile p0, final IProtectable p1);
}
