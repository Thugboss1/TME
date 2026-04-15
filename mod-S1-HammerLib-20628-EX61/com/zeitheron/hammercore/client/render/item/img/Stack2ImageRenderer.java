// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.item.img;

import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.BufferUtils;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.ArrayList;
import java.awt.image.BufferedImage;
import java.util.function.Consumer;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.lib.zlib.tuple.ThreeTuple;
import java.util.List;

public class Stack2ImageRenderer
{
    public static final Stack2ImageRenderer INSTANCE;
    private List<ThreeTuple<ItemStack, Integer, Consumer<BufferedImage>>> queue;
    private int size;
    private float oldZLevel;
    
    public Stack2ImageRenderer() {
        this.queue = new ArrayList<ThreeTuple<ItemStack, Integer, Consumer<BufferedImage>>>();
    }
    
    public static void queueRenderer(final ItemStack stack, final int size, final Consumer<BufferedImage> done) {
        Stack2ImageRenderer.INSTANCE.queue.add(new ThreeTuple<ItemStack, Integer, Consumer<BufferedImage>>(stack, size, done));
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onFrameStart(final TickEvent.RenderTickEvent e) {
        if (e.phase == TickEvent.Phase.START && !this.queue.isEmpty()) {
            final ThreeTuple<ItemStack, Integer, Consumer<BufferedImage>> data = this.queue.remove(0);
            if (!data.get1().func_190926_b() && data.get2() > 0) {
                final BufferedImage i = this.bulkRender(data.get1(), data.get2());
                final Consumer<BufferedImage> callback = data.get3();
                if (callback != null) {
                    callback.accept(i);
                }
            }
        }
    }
    
    public BufferedImage bulkRender(final ItemStack is, final int size) {
        final long lastUpdate = 0L;
        this.setUpRenderState(size);
        final BufferedImage img = this.render(is);
        this.tearDownRenderState();
        return img;
    }
    
    private BufferedImage render(final ItemStack is) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179082_a(0.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179086_m(16640);
        mc.func_175599_af().func_180450_b(is, 0, 0);
        GlStateManager.func_179121_F();
        try {
            return createFlipped(this.readPixels(this.size, this.size));
        }
        catch (final InterruptedException e) {
            return null;
        }
    }
    
    private void setUpRenderState(final int desiredSize) {
        final Minecraft mc = Minecraft.func_71410_x();
        final ScaledResolution res = new ScaledResolution(mc);
        this.size = Math.min(Math.min(mc.field_71440_d, mc.field_71443_c), desiredSize);
        mc.field_71460_t.func_78478_c();
        RenderHelper.func_74520_c();
        final float scale = this.size / (16.0f * res.func_78325_e());
        GlStateManager.func_179109_b(0.0f, 0.0f, -(scale * 100.0f));
        GlStateManager.func_179152_a(scale, scale, scale);
        this.oldZLevel = mc.func_175599_af().field_77023_b;
        mc.func_175599_af().field_77023_b = -50.0f;
        GlStateManager.func_179091_B();
        GlStateManager.func_179142_g();
        GlStateManager.func_179126_j();
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 770, 1);
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179118_c();
    }
    
    private void tearDownRenderState() {
        GlStateManager.func_179140_f();
        GlStateManager.func_179119_h();
        GlStateManager.func_179097_i();
        GlStateManager.func_179084_k();
        Minecraft.func_71410_x().func_175599_af().field_77023_b = this.oldZLevel;
    }
    
    public BufferedImage readPixels(final int width, final int height) throws InterruptedException {
        final ByteBuffer buf = BufferUtils.createByteBuffer(width * height * 4);
        GL11.glReadPixels(0, Minecraft.func_71410_x().field_71440_d - height, width, height, 32993, 5121, buf);
        final BufferedImage img = new BufferedImage(width, height, 2);
        final int[] pixels = new int[width * height];
        buf.asIntBuffer().get(pixels);
        img.setRGB(0, 0, width, height, pixels, 0, width);
        return img;
    }
    
    private static BufferedImage createFlipped(final BufferedImage image) {
        final AffineTransform at = new AffineTransform();
        at.concatenate(AffineTransform.getScaleInstance(1.0, -1.0));
        at.concatenate(AffineTransform.getTranslateInstance(0.0, -image.getHeight()));
        return createTransformed(image, at);
    }
    
    private static BufferedImage createTransformed(final BufferedImage image, final AffineTransform at) {
        final BufferedImage newImage = new BufferedImage(image.getWidth(), image.getHeight(), 2);
        final Graphics2D g = newImage.createGraphics();
        g.transform(at);
        g.drawImage(image, 0, 0, null);
        g.dispose();
        return newImage;
    }
    
    static {
        INSTANCE = new Stack2ImageRenderer();
    }
}
