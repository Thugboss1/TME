// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import java.util.Iterator;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.fml.common.versioning.ComparableVersion;

public class APILoader
{
    public static boolean isApiLoaded(final String api) {
        final String version = getApiVersion(api);
        return version != null;
    }
    
    public static boolean isApiLoaded(final String api, final String minVersion) {
        final String version = getApiVersion(api);
        return version != null && new ComparableVersion(version).compareTo(new ComparableVersion(minVersion)) >= 0;
    }
    
    public static String getApiVersion(final String api) {
        for (final IHammerCoreAPI iapi : HammerCore.APIS.keySet()) {
            if (HammerCore.APIS.get(iapi).name().equals(api)) {
                return HammerCore.APIS.get(iapi).version();
            }
        }
        return null;
    }
}
