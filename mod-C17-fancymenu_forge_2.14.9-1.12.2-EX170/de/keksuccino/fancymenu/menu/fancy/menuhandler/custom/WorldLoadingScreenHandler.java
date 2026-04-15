// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.custom;

import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.client.gui.GuiScreenWorking;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;

public class WorldLoadingScreenHandler extends MenuHandlerBase
{
    public WorldLoadingScreenHandler() {
        super(GuiScreenWorking.class.getName());
    }
    
    @SubscribeEvent
    public void onRender(final GuiScreenEvent.DrawScreenEvent.Pre e) {
        if (this.shouldCustomize(e.getGui()) && MenuCustomization.isMenuCustomizable(e.getGui())) {
            e.setCanceled(true);
            e.getGui().func_146276_q_();
            this.renderMenu(e.getGui());
        }
    }
    
    private void renderMenu(final GuiScreen screen) {
        final Minecraft mc = Minecraft.func_71410_x();
        final FontRenderer font = mc.field_71466_p;
        if (getDoneWorking(screen)) {
            if (!mc.func_181540_al()) {
                mc.func_147108_a((GuiScreen)null);
            }
        }
        else if (FancyMenu.config.getOrDefault("showloadingscreenpercent", (Object)true)) {
            screen.func_73732_a(font, getTitle(screen), screen.field_146294_l / 2, 70, 16777215);
            screen.func_73732_a(font, getStage(screen) + " " + getProgress(screen) + "%", screen.field_146294_l / 2, 90, 16777215);
        }
    }
    
    private static int getProgress(final GuiScreen screen) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)GuiScreenWorking.class, "field_146590_g");
            return f.getInt(screen);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    private static boolean getDoneWorking(final GuiScreen screen) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)GuiScreenWorking.class, "field_146592_h");
            return f.getBoolean(screen);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return true;
        }
    }
    
    private static String getTitle(final GuiScreen screen) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)GuiScreenWorking.class, "field_146591_a");
            return (String)f.get(screen);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    private static String getStage(final GuiScreen screen) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)GuiScreenWorking.class, "field_146589_f");
            return (String)f.get(screen);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
