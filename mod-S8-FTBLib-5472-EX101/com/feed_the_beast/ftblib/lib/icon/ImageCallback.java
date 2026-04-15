// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import javax.annotation.Nullable;
import javafx.scene.image.Image;

@FunctionalInterface
public interface ImageCallback
{
    void imageLoaded(final boolean p0, @Nullable final Image p1);
}
