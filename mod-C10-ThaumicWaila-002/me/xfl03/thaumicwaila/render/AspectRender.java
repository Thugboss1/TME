// 
// Decompiled by Procyon v0.6.0
// 

package me.xfl03.thaumicwaila.render;

import me.xfl03.thaumicwaila.ThaumicWaila;
import mcp.mobius.waila.api.IWailaRegistrar;
import net.minecraft.client.gui.Gui;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import thaumcraft.api.aspects.Aspect;
import javax.annotation.Nonnull;
import java.awt.Dimension;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import mcp.mobius.waila.api.IWailaTooltipRenderer;

public class AspectRender implements IWailaTooltipRenderer
{
    @Nonnull
    public Dimension getSize(final String[] args, final IWailaCommonAccessor accessor) {
        return new Dimension(8, 8);
    }
    
    public void draw(final String[] args, final IWailaCommonAccessor accessor) {
        final Aspect aspect = Aspect.getAspect(args[0]);
        this.drawAspect(aspect);
    }
    
    private void drawAspect(final Aspect aspect) {
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().func_110434_K().func_110577_a(aspect.getImage());
        GlStateManager.func_179147_l();
        final Color color = new Color(aspect.getColor());
        GlStateManager.func_179124_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f);
        Gui.func_146110_a(0, 0, 0.0f, 0.0f, 8, 8, 8.0f, 8.0f);
        GlStateManager.func_179121_F();
    }
    
    public static void register(final IWailaRegistrar registrar) {
        registrar.registerTooltipRenderer("thaumicwaila.aspect", (IWailaTooltipRenderer)new AspectRender());
        ThaumicWaila.LOG.info("AspectRender registered.");
    }
}
