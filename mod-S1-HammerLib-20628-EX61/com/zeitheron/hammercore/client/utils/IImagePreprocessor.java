// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.awt.image.BufferedImage;

@FunctionalInterface
public interface IImagePreprocessor
{
    BufferedImage process(final BufferedImage p0);
}
