// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mainwindow;

import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.GuiScreen;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import javax.imageio.ImageIO;
import org.lwjgl.opengl.DisplayMode;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.Display;
import de.keksuccino.fancymenu.FancyMenu;
import java.io.File;

public class MainWindowHandler
{
    private static File icondir;
    private static int scale;
    private static boolean isScaleSet;
    
    public static void init() {
        if (!MainWindowHandler.icondir.exists()) {
            MainWindowHandler.icondir.mkdirs();
        }
    }
    
    public static boolean handleForceFullscreen() {
        try {
            if (FancyMenu.config.getOrDefault("forcefullscreen", (Object)false)) {
                Display.setFullscreen(true);
                final DisplayMode displaymode = Display.getDisplayMode();
                Minecraft.func_71410_x().field_71443_c = Math.max(1, displaymode.getWidth());
                Minecraft.func_71410_x().field_71440_d = Math.max(1, displaymode.getHeight());
                FancyMenu.LOGGER.info("[FANCYMENU] Forced window to fullscreen!");
                return true;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static void updateWindowIcon() {
        if (FancyMenu.config.getOrDefault("customwindowicon", (Object)false)) {
            try {
                final File i16 = new File(MainWindowHandler.icondir.getPath() + "/icon16x16.png");
                final File i17 = new File(MainWindowHandler.icondir.getPath() + "/icon32x32.png");
                if (!i16.exists() || !i17.exists()) {
                    System.out.println("## ERROR ## [FANCYMENU] Unable to set custom icons: 'icon16x16.png' or 'icon32x32.png' missing!");
                    return;
                }
                final BufferedImage i16buff = ImageIO.read(i16);
                if (i16buff.getHeight() != 16 || i16buff.getWidth() != 16) {
                    System.out.println("'## ERROR ## [FANCYMENU] Unable to set custom icons: 'icon16x16.png' not 16x16!");
                    return;
                }
                final BufferedImage i32buff = ImageIO.read(i17);
                if (i32buff.getHeight() != 32 || i32buff.getWidth() != 32) {
                    System.out.println("'## ERROR ## [FANCYMENU] Unable to set custom icons: 'icon32x32.png' not 32x32!");
                    return;
                }
                final int[] i18 = i16buff.getRGB(0, 0, i16buff.getWidth(), i16buff.getHeight(), null, 0, i16buff.getWidth());
                final ByteBuffer i16bytebuffer = ByteBuffer.allocate(4 * i18.length);
                for (final int j : i18) {
                    i16bytebuffer.putInt(j << 8 | (j >> 24 & 0xFF));
                }
                i16bytebuffer.flip();
                final int[] i19 = i32buff.getRGB(0, 0, i32buff.getWidth(), i32buff.getHeight(), null, 0, i32buff.getWidth());
                final ByteBuffer i32bytebuffer = ByteBuffer.allocate(4 * i19.length);
                for (final int k : i19) {
                    i32bytebuffer.putInt(k << 8 | (k >> 24 & 0xFF));
                }
                i32bytebuffer.flip();
                Display.setIcon(new ByteBuffer[] { i16bytebuffer, i32bytebuffer });
                System.out.println("[FANCYMENU] Custom minecraft icon successfully loaded!");
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public static String getCustomWindowTitle() {
        final String s = (String)FancyMenu.config.getOrDefault("customwindowtitle", (Object)"");
        if (s != null && !s.equals("")) {
            return s;
        }
        return "Minecraft 1.12.2";
    }
    
    public static int getWindowGuiWidth() {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null) {
            final double mcScale = Minecraft.func_71410_x().field_71474_y.field_74335_Z;
            final float baseUIScale = 1.0f;
            final float sc = (float)(baseUIScale * (baseUIScale / mcScale));
            return (int)(s.field_146294_l / sc);
        }
        return 0;
    }
    
    public static int getWindowGuiHeight() {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null) {
            final double mcScale = Minecraft.func_71410_x().field_71474_y.field_74335_Z;
            final float baseUIScale = 1.0f;
            final float sc = (float)(baseUIScale * (baseUIScale / mcScale));
            return (int)(s.field_146295_m / sc);
        }
        return 0;
    }
    
    public static int getScaledWidth() {
        final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
        return res.func_78326_a();
    }
    
    public static int getScaledHeight() {
        final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
        return res.func_78328_b();
    }
    
    public static void setGuiScale(final int scale) {
        MainWindowHandler.scale = scale;
        MainWindowHandler.isScaleSet = true;
    }
    
    public static int getGuiScale() {
        return MainWindowHandler.scale;
    }
    
    public static void resetGuiScale() {
        MainWindowHandler.scale = 1;
        MainWindowHandler.isScaleSet = false;
    }
    
    public static boolean isGuiScaleSet() {
        return MainWindowHandler.isScaleSet;
    }
    
    static {
        MainWindowHandler.icondir = new File(FancyMenu.MOD_DIR, "/minecraftwindow/icons");
        MainWindowHandler.scale = 1;
        MainWindowHandler.isScaleSet = false;
    }
}
