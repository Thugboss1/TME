// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.regex.Pattern;

public class CapeUtils
{
    private static final Pattern PATTERN_USERNAME;
    
    public static void downloadCape(final bua player) {
        final String username = player.getNameClear();
        if (username != null && !username.isEmpty() && !username.contains("\u0000") && CapeUtils.PATTERN_USERNAME.matcher(username).matches()) {
            final String ofCapeUrl = "http://s.optifine.net/capes/" + username + ".png";
            final nf rl = new nf("capeof/" + username);
            final cdr textureManager = bib.z().N();
            final cds tex = textureManager.b(rl);
            if (tex != null && tex instanceof cdh) {
                final cdh tdid = (cdh)tex;
                if (tdid.imageFound != null) {
                    if (tdid.imageFound) {
                        player.setLocationOfCape(rl);
                        if (tdid.getImageBuffer() instanceof CapeImageBuffer) {
                            final CapeImageBuffer cib = (CapeImageBuffer)tdid.getImageBuffer();
                            player.setElytraOfCape(cib.isElytraOfCape());
                        }
                    }
                    return;
                }
            }
            final CapeImageBuffer cib2 = new CapeImageBuffer(player, rl);
            final cdh textureCape = new cdh((File)null, ofCapeUrl, (nf)null, (but)cib2);
            textureCape.pipeline = true;
            textureManager.a(rl, (cds)textureCape);
        }
    }
    
    public static BufferedImage parseCape(final BufferedImage img) {
        int imageWidth = 64;
        int imageHeight = 32;
        final BufferedImage srcImg = img;
        for (int srcWidth = srcImg.getWidth(), srcHeight = srcImg.getHeight(); imageWidth < srcWidth || imageHeight < srcHeight; imageWidth *= 2, imageHeight *= 2) {}
        final BufferedImage imgNew = new BufferedImage(imageWidth, imageHeight, 2);
        final Graphics g = imgNew.getGraphics();
        g.drawImage(img, 0, 0, null);
        g.dispose();
        return imgNew;
    }
    
    public static boolean isElytraCape(final BufferedImage imageRaw, final BufferedImage imageFixed) {
        return imageRaw.getWidth() > imageFixed.getHeight();
    }
    
    public static void reloadCape(final bua player) {
        final String nameClear = player.getNameClear();
        final nf rl = new nf("capeof/" + nameClear);
        final cdr textureManager = Config.getTextureManager();
        final cds tex = textureManager.b(rl);
        if (tex instanceof cdm) {
            final cdm simpleTex = (cdm)tex;
            simpleTex.c();
            textureManager.c(rl);
        }
        player.setLocationOfCape((nf)null);
        player.setElytraOfCape(false);
        downloadCape(player);
    }
    
    static {
        PATTERN_USERNAME = Pattern.compile("[a-zA-Z0-9_]+");
    }
}
