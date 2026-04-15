// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.rendering.animation;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import java.io.ByteArrayOutputStream;
import de.keksuccino.konkrete.rendering.GifDecoder;
import java.io.FileInputStream;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import java.io.InputStream;
import com.google.common.io.Files;
import java.io.File;
import java.util.ArrayList;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import java.util.List;

public class ExternalGifAnimationRenderer implements IAnimationRenderer
{
    private String resourceDir;
    private int fps;
    private boolean loop;
    private int width;
    private int height;
    private int x;
    private int y;
    private List<ExternalTextureResourceLocation> resources;
    private List<Integer> delays;
    private boolean stretch;
    private boolean hide;
    private volatile boolean done;
    private volatile boolean ready;
    private int frame;
    private long prevTime;
    protected float opacity;
    
    public ExternalGifAnimationRenderer(final String resourcePath, final boolean loop, final int posX, final int posY, final int width, final int height) {
        this.fps = 0;
        this.resources = new ArrayList<ExternalTextureResourceLocation>();
        this.delays = new ArrayList<Integer>();
        this.stretch = false;
        this.hide = false;
        this.done = false;
        this.ready = false;
        this.frame = 0;
        this.prevTime = 0L;
        this.opacity = 1.0f;
        this.loop = loop;
        this.x = posX;
        this.y = posY;
        this.width = width;
        this.height = height;
        this.resourceDir = resourcePath;
    }
    
    @Override
    public void prepareAnimation() {
        if (this.ready) {
            return;
        }
        try {
            final File f = new File(this.resourceDir);
            if (f.exists() && f.isFile() && Files.getFileExtension(f.getName()).equalsIgnoreCase("gif")) {
                this.resources.clear();
                this.delays.clear();
                for (final GifFramePackage g : getGifFrames(this.resourceDir)) {
                    final ExternalTextureResourceLocation er = new ExternalTextureResourceLocation(g.gif);
                    er.loadTexture();
                    if (er.isReady()) {
                        this.resources.add(er);
                        this.delays.add(g.delay);
                    }
                }
                if (!this.resources.isEmpty()) {
                    if (this.width == 0) {
                        this.width = this.resources.get(0).getWidth();
                    }
                    if (this.height == 0) {
                        this.height = this.resources.get(0).getHeight();
                    }
                }
            }
            else {
                System.out.println("################ ERROR [KONKRETE] ################");
                System.out.println("Unable to load GIF animation from " + this.resourceDir + "!");
                System.out.println("File not found or isn't a GIF!");
                System.out.println("###################################################");
            }
            this.ready = true;
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void render() {
        if (this.resources == null || this.resources.isEmpty()) {
            this.done = true;
            return;
        }
        if (!this.ready) {
            return;
        }
        if (this.frame > this.resources.size() - 1) {
            if (this.loop) {
                this.resetAnimation();
            }
            else {
                this.done = true;
                if (this.hide) {
                    return;
                }
                this.frame = this.resources.size() - 1;
            }
        }
        this.renderFrame();
        final long time = System.currentTimeMillis();
        if (this.fps == -1) {
            this.updateFrame(time);
        }
        else if (this.fps == 0) {
            if (this.prevTime + this.delays.get(this.frame) * 10 <= time) {
                this.updateFrame(time);
            }
        }
        else if (this.prevTime + 1000 / this.fps <= time) {
            this.updateFrame(time);
        }
    }
    
    private void renderFrame() {
        int h = this.height;
        int w = this.width;
        int x2 = this.x;
        int y2 = this.y;
        if (this.stretch) {
            h = Minecraft.func_71410_x().field_71462_r.field_146295_m;
            w = Minecraft.func_71410_x().field_71462_r.field_146294_l;
            x2 = 0;
            y2 = 0;
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.resources.get(this.frame).getResourceLocation());
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.opacity);
        GuiIngame.func_146110_a(x2, y2, 0.0f, 0.0f, w, h, (float)w, (float)h);
        GlStateManager.func_179084_k();
    }
    
    @Override
    public void setOpacity(final float opacity) {
        this.opacity = opacity;
    }
    
    public float getOpacity() {
        return this.opacity;
    }
    
    private void updateFrame(final long time) {
        ++this.frame;
        this.prevTime = time;
    }
    
    @Override
    public void resetAnimation() {
        this.frame = 0;
        this.prevTime = 0L;
        this.done = false;
    }
    
    @Override
    public void setStretchImageToScreensize(final boolean b) {
        this.stretch = b;
    }
    
    @Override
    public void setHideAfterLastFrame(final boolean b) {
        this.hide = b;
    }
    
    @Override
    public boolean isFinished() {
        return this.done;
    }
    
    @Override
    public void setWidth(final int width) {
        this.width = width;
    }
    
    @Override
    public void setHeight(final int height) {
        this.height = height;
    }
    
    @Override
    public int currentFrame() {
        return this.frame;
    }
    
    @Override
    public boolean isReady() {
        return this.ready;
    }
    
    @Override
    public void setPosX(final int x) {
        this.x = x;
    }
    
    @Override
    public void setPosY(final int y) {
        this.y = y;
    }
    
    @Override
    public int animationFrames() {
        return this.resources.size();
    }
    
    @Override
    public String getPath() {
        return this.resourceDir;
    }
    
    @Override
    public void setFPS(final int fps) {
        this.fps = fps;
    }
    
    @Override
    public int getFPS() {
        return this.fps;
    }
    
    @Override
    public void setLooped(final boolean b) {
        this.loop = b;
    }
    
    @Override
    public boolean isGettingLooped() {
        return this.loop;
    }
    
    @Override
    public boolean isStretchedToStreensize() {
        return this.stretch;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public int getPosX() {
        return this.x;
    }
    
    @Override
    public int getPosY() {
        return this.y;
    }
    
    private static List<GifFramePackage> getGifFrames(final String gifPath) {
        final File f = new File(gifPath);
        final List<GifFramePackage> l = new ArrayList<GifFramePackage>();
        try {
            if (f.exists() && f.isFile() && Files.getFileExtension(f.getName()).equalsIgnoreCase("gif")) {
                final FileInputStream is = new FileInputStream(f);
                final GifDecoder.GifImage gif = GifDecoder.read(is);
                for (int noi = gif.getFrameCount(), i = 0; i < noi; ++i) {
                    try {
                        final int delay = gif.getDelay(i);
                        final BufferedImage image = gif.getFrame(i);
                        final ByteArrayOutputStream os = new ByteArrayOutputStream();
                        ImageIO.write(image, "PNG", os);
                        final ByteArrayInputStream bis = new ByteArrayInputStream(os.toByteArray());
                        l.add(new GifFramePackage(bis, delay));
                    }
                    catch (final Exception e) {
                        System.out.println("################ ERROR [KONKRETE] ################");
                        System.out.println("An error happened while trying to read frame " + (i + 1) + " of GIF file '" + gifPath + "'!");
                        System.out.println("This most probably happened because the GIF is slightly corrupted. Reconverting it could fix this.");
                        System.out.println("###################################################");
                        e.printStackTrace();
                    }
                }
            }
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
        return l;
    }
    
    public static class GifFramePackage
    {
        ByteArrayInputStream gif;
        int delay;
        
        public GifFramePackage(final ByteArrayInputStream gif, final int delay) {
            this.gif = gif;
            this.delay = delay;
        }
    }
}
