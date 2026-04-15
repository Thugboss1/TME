// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import net.optifine.util.TextureUtils;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;

public class TextureAnimations
{
    private static TextureAnimation[] textureAnimations;
    private static int countAnimationsActive;
    private static int frameCountAnimations;
    
    public static void reset() {
        TextureAnimations.textureAnimations = null;
    }
    
    public static void update() {
        TextureAnimations.textureAnimations = null;
        TextureAnimations.countAnimationsActive = 0;
        final cer[] rps = Config.getResourcePacks();
        TextureAnimations.textureAnimations = getTextureAnimations(rps);
        updateAnimations();
    }
    
    public static void updateAnimations() {
        if (TextureAnimations.textureAnimations == null || !Config.isAnimatedTextures()) {
            TextureAnimations.countAnimationsActive = 0;
            return;
        }
        int countActive = 0;
        for (int i = 0; i < TextureAnimations.textureAnimations.length; ++i) {
            final TextureAnimation anim = TextureAnimations.textureAnimations[i];
            anim.updateTexture();
            if (anim.isActive()) {
                ++countActive;
            }
        }
        final int frameCount = Config.getMinecraft().o.aj;
        if (frameCount != TextureAnimations.frameCountAnimations) {
            TextureAnimations.countAnimationsActive = countActive;
            TextureAnimations.frameCountAnimations = frameCount;
        }
        if (SmartAnimations.isActive()) {
            SmartAnimations.resetTexturesRendered();
        }
    }
    
    private static TextureAnimation[] getTextureAnimations(final cer[] rps) {
        final List list = new ArrayList();
        for (int i = 0; i < rps.length; ++i) {
            final cer rp = rps[i];
            final TextureAnimation[] tas = getTextureAnimations(rp);
            if (tas != null) {
                list.addAll(Arrays.asList(tas));
            }
        }
        final TextureAnimation[] anims = list.toArray(new TextureAnimation[list.size()]);
        return anims;
    }
    
    private static TextureAnimation[] getTextureAnimations(final cer rp) {
        final String[] animPropNames = ResUtils.collectFiles(rp, "mcpatcher/anim/", ".properties", null);
        if (animPropNames.length <= 0) {
            return null;
        }
        final List list = new ArrayList();
        for (int i = 0; i < animPropNames.length; ++i) {
            final String propName = animPropNames[i];
            Config.dbg("Texture animation: " + propName);
            try {
                final nf propLoc = new nf(propName);
                final InputStream in = rp.a(propLoc);
                final Properties props = new PropertiesOrdered();
                props.load(in);
                final TextureAnimation anim = makeTextureAnimation(props, propLoc);
                if (anim != null) {
                    final nf locDstTex = new nf(anim.getDstTex());
                    if (Config.getDefiningResourcePack(locDstTex) != rp) {
                        Config.dbg("Skipped: " + propName + ", target texture not loaded from same resource pack");
                    }
                    else {
                        list.add(anim);
                    }
                }
            }
            catch (final FileNotFoundException e) {
                Config.warn("File not found: " + e.getMessage());
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
        final TextureAnimation[] anims = list.toArray(new TextureAnimation[list.size()]);
        return anims;
    }
    
    private static TextureAnimation makeTextureAnimation(final Properties props, final nf propLoc) {
        String texFrom = props.getProperty("from");
        String texTo = props.getProperty("to");
        final int x = Config.parseInt(props.getProperty("x"), -1);
        final int y = Config.parseInt(props.getProperty("y"), -1);
        final int width = Config.parseInt(props.getProperty("w"), -1);
        final int height = Config.parseInt(props.getProperty("h"), -1);
        if (texFrom == null || texTo == null) {
            Config.warn("TextureAnimation: Source or target texture not specified");
            return null;
        }
        if (x < 0 || y < 0 || width < 0 || height < 0) {
            Config.warn("TextureAnimation: Invalid coordinates");
            return null;
        }
        texFrom = texFrom.trim();
        texTo = texTo.trim();
        final String basePath = TextureUtils.getBasePath(propLoc.a());
        texFrom = TextureUtils.fixResourcePath(texFrom, basePath);
        texTo = TextureUtils.fixResourcePath(texTo, basePath);
        final byte[] imageBytes = getCustomTextureData(texFrom, width);
        if (imageBytes == null) {
            Config.warn("TextureAnimation: Source texture not found: " + texTo);
            return null;
        }
        final int countPixels = imageBytes.length / 4;
        final int countFrames = countPixels / (width * height);
        final int countPixelsAllFrames = countFrames * (width * height);
        if (countPixels != countPixelsAllFrames) {
            Config.warn("TextureAnimation: Source texture has invalid number of frames: " + texFrom + ", frames: " + countPixels / (float)(width * height));
            return null;
        }
        final nf locTexTo = new nf(texTo);
        try {
            final InputStream inTexTo = Config.getResourceStream(locTexTo);
            if (inTexTo == null) {
                Config.warn("TextureAnimation: Target texture not found: " + texTo);
                return null;
            }
            final BufferedImage imgTexTo = readTextureImage(inTexTo);
            if (x + width > imgTexTo.getWidth() || y + height > imgTexTo.getHeight()) {
                Config.warn("TextureAnimation: Animation coordinates are outside the target texture: " + texTo);
                return null;
            }
            final TextureAnimation anim = new TextureAnimation(texFrom, imageBytes, texTo, locTexTo, x, y, width, height, props);
            return anim;
        }
        catch (final IOException e) {
            Config.warn("TextureAnimation: Target texture not found: " + texTo);
            return null;
        }
    }
    
    private static byte[] getCustomTextureData(final String imagePath, final int tileWidth) {
        byte[] imageBytes = loadImage(imagePath, tileWidth);
        if (imageBytes == null) {
            imageBytes = loadImage("/anim" + imagePath, tileWidth);
        }
        return imageBytes;
    }
    
    private static byte[] loadImage(final String name, final int targetWidth) {
        final bid options = Config.getGameSettings();
        try {
            final nf locRes = new nf(name);
            final InputStream in = Config.getResourceStream(locRes);
            if (in == null) {
                return null;
            }
            BufferedImage image = readTextureImage(in);
            in.close();
            if (image == null) {
                return null;
            }
            if (targetWidth > 0 && image.getWidth() != targetWidth) {
                final double aspectHW = image.getHeight() / image.getWidth();
                final int targetHeight = (int)(targetWidth * aspectHW);
                image = scaleBufferedImage(image, targetWidth, targetHeight);
            }
            final int width = image.getWidth();
            final int height = image.getHeight();
            final int[] ai = new int[width * height];
            final byte[] byteBuf = new byte[width * height * 4];
            image.getRGB(0, 0, width, height, ai, 0, width);
            for (int l = 0; l < ai.length; ++l) {
                final int alpha = ai[l] >> 24 & 0xFF;
                int red = ai[l] >> 16 & 0xFF;
                int green = ai[l] >> 8 & 0xFF;
                int blue = ai[l] & 0xFF;
                if (options != null && options.g) {
                    final int j3 = (red * 30 + green * 59 + blue * 11) / 100;
                    final int l2 = (red * 30 + green * 70) / 100;
                    final int j4 = (red * 30 + blue * 70) / 100;
                    red = j3;
                    green = l2;
                    blue = j4;
                }
                byteBuf[l * 4 + 0] = (byte)red;
                byteBuf[l * 4 + 1] = (byte)green;
                byteBuf[l * 4 + 2] = (byte)blue;
                byteBuf[l * 4 + 3] = (byte)alpha;
            }
            return byteBuf;
        }
        catch (final FileNotFoundException e) {
            return null;
        }
        catch (final Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
    
    private static BufferedImage readTextureImage(final InputStream par1InputStream) throws IOException {
        final BufferedImage var2 = ImageIO.read(par1InputStream);
        par1InputStream.close();
        return var2;
    }
    
    private static BufferedImage scaleBufferedImage(final BufferedImage image, final int width, final int height) {
        final BufferedImage scaledImage = new BufferedImage(width, height, 2);
        final Graphics2D gr = scaledImage.createGraphics();
        gr.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        gr.drawImage(image, 0, 0, width, height, null);
        return scaledImage;
    }
    
    public static int getCountAnimations() {
        if (TextureAnimations.textureAnimations == null) {
            return 0;
        }
        return TextureAnimations.textureAnimations.length;
    }
    
    public static int getCountAnimationsActive() {
        return TextureAnimations.countAnimationsActive;
    }
    
    static {
        TextureAnimations.textureAnimations = null;
        TextureAnimations.countAnimationsActive = 0;
        TextureAnimations.frameCountAnimations = 0;
    }
}
