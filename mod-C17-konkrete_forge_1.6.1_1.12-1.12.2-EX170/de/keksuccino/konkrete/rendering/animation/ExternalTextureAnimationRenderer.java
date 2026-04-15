// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.rendering.animation;

import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.Comparator;
import java.util.Collections;
import com.google.common.io.Files;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.io.File;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import java.util.List;

public class ExternalTextureAnimationRenderer implements IAnimationRenderer
{
    private String resourceDir;
    private int fps;
    private boolean loop;
    private int width;
    private int height;
    private int x;
    private int y;
    private List<ExternalTextureResourceLocation> resources;
    private List<String> resourcePaths;
    private boolean stretch;
    private boolean hide;
    private volatile boolean done;
    private volatile boolean ready;
    private int frame;
    private long prevTime;
    protected float opacity;
    
    public ExternalTextureAnimationRenderer(final String resourceDir, final int fps, final boolean loop, final int posX, final int posY, final int width, final int height) {
        this.resources = new ArrayList<ExternalTextureResourceLocation>();
        this.resourcePaths = new ArrayList<String>();
        this.stretch = false;
        this.hide = false;
        this.done = false;
        this.ready = false;
        this.frame = 0;
        this.prevTime = 0L;
        this.opacity = 1.0f;
        this.fps = fps;
        this.loop = loop;
        this.x = posX;
        this.y = posY;
        this.width = width;
        this.height = height;
        this.resourceDir = resourceDir;
    }
    
    public ExternalTextureAnimationRenderer(final int fps, final boolean loop, final int posX, final int posY, final int width, final int height, final String... resourcePaths) {
        this.resources = new ArrayList<ExternalTextureResourceLocation>();
        this.resourcePaths = new ArrayList<String>();
        this.stretch = false;
        this.hide = false;
        this.done = false;
        this.ready = false;
        this.frame = 0;
        this.prevTime = 0L;
        this.opacity = 1.0f;
        this.fps = fps;
        this.loop = loop;
        this.x = posX;
        this.y = posY;
        this.width = width;
        this.height = height;
        this.resourcePaths.addAll(Arrays.asList(resourcePaths));
    }
    
    @Override
    public void prepareAnimation() {
        try {
            final List<String> pathsFinal = new ArrayList<String>();
            if (this.resourcePaths.isEmpty()) {
                final File f = new File(this.resourceDir);
                if (f.isDirectory() && f.exists()) {
                    for (final File in : f.listFiles()) {
                        if (isValidFrame(in)) {
                            pathsFinal.add(in.getPath());
                        }
                    }
                }
            }
            else {
                for (final String s : this.resourcePaths) {
                    final File in2 = new File(s);
                    if (isValidFrame(in2)) {
                        pathsFinal.add(in2.getPath());
                    }
                }
            }
            final CharacterFilter c = CharacterFilter.getIntegerCharacterFiler();
            final List<String> nonNumberNames = new ArrayList<String>();
            final List<String> numberNames = new ArrayList<String>();
            for (final String s2 : pathsFinal) {
                final String name = Files.getNameWithoutExtension(s2);
                if (name != null) {
                    final String digit = c.filterForAllowedChars(name);
                    if (!digit.equals("")) {
                        numberNames.add(s2);
                    }
                    else {
                        nonNumberNames.add(s2);
                    }
                }
            }
            Collections.sort(nonNumberNames, String.CASE_INSENSITIVE_ORDER);
            Collections.sort(numberNames, new Comparator<String>() {
                @Override
                public int compare(final String o1, final String o2) {
                    final String s1 = Files.getNameWithoutExtension(o1);
                    final String s2 = Files.getNameWithoutExtension(o2);
                    if (s1 != null && s2 != null) {
                        final String n1 = c.filterForAllowedChars(s1);
                        final String n2 = c.filterForAllowedChars(s2);
                        if (MathUtils.isInteger(n1) && MathUtils.isInteger(n2)) {
                            final int i1 = Integer.parseInt(n1);
                            final int i2 = Integer.parseInt(n2);
                            if (i1 > i2) {
                                return 1;
                            }
                            if (i1 < i2) {
                                return -1;
                            }
                            return 0;
                        }
                    }
                    return 0;
                }
            });
            for (final String s2 : nonNumberNames) {
                final File in3 = new File(s2);
                final ExternalTextureResourceLocation er = new ExternalTextureResourceLocation(in3.getAbsolutePath());
                er.loadTexture();
                if (er.isReady()) {
                    this.resources.add(er);
                }
            }
            for (final String s2 : numberNames) {
                final File in3 = new File(s2);
                final ExternalTextureResourceLocation er = new ExternalTextureResourceLocation(in3.getAbsolutePath());
                er.loadTexture();
                if (er.isReady()) {
                    this.resources.add(er);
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
            this.ready = true;
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void render() {
        if (this.resources == null || this.resources.isEmpty()) {
            return;
        }
        if (!this.ready) {
            return;
        }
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
        final ExternalTextureResourceLocation r = this.resources.get(this.frame);
        if (!r.isReady()) {
            r.loadTexture();
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(r.getResourceLocation());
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
    
    private static boolean isValidFrame(final File f) {
        if (!f.exists() || !f.isFile()) {
            return false;
        }
        final String name = f.getName();
        if (!name.endsWith(".jpg") && !name.endsWith(".jpeg") && !name.endsWith(".png")) {
            System.out.println("############## ERROR [FANCYMENU] ##############");
            System.out.println("Invalid animation frame found! Unsupported filetype! Only JPG/JPEG and PNG are supported!");
            System.out.println("Frame path: " + f.getPath());
            System.out.println("###############################################");
            return false;
        }
        return true;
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
}
