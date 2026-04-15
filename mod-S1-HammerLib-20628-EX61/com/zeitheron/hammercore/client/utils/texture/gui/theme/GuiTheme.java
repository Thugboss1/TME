// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.gui.theme;

import java.util.Scanner;
import java.util.ArrayList;
import java.awt.image.BufferedImage;
import java.util.Optional;
import java.io.InputStream;
import javax.imageio.ImageIO;
import com.zeitheron.hammercore.HammerCore;
import java.util.List;
import com.zeitheron.hammercore.lib.zlib.json.serapi.Jsonable;

public class GuiTheme implements Jsonable
{
    public static final List<GuiTheme> THEMES;
    public static GuiTheme CURRENT_THEME;
    public final String name;
    public int bodyCover;
    public int bodyLayerLU;
    public int bodyLayerRD;
    public int bodyColor;
    public int slotCoverLU;
    public int slotCoverRD;
    public int slotColor;
    public int textColor;
    public int textShadeColor;
    
    public static GuiTheme makeTheme(final String theme) {
        try {
            final InputStream in;
            final GuiTheme t = loadTheme(theme, ImageIO.read(in = HammerCore.class.getResourceAsStream("/assets/hammercore/themes/" + theme + ".png")));
            in.close();
            if (!GuiTheme.THEMES.stream().filter(h -> h.name.equalsIgnoreCase(t.name)).findFirst().isPresent()) {
                GuiTheme.THEMES.add(t);
            }
            return t;
        }
        catch (final Throwable t2) {
            return null;
        }
    }
    
    public static GuiTheme getTheme(final String id) {
        final Optional<GuiTheme> th = GuiTheme.THEMES.stream().filter(h -> h.name.equalsIgnoreCase(id)).findFirst();
        return th.isPresent() ? th.get() : null;
    }
    
    public GuiTheme(final String name) {
        this.bodyCover = 0;
        this.bodyLayerLU = 16777215;
        this.bodyLayerRD = 5592405;
        this.bodyColor = 13027014;
        this.slotCoverLU = 16777215;
        this.slotCoverRD = 3618615;
        this.slotColor = 9145227;
        this.textColor = 16777215;
        this.textShadeColor = 5592405;
        this.name = name;
    }
    
    public int size() {
        return 9;
    }
    
    private void applyColor(final int id, final int rgb) {
        if (id == 0) {
            this.bodyCover = rgb;
        }
        if (id == 1) {
            this.bodyLayerLU = rgb;
        }
        if (id == 2) {
            this.bodyLayerRD = rgb;
        }
        if (id == 3) {
            this.bodyColor = rgb;
        }
        if (id == 4) {
            this.slotCoverLU = rgb;
        }
        if (id == 5) {
            this.slotCoverRD = rgb;
        }
        if (id == 6) {
            this.slotColor = rgb;
        }
        if (id == 7) {
            this.textColor = rgb;
        }
        if (id == 8) {
            this.textShadeColor = rgb;
        }
    }
    
    public int getColor(final int id) {
        if (id == 0) {
            return setAlpha(this.bodyCover);
        }
        if (id == 1) {
            return setAlpha(this.bodyLayerLU);
        }
        if (id == 2) {
            return setAlpha(this.bodyLayerRD);
        }
        if (id == 3) {
            return setAlpha(this.bodyColor);
        }
        if (id == 4) {
            return setAlpha(this.slotCoverLU);
        }
        if (id == 5) {
            return setAlpha(this.slotCoverRD);
        }
        if (id == 6) {
            return setAlpha(this.slotColor);
        }
        if (id == 7) {
            return setAlpha(this.textColor);
        }
        if (id == 8) {
            return setAlpha(this.textShadeColor);
        }
        return -1;
    }
    
    public static GuiTheme current() {
        return GuiTheme.CURRENT_THEME;
    }
    
    public static int setAlpha(final int col) {
        return 0xFF000000 | col;
    }
    
    public BufferedImage exportTheme() {
        final BufferedImage img = new BufferedImage(3, 4, 2);
        img.setRGB(0, 0, this.getColor(0));
        img.setRGB(0, 1, this.getColor(1));
        img.setRGB(0, 2, this.getColor(2));
        img.setRGB(0, 3, this.getColor(3));
        img.setRGB(1, 0, this.getColor(4));
        img.setRGB(1, 1, this.getColor(5));
        img.setRGB(1, 2, this.getColor(6));
        img.setRGB(2, 0, this.getColor(7));
        img.setRGB(2, 1, this.getColor(8));
        return img;
    }
    
    public void importTheme(final BufferedImage img) {
        this.applyColor(0, img.getRGB(0, 0));
        this.applyColor(1, img.getRGB(0, 1));
        this.applyColor(2, img.getRGB(0, 2));
        this.applyColor(3, img.getRGB(0, 3));
        this.applyColor(4, img.getRGB(1, 0));
        this.applyColor(5, img.getRGB(1, 1));
        this.applyColor(6, img.getRGB(1, 2));
        this.applyColor(7, img.getRGB(2, 0));
        this.applyColor(8, img.getRGB(2, 1));
    }
    
    public static GuiTheme createTheme(final String name, final int... colors) {
        final GuiTheme t = new GuiTheme(name);
        for (int i = 0; i < colors.length; ++i) {
            t.applyColor(i, colors[i]);
        }
        return t;
    }
    
    public static GuiTheme loadTheme(final String name, final BufferedImage colors) {
        final GuiTheme t = new GuiTheme(name);
        t.importTheme(colors);
        return t;
    }
    
    static {
        THEMES = new ArrayList<GuiTheme>();
        final Scanner sc = new Scanner(HammerCore.class.getResourceAsStream("/assets/hammercore/themes/themes.txt"));
        while (sc.hasNext()) {
            makeTheme(sc.next());
        }
        sc.close();
        GuiTheme.CURRENT_THEME = getTheme("Vanilla");
    }
}
