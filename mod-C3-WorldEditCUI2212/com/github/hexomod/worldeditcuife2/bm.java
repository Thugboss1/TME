// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import java.net.MalformedURLException;
import java.awt.image.BufferedImage;
import java.net.URL;

public class bm implements bj
{
    private URL b;
    private int c;
    private BufferedImage d;
    
    public bm(final String url) {
        this.c = -1;
        try {
            this.b = new URL(url);
        }
        catch (final MalformedURLException e) {
            e.printStackTrace();
        }
        new bn(this).start();
    }
    
    @Override
    public void a() {
        if (this.c != -1) {
            GlStateManager.func_179144_i(this.c);
        }
        else if (this.d != null) {
            this.a(TextureUtil.func_110989_a(GL11.glGenTextures(), this.d, false, false));
            this.a();
        }
    }
    
    public void a(final BufferedImage bi) {
        this.d = bi;
    }
    
    public URL b() {
        return this.b;
    }
    
    private void a(final int textureID) {
        this.c = textureID;
    }
}
