// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.type;

import java.util.UUID;

public class UUIDSupplier
{
    private final UUID original;
    public UUID uuid;
    
    public UUIDSupplier() {
        this(UUID.randomUUID());
    }
    
    public UUIDSupplier(final UUID uuid) {
        this.original = uuid;
        this.uuid = uuid;
    }
    
    public UUIDSupplier(final UUID original, final UUID uuid) {
        this.original = original;
        this.uuid = uuid;
    }
    
    public UUID original() {
        return this.original;
    }
    
    public UUID next() {
        return this.uuid = new UUID(this.uuid.getMostSignificantBits(), this.uuid.getLeastSignificantBits() + 1L);
    }
}
