// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button;

import java.util.HashMap;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import net.minecraft.client.gui.Gui;
import java.awt.Color;
import java.util.Iterator;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.gui.GuiButton;
import java.util.Map;

public class VanillaButtonDescriptionHandler
{
    private static Map<GuiButton, String> descriptions;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new VanillaButtonDescriptionHandler());
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onInitPre(final GuiScreenEvent.InitGuiEvent.Pre e) {
        VanillaButtonDescriptionHandler.descriptions.clear();
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onDrawScreen(final GuiScreenEvent.DrawScreenEvent.Post e) {
        for (final Map.Entry<GuiButton, String> m : VanillaButtonDescriptionHandler.descriptions.entrySet()) {
            if (m.getKey().func_146115_a()) {
                renderDescription(e.getMouseX(), e.getMouseY(), m.getValue());
                break;
            }
        }
    }
    
    public static void setDescriptionFor(final GuiButton w, final String desc) {
        VanillaButtonDescriptionHandler.descriptions.put(w, desc);
    }
    
    private static void renderDescriptionBackground(final int x, final int y, final int width, final int height) {
        Gui.func_73734_a(x, y, x + width, y + height, new Color(26, 26, 26, 250).getRGB());
    }
    
    private static void renderDescription(int mouseX, int mouseY, final String desc) {
        if (desc != null) {
            int width = 10;
            int height = 10;
            final String[] splitLines;
            final String[] descArray = splitLines = StringUtils.splitLines(desc, "%n%");
            for (final String s : splitLines) {
                final int i = Minecraft.func_71410_x().field_71466_p.func_78256_a(s) + 10;
                if (i > width) {
                    width = i;
                }
                height += 10;
            }
            mouseX += 5;
            mouseY += 5;
            if (Minecraft.func_71410_x().field_71462_r.field_146294_l < mouseX + width) {
                mouseX -= width + 10;
            }
            if (Minecraft.func_71410_x().field_71462_r.field_146295_m < mouseY + height) {
                mouseY -= height + 10;
            }
            RenderUtils.setZLevelPre(600);
            renderDescriptionBackground(mouseX, mouseY, width, height);
            GlStateManager.func_179147_l();
            int i2 = 5;
            for (final String s2 : descArray) {
                Minecraft.func_71410_x().field_71462_r.func_73731_b(Minecraft.func_71410_x().field_71466_p, s2, mouseX + 5, mouseY + i2, Color.WHITE.getRGB());
                i2 += 10;
            }
            RenderUtils.setZLevelPost();
            GlStateManager.func_179084_k();
        }
    }
    
    static {
        VanillaButtonDescriptionHandler.descriptions = new HashMap<GuiButton, String>();
    }
}
