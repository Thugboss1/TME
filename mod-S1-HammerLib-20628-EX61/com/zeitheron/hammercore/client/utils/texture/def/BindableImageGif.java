// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.def;

import java.util.Objects;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import java.io.InputStream;
import com.zeitheron.hammercore.lib.zlib.utils.Threading;
import java.io.IOException;
import com.zeitheron.hammercore.client.utils.texture.gif.GifDecoder;
import com.zeitheron.hammercore.lib.zlib.web.HttpRequest;
import com.zeitheron.hammercore.client.utils.IImagePreprocessor;
import com.zeitheron.hammercore.client.utils.texture.gif.GLGifInfo;

public class BindableImageGif implements IBindableImage
{
    public final String url;
    public GLGifInfo info;
    private boolean init;
    
    public BindableImageGif(final String url) {
        this.init = false;
        this.url = url;
    }
    
    private void init(final IImagePreprocessor... proc) {
        this.init = true;
        Threading.createAndStart("DwnGIF$" + this.url, () -> {
            try {
                final InputStream in = HttpRequest.get(this.url).userAgent("HammerCore/2.0.6.28").stream();
                try {
                    this.info = GifDecoder.decodeGifIntoVideoMem(in, proc);
                }
                catch (final Throwable t) {
                    throw t;
                }
                finally {
                    if (in != null) {
                        final Throwable t2;
                        if (t2 != null) {
                            try {
                                in.close();
                            }
                            catch (final Throwable t3) {
                                t2.addSuppressed(t3);
                            }
                        }
                        else {
                            in.close();
                        }
                    }
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        });
    }
    
    @Override
    public boolean glBind(final double timeInTicks, final IImagePreprocessor... proc) {
        if (!this.init) {
            this.init(proc);
        }
        if (this.info == null) {
            UtilsFX.bindTexture(ImagePuller.nosignal_gl);
            return true;
        }
        final float mod = 10.0f;
        long milliTime = (long)(timeInTicks * 50.0);
        if (milliTime < 0L) {
            milliTime = -milliTime;
        }
        final int frame = this.info.getFrameFromMS(milliTime);
        if (frame < 0) {
            UtilsFX.bindTexture(ImagePuller.nosignal_gl);
            return true;
        }
        UtilsFX.bindTexture(this.info.tex[frame % this.info.tex.length]);
        return true;
    }
    
    @Override
    public boolean isSameURL(final String url) {
        return Objects.equals(url, this.url);
    }
}
