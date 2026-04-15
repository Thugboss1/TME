// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.security;

import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import com.mojang.authlib.GameProfile;
import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;

public class DefaultSecurityProvider implements ISecurityProvider
{
    @Override
    public String getProviderID() {
        return null;
    }
    
    @Override
    public boolean hasOwnership(final GameProfile profile, final IProtectable target) {
        return target != null && profile != null && (target.getOwner() == null || target.getOwner().equals(profile.getId()));
    }
    
    @Override
    public boolean hasAccess(final GameProfile profile, final IProtectable target) {
        return this.hasOwnership(profile, target);
    }
}
