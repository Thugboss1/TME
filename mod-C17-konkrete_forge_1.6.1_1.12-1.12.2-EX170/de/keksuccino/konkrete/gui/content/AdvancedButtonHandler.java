// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.gui.Gui;
import java.awt.Color;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;

public class AdvancedButtonHandler
{
    private static AdvancedButton activeDescBtn;
    private static int garbageCheck;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new AdvancedButtonHandler());
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onDrawScreen(final GuiScreenEvent.DrawScreenEvent.Post e) {
        if (AdvancedButtonHandler.activeDescBtn != null) {
            if (AdvancedButtonHandler.activeDescBtn.func_146115_a() && Minecraft.func_71410_x() != null && Minecraft.func_71410_x().field_71462_r != null) {
                renderDescription(e.getMouseX(), e.getMouseY());
            }
            if (AdvancedButtonHandler.garbageCheck == 0) {
                AdvancedButtonHandler.activeDescBtn = null;
            }
            AdvancedButtonHandler.garbageCheck = 0;
        }
    }
    
    public static void setActiveDescriptionButton(final AdvancedButton btn) {
        AdvancedButtonHandler.activeDescBtn = btn;
        AdvancedButtonHandler.garbageCheck = 1;
    }
    
    private static void renderDescriptionBackground(final int x, final int y, final int width, final int height) {
        Gui.func_73734_a(x, y, x + width, y + height, new Color(26, 26, 26, 250).getRGB());
    }
    
    private static void renderDescription(int mouseX, int mouseY) {
        if (AdvancedButtonHandler.activeDescBtn != null && AdvancedButtonHandler.activeDescBtn.getDescription() != null) {
            int width = 10;
            int height = 10;
            for (final String s : AdvancedButtonHandler.activeDescBtn.getDescription()) {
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
            for (final String s2 : AdvancedButtonHandler.activeDescBtn.getDescription()) {
                Minecraft.func_71410_x().field_71466_p.func_175063_a("§r" + s2, (float)(mouseX + 5), (float)(mouseY + i2), Color.WHITE.getRGB());
                i2 += 10;
            }
            RenderUtils.setZLevelPost();
            GlStateManager.func_179084_k();
        }
    }
    
    static {
        AdvancedButtonHandler.garbageCheck = 0;
    }
}
