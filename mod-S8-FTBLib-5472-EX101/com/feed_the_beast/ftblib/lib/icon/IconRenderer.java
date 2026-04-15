// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.feed_the_beast.ftblib.client.FTBLibClientEventHandler;
import java.util.LinkedList;
import java.awt.Graphics2D;
import java.nio.ByteBuffer;
import java.awt.image.ImageObserver;
import org.lwjgl.opengl.GL11;
import org.lwjgl.BufferUtils;
import java.awt.image.BufferedImage;
import java.awt.geom.AffineTransform;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.ScaledResolution;
import com.feed_the_beast.ftblib.lib.client.IPixelBuffer;
import net.minecraft.client.Minecraft;
import javafx.scene.image.PixelFormat;
import javafx.scene.image.WritableImage;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;
import java.util.Map;
import javafx.scene.image.Image;
import java.util.Collection;

public class IconRenderer
{
    private static final Collection<IconCallbackPair> QUEUE;
    private static Image nullImage;
    private static Map<Icon, Image> imageCache;
    
    public static void clearCache() {
        IconRenderer.imageCache = new HashMap<Icon, Image>();
    }
    
    public static Image getNullImage() {
        if (IconRenderer.nullImage == null) {
            if (Loader.isModLoaded("itemfilters")) {
                IconRenderer.nullImage = new Image(IconRenderer.class.getResourceAsStream("/assets/itemfilters/textures/items/missing.png"));
            }
            else {
                IconRenderer.nullImage = new Image(IconRenderer.class.getResourceAsStream("/assets/ftblib/textures/icons/cancel.png"));
            }
        }
        return IconRenderer.nullImage;
    }
    
    public static boolean load(@Nullable final Icon icon, final ImageCallback callback) {
        if (icon == null) {
            callback.imageLoaded(false, null);
            return true;
        }
        if (icon.isEmpty()) {
            callback.imageLoaded(false, getNullImage());
            return true;
        }
        Image image = IconRenderer.imageCache.get(icon);
        if (image != null) {
            callback.imageLoaded(false, image);
            return true;
        }
        if (icon.hasPixelBuffer()) {
            final IPixelBuffer buffer = icon.createPixelBuffer();
            if (buffer == null) {
                image = getNullImage();
            }
            else {
                final int w = buffer.getWidth();
                final int h = buffer.getHeight();
                image = (Image)new WritableImage(w, h);
                ((WritableImage)image).getPixelWriter().setPixels(0, 0, w, h, (PixelFormat)PixelFormat.getIntArgbInstance(), buffer.getPixels(), 0, w);
            }
            IconRenderer.imageCache.put(icon, image);
            callback.imageLoaded(false, image);
            return true;
        }
        IconRenderer.imageCache.put(icon, getNullImage());
        callback.imageLoaded(false, getNullImage());
        final IconCallbackPair pair = new IconCallbackPair();
        pair.icon = icon;
        pair.callback = callback;
        Minecraft.func_71410_x().func_152344_a((Runnable)pair);
        return false;
    }
    
    public static void render() {
        if (IconRenderer.QUEUE.isEmpty()) {
            return;
        }
        final IconCallbackPair[] queued = IconRenderer.QUEUE.toArray(new IconCallbackPair[0]);
        IconRenderer.QUEUE.clear();
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution res = new ScaledResolution(mc);
        final int size = Math.min(Math.min(mc.field_71440_d, mc.field_71443_c), 64);
        mc.field_71460_t.func_78478_c();
        RenderHelper.func_74520_c();
        final float scale = size / (16.0f * res.func_78325_e());
        GlStateManager.func_179109_b(0.0f, 0.0f, -(scale * 100.0f));
        GlStateManager.func_179152_a(scale, scale, scale);
        final float oldZLevel = mc.func_175599_af().field_77023_b;
        mc.func_175599_af().field_77023_b = -50.0f;
        GlStateManager.func_179091_B();
        GlStateManager.func_179142_g();
        GlStateManager.func_179126_j();
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 770, 1);
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179118_c();
        int[] pixels = new int[size * size];
        final AffineTransform at = new AffineTransform();
        at.concatenate(AffineTransform.getScaleInstance(1.0, -1.0));
        at.concatenate(AffineTransform.getTranslateInstance(0.0, -size));
        final BufferedImage img = new BufferedImage(size, size, 2);
        for (final IconCallbackPair pair : queued) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179082_a(0.0f, 0.0f, 0.0f, 0.0f);
            GlStateManager.func_179086_m(16640);
            pair.icon.drawStatic(0, 0, 16, 16);
            GlStateManager.func_179121_F();
            try {
                final ByteBuffer buf = BufferUtils.createByteBuffer(size * size * 4);
                GL11.glReadBuffer(1029);
                GlStateManager.func_187434_L();
                GL11.glReadPixels(0, Minecraft.func_71410_x().field_71440_d - size, size, size, 32993, 5121, buf);
                buf.asIntBuffer().get(pixels);
                img.setRGB(0, 0, size, size, pixels, 0, size);
                final BufferedImage flipped = new BufferedImage(size, size, 2);
                final Graphics2D g = flipped.createGraphics();
                g.transform(at);
                g.drawImage(img, 0, 0, null);
                g.dispose();
                pixels = flipped.getRGB(0, 0, size, size, pixels, 0, size);
                final WritableImage image = new WritableImage(size, size);
                image.getPixelWriter().setPixels(0, 0, size, size, (PixelFormat)PixelFormat.getIntArgbInstance(), pixels, 0, size);
                IconRenderer.imageCache.put(pair.icon, (Image)image);
                pair.callback.imageLoaded(true, (Image)image);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        GlStateManager.func_179140_f();
        GlStateManager.func_179119_h();
        GlStateManager.func_179097_i();
        GlStateManager.func_179084_k();
        Minecraft.func_71410_x().func_175599_af().field_77023_b = oldZLevel;
    }
    
    static {
        QUEUE = new LinkedList<IconCallbackPair>();
        IconRenderer.nullImage = null;
        IconRenderer.imageCache = new HashMap<Icon, Image>();
    }
    
    private static class IconCallbackPair implements Runnable
    {
        private Icon icon;
        private ImageCallback callback;
        
        @Override
        public void run() {
            IconRenderer.QUEUE.add(this);
            FTBLibClientEventHandler.shouldRenderIcons = true;
        }
    }
}
