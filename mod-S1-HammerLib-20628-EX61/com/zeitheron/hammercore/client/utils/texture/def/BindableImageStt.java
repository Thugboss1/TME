// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.def;

import java.util.Objects;
import com.zeitheron.hammercore.client.utils.IImagePreprocessor;

public class BindableImageStt implements IBindableImage
{
    public final String url;
    
    public BindableImageStt(final String url) {
        this.url = url;
    }
    
    @Override
    public boolean glBind(final double timeInTicks, final IImagePreprocessor... proc) {
        return ImagePuller.bind(this.url, proc);
    }
    
    @Override
    public boolean isSameURL(final String url) {
        return Objects.equals(url, this.url);
    }
}
