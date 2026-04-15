// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import java.util.HashMap;
import java.util.Iterator;
import com.zeitheron.hammercore.event.GetAllRequiredApisEvent;
import java.util.Map;

public class RequiredDeps
{
    private static final Map<String, String> REQUESTED_DEPS;
    
    public static void addRequests(final GetAllRequiredApisEvent evt) {
        RequiredDeps.REQUESTED_DEPS.putAll(evt.NDEP);
    }
    
    public static void addRequest(final String api, final String version) {
        RequiredDeps.REQUESTED_DEPS.put(api, "=" + version);
    }
    
    public static void addRequest(final String api) {
        RequiredDeps.REQUESTED_DEPS.put(api, "~");
    }
    
    public static boolean allDepsResolved() {
        for (final String api : RequiredDeps.REQUESTED_DEPS.keySet()) {
            String version = RequiredDeps.REQUESTED_DEPS.get(api);
            if (version != null) {
                if (version.equals("~")) {
                    version = null;
                }
                else if (version.startsWith("=")) {
                    version = version.substring(1);
                }
            }
            final boolean resolved = (version != null) ? APILoader.isApiLoaded(api, version) : APILoader.isApiLoaded(api);
            if (!resolved) {
                return false;
            }
        }
        return true;
    }
    
    public static Map<String, String> getAllMissingDeps() {
        final Map<String, String> MISSINGS = new HashMap<String, String>();
        for (final String api : RequiredDeps.REQUESTED_DEPS.keySet()) {
            String version = RequiredDeps.REQUESTED_DEPS.get(api);
            if (version != null) {
                if (version.equals("~")) {
                    version = null;
                }
                else if (version.startsWith("=")) {
                    version = version.substring(1);
                }
            }
            final boolean resolved = (version != null) ? APILoader.isApiLoaded(api, version) : APILoader.isApiLoaded(api);
            if (!resolved) {
                MISSINGS.put(api, version);
            }
        }
        return MISSINGS;
    }
    
    static {
        REQUESTED_DEPS = new HashMap<String, String>();
    }
}
