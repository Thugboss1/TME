// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.animation;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import javax.imageio.ImageIO;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;

public class ResourcePackAnimationRenderer implements IAnimationRenderer
{
    protected String resourceNamespace;
    protected List<String> frameNames;
    protected int fps;
    protected boolean loop;
    protected int width;
    protected int height;
    protected int x;
    protected int y;
    public List<ResourceLocation> resources;
    protected boolean stretch;
    protected boolean hide;
    protected volatile boolean done;
    private int frame;
    private long prevTime;
    protected float opacity;
    private boolean ready;
    protected boolean sizeSet;
    
    public ResourcePackAnimationRenderer(@Nullable final String resourceNamespace, final List<String> frameNames, final int fps, final boolean loop, final int posX, final int posY, final int width, final int height) {
        this.resources = new ArrayList<ResourceLocation>();
        this.stretch = false;
        this.hide = false;
        this.done = false;
        this.frame = 0;
        this.prevTime = 0L;
        this.opacity = 1.0f;
        this.ready = false;
        this.sizeSet = false;
        this.fps = fps;
        this.loop = loop;
        this.x = posX;
        this.y = posY;
        this.width = width;
        this.height = height;
        this.resourceNamespace = resourceNamespace;
        this.frameNames = frameNames;
        this.loadAnimationFrames();
    }
    
    private void loadAnimationFrames() {
        try {
            for (final String s : this.frameNames) {
                ResourceLocation r;
                if (this.resourceNamespace == null) {
                    r = new ResourceLocation(s);
                }
                else {
                    r = new ResourceLocation(this.resourceNamespace, s);
                }
                this.resources.add(r);
            }
            this.ready = true;
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void render() {
        if (this.resources != null && !this.resources.isEmpty() && this.ready) {
            if (this.fps < 0) {
                this.fps = -1;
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
            else if (this.prevTime + 1000 / this.fps <= time) {
                this.updateFrame(time);
            }
        }
    }
    
    protected void renderFrame() {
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
        Minecraft.func_71410_x().func_110434_K().func_110577_a((ResourceLocation)this.resources.get(this.frame));
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.opacity);
        GuiIngame.func_146110_a(x2, y2, 0.0f, 0.0f, w, h, (float)w, (float)h);
        GlStateManager.func_179084_k();
    }
    
    public void setOpacity(final float opacity) {
        this.opacity = opacity;
    }
    
    private void updateFrame(final long time) {
        ++this.frame;
        this.prevTime = time;
    }
    
    public void resetAnimation() {
        this.frame = 0;
        this.prevTime = 0L;
        this.done = false;
    }
    
    public void setStretchImageToScreensize(final boolean b) {
        this.stretch = b;
    }
    
    public void setHideAfterLastFrame(final boolean b) {
        this.hide = b;
    }
    
    public boolean isFinished() {
        return this.done;
    }
    
    public void setWidth(final int width) {
        this.width = width;
    }
    
    public void setHeight(final int height) {
        this.height = height;
    }
    
    public int currentFrame() {
        return this.frame;
    }
    
    public boolean isReady() {
        return this.ready;
    }
    
    public void setPosX(final int x) {
        this.x = x;
    }
    
    public void setPosY(final int y) {
        this.y = y;
    }
    
    public int animationFrames() {
        return this.resources.size();
    }
    
    public List<ResourceLocation> getAnimationFrames() {
        return this.resources;
    }
    
    public String getPath() {
        return this.resourceNamespace;
    }
    
    public void setFPS(final int fps) {
        this.fps = fps;
    }
    
    public int getFPS() {
        return this.fps;
    }
    
    public void setLooped(final boolean b) {
        this.loop = b;
    }
    
    public void prepareAnimation() {
    }
    
    public boolean isGettingLooped() {
        return this.loop;
    }
    
    public boolean isStretchedToStreensize() {
        return this.stretch;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public int getPosX() {
        return this.x;
    }
    
    public int getPosY() {
        return this.y;
    }
    
    public boolean setupAnimationSize() {
        if (this.sizeSet) {
            return true;
        }
        try {
            final List<ResourceLocation> l = this.getAnimationFrames();
            if (!l.isEmpty()) {
                final ResourceLocation r = l.get(0);
                final IResource res = Minecraft.func_71410_x().func_110442_L().func_110536_a(r);
                if (res != null) {
                    final InputStream in = res.func_110527_b();
                    if (in != null) {
                        final BufferedImage i = ImageIO.read(in);
                        this.width = i.getWidth();
                        this.height = i.getHeight();
                        System.out.println("[FANCYMENU] Successfully updated width and height for resource pack animation: " + this.resourceNamespace);
                        return this.sizeSet = true;
                    }
                }
            }
        }
        catch (final Exception ex) {}
        System.err.println("[FANCYMENU] ERROR: Failed to update width and height for resource pack animation: " + this.resourceNamespace);
        return false;
    }
}
