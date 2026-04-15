// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class bn extends Thread
{
    bm a;
    
    public bn(final bm texture) {
        this.a = texture;
        this.setDaemon(true);
    }
    
    @Override
    public void run() {
        BufferedImage bi = null;
        try {
            bi = ImageIO.read(this.a.b());
        }
        catch (final IOException ex) {}
        if (bi != null) {
            this.a.a(bi);
        }
    }
}
