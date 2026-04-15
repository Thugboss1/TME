// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.img;

import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public class ImageHelper
{
    public static float getAspectRatio(final BufferedImage image) {
        return image.getWidth() / (float)image.getHeight();
    }
    
    public static int getWidthByHeightNAR(final int height, final float aspectRatio) {
        return (int)(aspectRatio * height);
    }
    
    public static int getHeightByWidthNAR(final int width, final float aspectRatio) {
        return (int)(width / aspectRatio);
    }
    
    public static BufferedImage scaleDownTo(final int maxWidth, final int maxHeight, final BufferedImage image) {
        if (image.getWidth() <= maxWidth && image.getHeight() <= maxHeight) {
            return image;
        }
        final float aspectRatio = getAspectRatio(image);
        final int w = Math.min(maxWidth, image.getWidth());
        final int wh = getHeightByWidthNAR(maxWidth, aspectRatio);
        final int h = Math.min(maxHeight, image.getHeight());
        final int hw = getWidthByHeightNAR(h, aspectRatio);
        BufferedImage target;
        if (w >= hw) {
            target = new BufferedImage(wh, w, image.getType());
        }
        else {
            target = new BufferedImage(hw, h, image.getType());
        }
        final Graphics2D g = target.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.drawImage(image, 0, 0, target.getWidth(), target.getHeight(), null);
        g.dispose();
        return target;
    }
}
