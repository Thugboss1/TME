// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class bi extends Thread
{
    bh a;
    
    public bi(final bh text) {
        this.a = text;
        this.setDaemon(true);
    }
    
    @Override
    public void run() {
        BufferedReader in = null;
        try {
            in = new BufferedReader(new InputStreamReader(this.a.b().openStream()));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        final StringBuilder builder = new StringBuilder();
        String inputLine = null;
        String string;
        do {
            if (inputLine != null) {
                builder.append(inputLine);
            }
            string = null;
            try {
                string = in.readLine();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
            if (inputLine != null) {
                builder.append("\n");
            }
        } while ((inputLine = string) != null);
        try {
            in.close();
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        synchronized (this.a.a) {
            this.a.a = builder.toString();
        }
    }
}
