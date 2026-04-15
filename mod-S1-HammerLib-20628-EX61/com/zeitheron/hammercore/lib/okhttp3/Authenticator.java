// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3;

import java.io.IOException;
import javax.annotation.Nullable;

public interface Authenticator
{
    public static final Authenticator NONE = new Authenticator() {
        @Override
        public Request authenticate(@Nullable final Route route, final Response response) {
            return null;
        }
    };
    
    @Nullable
    Request authenticate(@Nullable final Route p0, final Response p1) throws IOException;
}
