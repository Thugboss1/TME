// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.resources.IResource;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class bf implements be
{
    private String a;
    private ResourceLocation b;
    
    public bf(final String resourceString) {
        this.a = "";
        this.b = new ResourceLocation(resourceString);
    }
    
    public bf(final String modid, final String resourceString) {
        this.a = "";
        this.b = new ResourceLocation(modid, resourceString);
    }
    
    @Override
    public String a() {
        if (this.a == null) {
            return "";
        }
        if (this.a.equals("")) {
            IResource resource = null;
            try {
                resource = Minecraft.func_71410_x().func_110442_L().func_110536_a(this.b);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            if (resource == null) {
                this.a = null;
                return "";
            }
            BufferedReader in = null;
            in = new BufferedReader(new InputStreamReader(resource.func_110527_b()));
            final StringBuilder builder = new StringBuilder();
            String inputLine = null;
            try {
                inputLine = in.readLine();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
            do {
                builder.append(inputLine);
                try {
                    inputLine = in.readLine();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                    break;
                }
                if (inputLine != null) {
                    builder.append("\n");
                }
            } while (inputLine != null);
            try {
                in.close();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
            this.a = builder.toString();
        }
        return this.a;
    }
}
