// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public abstract class Texture
{
    public static Texture of(final String domain, final String path) {
        return of(new ResourceLocation(domain, path));
    }
    
    public static Texture of(final ResourceLocation resource) {
        return new Texture() {
            @Override
            public void bind() {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(resource);
            }
        };
    }
    
    public abstract void bind();
}
