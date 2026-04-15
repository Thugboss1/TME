// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.okhttp3.internal.tls;

import java.security.cert.X509Certificate;

public interface TrustRootIndex
{
    X509Certificate findByIssuerAndSignature(final X509Certificate p0);
}
