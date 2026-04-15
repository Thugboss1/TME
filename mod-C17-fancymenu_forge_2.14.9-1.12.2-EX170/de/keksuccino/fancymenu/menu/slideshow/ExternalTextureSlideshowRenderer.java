// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.slideshow;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Collections;
import java.util.Arrays;
import de.keksuccino.konkrete.properties.PropertiesSet;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import java.io.File;
import java.util.ArrayList;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import java.util.List;
import net.minecraft.client.gui.Gui;

public class ExternalTextureSlideshowRenderer extends Gui
{
    protected List<ExternalTextureResourceLocation> images;
    protected ExternalTextureResourceLocation overlay_texture;
    protected String name;
    public String dir;
    protected boolean prepared;
    protected double imageDuration;
    protected float fadeSpeed;
    public int width;
    public int height;
    public int x;
    public int y;
    protected float opacity;
    protected int imageTick;
    protected long opacityTick;
    protected long lastChange;
    protected boolean firstLoop;
    public float slideshowOpacity;
    protected ExternalTextureResourceLocation previous;
    protected ExternalTextureResourceLocation current;
    
    public ExternalTextureSlideshowRenderer(final String slideshowDir) {
        this.images = new ArrayList<ExternalTextureResourceLocation>();
        this.name = null;
        this.prepared = false;
        this.imageDuration = 10.0;
        this.fadeSpeed = 1.0f;
        this.width = 50;
        this.height = 50;
        this.x = 0;
        this.y = 0;
        this.opacity = 1.0f;
        this.imageTick = -1;
        this.opacityTick = -1L;
        this.lastChange = -1L;
        this.firstLoop = true;
        this.slideshowOpacity = 1.0f;
        this.dir = slideshowDir;
        final File props = new File(this.dir + "/properties.txt");
        if (props.exists()) {
            final PropertiesSet s = PropertiesSerializer.getProperties(props.getPath());
            if (s != null) {
                final List<PropertiesSection> l = s.getPropertiesOfType("slideshow-meta");
                if (l != null && !l.isEmpty()) {
                    this.name = l.get(0).getEntryValue("name");
                    if (this.name == null) {
                        System.out.println("############## ERROR [FANCYMENU] ##############");
                        System.out.println("Missing 'name' value in properties file for slideshow: " + this.dir);
                        System.out.println("###############################################");
                    }
                    final String dur = l.get(0).getEntryValue("duration");
                    if (dur != null && MathUtils.isDouble(dur)) {
                        this.imageDuration = Double.parseDouble(dur);
                    }
                    final String fs = l.get(0).getEntryValue("fadespeed");
                    if (fs != null && MathUtils.isFloat(fs)) {
                        float f = Float.parseFloat(fs);
                        if (f < 0.0f) {
                            f = 0.0f;
                        }
                        this.fadeSpeed = f;
                    }
                    final String sx = l.get(0).getEntryValue("x");
                    if (sx != null && MathUtils.isInteger(sx)) {
                        this.x = Integer.parseInt(sx);
                    }
                    final String sy = l.get(0).getEntryValue("y");
                    if (sy != null && MathUtils.isInteger(sy)) {
                        this.y = Integer.parseInt(sy);
                    }
                    final String sw = l.get(0).getEntryValue("width");
                    if (sw != null && MathUtils.isInteger(sw)) {
                        this.width = Integer.parseInt(sw);
                    }
                    final String sh = l.get(0).getEntryValue("height");
                    if (sh != null && MathUtils.isInteger(sh)) {
                        this.height = Integer.parseInt(sh);
                    }
                }
                else {
                    System.out.println("############## ERROR [FANCYMENU] ##############");
                    System.out.println("Missing 'slideshow-meta' section in properties file for slideshow: " + this.dir);
                    System.out.println("###############################################");
                }
            }
            else {
                System.out.println("############## ERROR [FANCYMENU] ##############");
                System.out.println("An error happened while trying to get properties for slideshow: " + this.dir);
                System.out.println("###############################################");
            }
        }
        else {
            System.out.println("############## ERROR [FANCYMENU] ##############");
            System.out.println("Properties file not found for slideshow: " + this.dir);
            System.out.println("###############################################");
        }
    }
    
    public void prepareSlideshow() {
        if (!this.prepared && this.name != null) {
            final File imagesDir = new File(this.dir + "/images");
            if (imagesDir.exists() && imagesDir.isDirectory()) {
                final String[] list = imagesDir.list();
                final List<String> images = Arrays.asList(list);
                if (!images.isEmpty()) {
                    Collections.sort(images, String.CASE_INSENSITIVE_ORDER);
                    for (final String s : images) {
                        final File f = new File(imagesDir.getPath() + "/" + s);
                        if (f.exists() && f.isFile() && (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".png"))) {
                            final ExternalTextureResourceLocation r = new ExternalTextureResourceLocation(f.getPath());
                            this.images.add(r);
                        }
                    }
                    final File overlay = new File(this.dir + "/overlay.png");
                    if (overlay.exists()) {
                        this.overlay_texture = new ExternalTextureResourceLocation(overlay.getPath());
                    }
                }
                this.prepared = true;
            }
        }
    }
    
    public void render() {
        try {
            if (!this.images.isEmpty()) {
                this.tick();
                this.renderCurrent();
                this.renderPrevious();
                this.renderOverlay();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void tick() {
        if (!this.images.isEmpty()) {
            final long time = System.currentTimeMillis();
            long duration = (long)(1000.0 * this.imageDuration);
            final long opacityTickSpeed = 25L;
            if (this.firstLoop) {
                duration /= 2L;
            }
            if (this.previous == null && this.lastChange + duration < time) {
                ++this.imageTick;
                if (this.imageTick > this.images.size() - 1) {
                    this.imageTick = 0;
                }
                this.lastChange = time;
                this.opacity = 1.0f;
                this.previous = this.current;
                this.current = this.images.get(this.imageTick);
            }
            if (this.previous != null && this.opacity > 0.0f) {
                this.firstLoop = false;
                if (this.opacityTick + opacityTickSpeed < time) {
                    this.opacityTick = time;
                    this.opacity -= 0.005f * this.fadeSpeed;
                    if (this.opacity < 0.0f) {
                        this.opacity = 0.0f;
                    }
                }
            }
            else {
                this.previous = null;
            }
        }
    }
    
    protected void renderPrevious() {
        if (this.previous != null && this.current != this.previous) {
            if (!this.previous.isReady()) {
                this.previous.loadTexture();
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179147_l();
            float o = this.opacity;
            if (o > this.slideshowOpacity) {
                o = this.slideshowOpacity;
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, o);
            final ResourceLocation r = this.previous.getResourceLocation();
            if (r != null) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(r);
                func_146110_a(this.x, this.y, 0.0f, 0.0f, this.width, this.height, (float)this.width, (float)this.height);
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
        }
    }
    
    protected void renderCurrent() {
        if (this.current != null) {
            if (!this.current.isReady()) {
                this.current.loadTexture();
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.slideshowOpacity);
            final ResourceLocation r = this.current.getResourceLocation();
            if (r != null) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(r);
                func_146110_a(this.x, this.y, 0.0f, 0.0f, this.width, this.height, (float)this.width, (float)this.height);
            }
        }
    }
    
    protected void renderOverlay() {
        if (this.overlay_texture != null) {
            if (!this.overlay_texture.isReady()) {
                this.overlay_texture.loadTexture();
            }
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final ResourceLocation r = this.overlay_texture.getResourceLocation();
            if (r != null) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(r);
                func_146110_a(this.x, this.y, 0.0f, 0.0f, this.width, this.height, (float)this.width, (float)this.height);
            }
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setDuration(final double duration) {
        this.imageDuration = duration;
    }
    
    public void setFadeSpeed(float speed) {
        if (speed < 0.0f) {
            speed = 0.0f;
        }
        this.fadeSpeed = speed;
    }
    
    public boolean isReady() {
        return this.prepared;
    }
}
