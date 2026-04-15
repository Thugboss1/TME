// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.def;

import java.net.HttpURLConnection;
import com.zeitheron.hammercore.lib.zlib.web.HttpRequest;
import com.zeitheron.hammercore.client.utils.IImagePreprocessor;

public interface IBindableImage
{
    boolean glBind(final double p0, final IImagePreprocessor... p1);
    
    boolean isSameURL(final String p0);
    
    default IBindableImage probe(final String url) {
        try {
            final HttpURLConnection urlc = HttpRequest.get(url).userAgent("Hammer Core Mod @ 2.0.6.28").getConnection();
            if (urlc.getContentType().equals("image/gif")) {
                return new BindableImageGif(url);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        return new BindableImageStt(url);
    }
}
