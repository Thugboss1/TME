// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.net.MalformedURLException;
import java.net.URL;

public class bh implements be
{
    private URL b;
    public String a;
    
    public bh(final String url) {
        try {
            this.b = new URL(url);
        }
        catch (final MalformedURLException e) {
            e.printStackTrace();
        }
        this.a = "";
        new bi(this).start();
    }
    
    @Override
    public String a() {
        synchronized (this.a) {
            return this.a;
        }
    }
    
    public URL b() {
        return this.b;
    }
}
