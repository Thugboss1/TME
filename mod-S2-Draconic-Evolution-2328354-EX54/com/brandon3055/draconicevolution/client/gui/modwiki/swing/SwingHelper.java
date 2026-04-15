// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.swing;

import org.lwjgl.opengl.Display;
import java.awt.Window;

public class SwingHelper
{
    public static void centerOnMinecraftWindow(final Window window) {
        final int centerX = Display.getX() + Display.getWidth() / 2;
        final int centerY = Display.getY() + Display.getHeight() / 2;
        window.setLocation(centerX - window.getWidth() / 2, centerY - window.getHeight() / 2);
    }
}
