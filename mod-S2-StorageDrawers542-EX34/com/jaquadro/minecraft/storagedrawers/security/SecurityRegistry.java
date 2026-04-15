// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.security;

import java.util.HashMap;
import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;
import java.util.Map;

public class SecurityRegistry
{
    private Map<String, ISecurityProvider> registry;
    
    public SecurityRegistry() {
        this.registry = new HashMap<String, ISecurityProvider>();
    }
    
    public void registerProvider(final ISecurityProvider provider) {
        this.registry.put(provider.getProviderID(), provider);
    }
    
    public ISecurityProvider getProvider(final String name) {
        return this.registry.get(name);
    }
}
