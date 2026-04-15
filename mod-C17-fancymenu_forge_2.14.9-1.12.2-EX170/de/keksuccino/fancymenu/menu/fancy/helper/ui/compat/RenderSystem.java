// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat;

import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.renderer.GlStateManager;

public class RenderSystem extends GlStateManager
{
    public static void color4f(final float r, final float g, final float b, final float a) {
        func_179131_c(r, g, b, a);
    }
    
    public static void enableScissor(final int x, final int y, final int width, final int height) {
        RenderUtils.enableScissor(x, y, width, height);
    }
    
    public static void disableScissor() {
        RenderUtils.disableScissor();
    }
}
