// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.web;

import java.awt.image.BufferedImage;
import java.net.URL;
import com.zeitheron.hammercore.lib.zlib.utils.PriorityList;
import com.zeitheron.hammercore.client.utils.IImagePreprocessor;

public class URLLocation implements IImagePreprocessor
{
    public final String url;
    private PriorityList<PriorityList.PriorityHolder<IImagePreprocessor>> processors;
    
    public URLLocation(final String url) {
        this.processors = new PriorityList<PriorityList.PriorityHolder<IImagePreprocessor>>();
        try {
            new URL(url);
        }
        catch (final Throwable err) {
            throw new RuntimeException("Invalid URL format!", err);
        }
        this.url = url;
    }
    
    public URLLocation addPreprocessor(final IImagePreprocessor proc, final int priority) {
        if (proc == this) {
            return this;
        }
        this.processors.add(new PriorityList.PriorityHolder<IImagePreprocessor>(proc, priority));
        return this;
    }
    
    @Override
    public BufferedImage process(final BufferedImage image) {
        for (int i = 0; i < this.processors.size(); ++i) {
            ((IImagePreprocessor)this.processors.get(i).val).process(image);
        }
        return image;
    }
}
