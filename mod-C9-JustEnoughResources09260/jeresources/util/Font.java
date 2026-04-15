// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import jeresources.reference.Resources;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;

public class Font
{
    public static final Font small;
    public static final Font normal;
    private FontRenderer fontRenderer;
    
    private Font(final boolean small) {
        final Minecraft mc = Minecraft.func_71410_x();
        this.fontRenderer = new FontRenderer(mc.field_71474_y, Resources.Vanilla.FONT, mc.func_110434_K(), small);
        ((IReloadableResourceManager)mc.func_110442_L()).func_110542_a((IResourceManagerReloadListener)this.fontRenderer);
    }
    
    public void print(final Object o, final int x, final int y) {
        this.fontRenderer.func_175065_a(String.valueOf(o), (float)x, (float)y, 8, false);
    }
    
    public void print(final Object o, final int x, final int y, final int color) {
        this.fontRenderer.func_175065_a(String.valueOf(o), (float)x, (float)y, color, false);
    }
    
    public void print(final Object o, final int x, final int y, final int color, final boolean shadow) {
        this.fontRenderer.func_175065_a(String.valueOf(o), (float)x, (float)y, color, shadow);
    }
    
    public int getStringWidth(final String string) {
        return this.fontRenderer.func_78256_a(string);
    }
    
    static {
        small = new Font(true);
        normal = new Font(false);
    }
}
