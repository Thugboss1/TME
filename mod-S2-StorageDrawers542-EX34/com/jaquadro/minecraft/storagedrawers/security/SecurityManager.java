// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.security;

import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import com.mojang.authlib.GameProfile;
import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;

public class SecurityManager
{
    private static ISecurityProvider defaultProvider;
    
    public static boolean hasOwnership(final GameProfile profile, final IProtectable target) {
        if (target == null || profile == null) {
            return false;
        }
        ISecurityProvider provider = target.getSecurityProvider();
        if (provider == null) {
            provider = SecurityManager.defaultProvider;
        }
        return provider.hasOwnership(profile, target);
    }
    
    public static boolean hasAccess(final GameProfile profile, final IProtectable target) {
        if (target == null || profile == null) {
            return false;
        }
        ISecurityProvider provider = target.getSecurityProvider();
        if (provider == null) {
            provider = SecurityManager.defaultProvider;
        }
        return provider.hasAccess(profile, target);
    }
    
    static {
        SecurityManager.defaultProvider = new DefaultSecurityProvider();
    }
}
