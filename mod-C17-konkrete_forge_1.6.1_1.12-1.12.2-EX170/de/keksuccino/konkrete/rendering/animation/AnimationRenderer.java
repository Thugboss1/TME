// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.rendering.animation;

import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.renderer.GlStateManager;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.stream.Stream;
import java.nio.file.Path;
import java.net.URI;
import java.util.Map;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.Comparator;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.util.Collection;
import java.util.Arrays;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.FileVisitOption;
import java.nio.file.FileSystems;
import java.util.Collections;
import org.apache.http.client.utils.URIBuilder;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.Iterator;
import de.keksuccino.konkrete.resources.ResourceUtils;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.nio.file.FileSystem;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public class AnimationRenderer implements IAnimationRenderer
{
    private String resourceDir;
    private int fps;
    private boolean loop;
    private int width;
    private int height;
    private int x;
    private int y;
    protected List<ResourceLocation> resources;
    private boolean stretch;
    private boolean hide;
    private volatile boolean done;
    private String modid;
    private static FileSystem jarFileSystem;
    private int frame;
    private long prevTime;
    protected float opacity;
    
    public AnimationRenderer(final String resourceDir, final int fps, final boolean loop, final int posX, final int posY, final int width, final int height, final String modid) {
        this.resources = new ArrayList<ResourceLocation>();
        this.stretch = false;
        this.hide = false;
        this.done = false;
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
        this.modid = modid;
        this.loadAnimationFrames();
    }
    
    private void loadAnimationFrames() {
        try {
            final List<String> resourcePaths = this.getAnimationResource(this.resourceDir, Minecraft.class);
            for (final String s : resourcePaths) {
                final String[] dir = ResourceUtils.splitToNamespaceAndPath(s, "/".charAt(0));
                this.resources.add(new ResourceLocation(dir[0], dir[1]));
            }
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
    
    private <T> List<String> getAnimationResource(final String path, final Class<T> c) throws URISyntaxException, IllegalArgumentException {
        final List<String> ltemp = new ArrayList<String>();
        final List<String> l = new ArrayList<String>();
        final List<String> paths = new ArrayList<String>();
        try {
            final Map<String, ModContainer> mods = Loader.instance().getIndexedModList();
            if (!mods.containsKey(this.modid)) {
                throw new IllegalArgumentException("No mod found with modid: " + this.modid);
            }
            final File f1 = mods.get(this.modid).getSource();
            boolean isIDE = true;
            if (f1.getPath().endsWith(".jar")) {
                isIDE = false;
            }
            if (!isIDE) {
                if (AnimationRenderer.jarFileSystem == null) {
                    final URI uri = new URIBuilder(f1.toURI()).setScheme("jar:file").build();
                    AnimationRenderer.jarFileSystem = FileSystems.newFileSystem(uri, Collections.emptyMap());
                }
                final Path path2 = AnimationRenderer.jarFileSystem.getPath("/assets/" + path + "/", new String[0]);
                final Stream<Path> pathStream = Files.walk(path2, 1, new FileVisitOption[0]);
                pathStream.forEach(p -> paths.add(p.getFileName().toString()));
                pathStream.close();
            }
            else {
                final URL url = c.getResource("/assets/" + path + "/");
                if (url == null) {
                    throw new IllegalArgumentException("Resource URL cannot be null!");
                }
                final File f2 = new File(url.toURI());
                if (f2 == null || !f2.exists()) {
                    throw new IllegalArgumentException("Resource path don't exists!");
                }
                paths.addAll(Arrays.asList(f2.list()));
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        for (final String s : paths) {
            if (s.toLowerCase().endsWith(".jpg") || s.toLowerCase().endsWith(".jpeg") || s.toLowerCase().endsWith(".png")) {
                ltemp.add(s);
            }
        }
        final CharacterFilter charFilter = CharacterFilter.getIntegerCharacterFiler();
        final List<String> nonNumberNames = new ArrayList<String>();
        final List<String> numberNames = new ArrayList<String>();
        for (final String s2 : ltemp) {
            final String name = com.google.common.io.Files.getNameWithoutExtension(s2);
            if (name != null) {
                final String digit = charFilter.filterForAllowedChars(name);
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
                final String s1 = com.google.common.io.Files.getNameWithoutExtension(o1);
                final String s2 = com.google.common.io.Files.getNameWithoutExtension(o2);
                if (s1 != null && s2 != null) {
                    final String n1 = charFilter.filterForAllowedChars(s1);
                    final String n2 = charFilter.filterForAllowedChars(s2);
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
            l.add(path + "/" + s2);
        }
        for (final String s2 : numberNames) {
            l.add(path + "/" + s2);
        }
        return l;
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
    
    @Override
    public void setOpacity(final float opacity) {
        this.opacity = opacity;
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
        return true;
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
    public void prepareAnimation() {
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
    
    static {
        AnimationRenderer.jarFileSystem = null;
    }
}
