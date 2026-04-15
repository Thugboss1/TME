// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api;

public class StorageDrawersApi
{
    private static IStorageDrawersApi instance;
    public static final String VERSION = "2.1.0";
    
    public static IStorageDrawersApi instance() {
        if (StorageDrawersApi.instance == null) {
            try {
                final Class classApi = Class.forName("com.jaquadro.minecraft.storagedrawers.core.Api");
                StorageDrawersApi.instance = (IStorageDrawersApi)classApi.getField("instance").get(null);
            }
            catch (final Throwable t) {
                return null;
            }
        }
        return StorageDrawersApi.instance;
    }
}
