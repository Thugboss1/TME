// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.config;

import java.util.UUID;

public class PlayerConfigSetting<T extends Comparable<T>>
{
    public final String key;
    public final T value;
    public final UUID uuid;
    
    public PlayerConfigSetting(final String key, final T value, final UUID uuid) {
        this.key = key;
        this.value = value;
        this.uuid = uuid;
    }
    
    public T getValue() {
        return this.value;
    }
}
