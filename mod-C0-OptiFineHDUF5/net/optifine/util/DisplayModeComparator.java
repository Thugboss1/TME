// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import org.lwjgl.opengl.DisplayMode;
import java.util.Comparator;

public class DisplayModeComparator implements Comparator
{
    @Override
    public int compare(final Object o1, final Object o2) {
        final DisplayMode dm1 = (DisplayMode)o1;
        final DisplayMode dm2 = (DisplayMode)o2;
        if (dm1.getWidth() != dm2.getWidth()) {
            return dm1.getWidth() - dm2.getWidth();
        }
        if (dm1.getHeight() != dm2.getHeight()) {
            return dm1.getHeight() - dm2.getHeight();
        }
        if (dm1.getBitsPerPixel() != dm2.getBitsPerPixel()) {
            return dm1.getBitsPerPixel() - dm2.getBitsPerPixel();
        }
        if (dm1.getFrequency() != dm2.getFrequency()) {
            return dm1.getFrequency() - dm2.getFrequency();
        }
        return 0;
    }
}
