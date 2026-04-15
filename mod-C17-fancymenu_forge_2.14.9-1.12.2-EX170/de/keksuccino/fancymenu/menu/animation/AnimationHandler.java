// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.animation;

import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.konkrete.file.FileUtils;
import java.util.HashMap;
import java.util.Collection;
import de.keksuccino.konkrete.properties.PropertiesSet;
import de.keksuccino.fancymenu.menu.animation.exceptions.AnimationNotFoundException;
import java.util.Collections;
import java.util.Comparator;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import java.util.Map;

public class AnimationHandler
{
    private static Map<String, AnimationData> animations;
    private static List<String> custom;
    protected static boolean ready;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new AnimationHandlerEvents());
    }
    
    public static void registerAnimation(final IAnimationRenderer animation, final String name, final AnimationData.Type type) {
        if (!AnimationHandler.animations.containsKey(name)) {
            AnimationHandler.animations.put(name, new AnimationData(animation, name, type));
            if (type == AnimationData.Type.EXTERNAL) {
                AnimationHandler.custom.add(name);
            }
        }
        else {
            FancyMenu.LOGGER.error("[FANCYMENU] AnimationHandler: ERROR: Duplicate animation name: " + name);
        }
    }
    
    public static void unregisterAnimation(final IAnimationRenderer animation) {
        AnimationData d = null;
        for (final AnimationData a : AnimationHandler.animations.values()) {
            if (a.animation == animation) {
                d = a;
                break;
            }
        }
        if (d != null) {
            unregisterAnimation(d.name);
        }
    }
    
    public static void unregisterAnimation(final String name) {
        if (animationExists(name)) {
            AnimationHandler.animations.remove(name);
            if (AnimationHandler.custom.contains(name)) {
                AnimationHandler.custom.remove(name);
            }
        }
    }
    
    public static void loadCustomAnimations() {
        final File f = FancyMenu.getAnimationPath();
        if (!f.exists() || !f.isDirectory()) {
            return;
        }
        AnimationHandler.ready = false;
        clearCustomAnimations();
        for (final File a : f.listFiles()) {
            String name = null;
            String mainAudio = null;
            String introAudio = null;
            int fps = 0;
            boolean loop = true;
            final int width = 0;
            final int height = 0;
            final int x = 0;
            final int y = 0;
            boolean replayIntro = false;
            final List<String> frameNamesMain = new ArrayList<String>();
            final List<String> frameNamesIntro = new ArrayList<String>();
            String resourceNamespace = null;
            if (a.isDirectory()) {
                final File p = new File(a.getAbsolutePath().replace("\\", "/") + "/animation.properties");
                if (p.exists()) {
                    final PropertiesSet props = PropertiesSerializer.getProperties(p.getPath());
                    if (props != null) {
                        final List<PropertiesSection> metas = props.getPropertiesOfType("animation-meta");
                        if (!metas.isEmpty()) {
                            final PropertiesSection m = metas.get(0);
                            name = m.getEntryValue("name");
                            if (name != null) {
                                final String fpsString = m.getEntryValue("fps");
                                if (fpsString != null && MathUtils.isInteger(fpsString)) {
                                    fps = Integer.parseInt(fpsString);
                                }
                                final String loopString = m.getEntryValue("loop");
                                if (loopString != null && loopString.equalsIgnoreCase("false")) {
                                    loop = false;
                                }
                                final String replayString = m.getEntryValue("replayintro");
                                if (replayString != null && replayString.equalsIgnoreCase("true")) {
                                    replayIntro = true;
                                }
                                resourceNamespace = m.getEntryValue("namespace");
                                if (resourceNamespace != null) {
                                    final List<PropertiesSection> mainFrameSecs = props.getPropertiesOfType("frames-main");
                                    if (!mainFrameSecs.isEmpty()) {
                                        final PropertiesSection mainFrames = mainFrameSecs.get(0);
                                        final Map<String, String> mainFramesMap = mainFrames.getEntries();
                                        final List<String> mainFrameKeys = new ArrayList<String>();
                                        for (final Map.Entry<String, String> me : mainFramesMap.entrySet()) {
                                            if (me.getKey().startsWith("frame_")) {
                                                final String frameNumber = me.getKey().split("[_]", 2)[1];
                                                if (!MathUtils.isInteger(frameNumber)) {
                                                    continue;
                                                }
                                                mainFrameKeys.add(me.getKey());
                                            }
                                        }
                                        Collections.sort(mainFrameKeys, new Comparator<String>() {
                                            @Override
                                            public int compare(final String o1, final String o2) {
                                                final String n1 = o1.split("[_]", 2)[1];
                                                final String n2 = o2.split("[_]", 2)[1];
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
                                        });
                                        for (final String s : mainFrameKeys) {
                                            frameNamesMain.add("frames_main/" + mainFramesMap.get(s));
                                        }
                                        final List<PropertiesSection> introFrameSecs = props.getPropertiesOfType("frames-intro");
                                        if (!introFrameSecs.isEmpty()) {
                                            final PropertiesSection introFrames = introFrameSecs.get(0);
                                            final Map<String, String> introFramesMap = introFrames.getEntries();
                                            final List<String> introFrameKeys = new ArrayList<String>();
                                            for (final Map.Entry<String, String> me2 : introFramesMap.entrySet()) {
                                                if (me2.getKey().startsWith("frame_")) {
                                                    final String frameNumber2 = me2.getKey().split("[_]", 2)[1];
                                                    if (!MathUtils.isInteger(frameNumber2)) {
                                                        continue;
                                                    }
                                                    introFrameKeys.add(me2.getKey());
                                                }
                                            }
                                            Collections.sort(introFrameKeys, new Comparator<String>() {
                                                @Override
                                                public int compare(final String o1, final String o2) {
                                                    final String n1 = o1.split("[_]", 2)[1];
                                                    final String n2 = o2.split("[_]", 2)[1];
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
                                            });
                                            for (final String s2 : introFrameKeys) {
                                                frameNamesIntro.add("frames_intro/" + introFramesMap.get(s2));
                                            }
                                        }
                                        final File audio1 = new File(a.getAbsolutePath().replace("\\", "/") + "/audio/mainaudio.wav");
                                        if (audio1.exists()) {
                                            mainAudio = audio1.getPath();
                                        }
                                        final File audio2 = new File(a.getAbsolutePath().replace("\\", "/") + "/audio/introaudio.wav");
                                        if (audio2.exists()) {
                                            introAudio = audio2.getPath();
                                        }
                                        if (name != null) {
                                            final File gifIntro = new File(a.getPath() + "/intro.gif");
                                            final File gifAni = new File(a.getPath() + "/animation.gif");
                                            IAnimationRenderer in = null;
                                            IAnimationRenderer an = null;
                                            if (!frameNamesIntro.isEmpty() && !frameNamesMain.isEmpty()) {
                                                in = (IAnimationRenderer)new ResourcePackAnimationRenderer(resourceNamespace, frameNamesIntro, fps, loop, 0, 0, 100, 100);
                                                an = (IAnimationRenderer)new ResourcePackAnimationRenderer(resourceNamespace, frameNamesMain, fps, loop, 0, 0, 100, 100);
                                            }
                                            else if (!frameNamesMain.isEmpty()) {
                                                an = (IAnimationRenderer)new ResourcePackAnimationRenderer(resourceNamespace, frameNamesMain, fps, loop, 0, 0, 100, 100);
                                            }
                                            try {
                                                if (in != null && an != null) {
                                                    final AdvancedAnimation ani = new AdvancedAnimation(in, an, introAudio, mainAudio, replayIntro);
                                                    ani.propertiesPath = a.getPath();
                                                    registerAnimation((IAnimationRenderer)ani, name, AnimationData.Type.EXTERNAL);
                                                    ani.prepareAnimation();
                                                    FancyMenu.LOGGER.info("[FANCYMENU] AnimationHandler: Animation registered: " + name + "");
                                                }
                                                else if (an != null) {
                                                    final AdvancedAnimation ani = new AdvancedAnimation(null, an, introAudio, mainAudio, false);
                                                    ani.propertiesPath = a.getPath();
                                                    registerAnimation((IAnimationRenderer)ani, name, AnimationData.Type.EXTERNAL);
                                                    ani.prepareAnimation();
                                                    FancyMenu.LOGGER.info("[FANCYMENU] AnimationHandler: Animation registered: " + name + "");
                                                }
                                                else {
                                                    FancyMenu.LOGGER.error("[FANCYMENU] AnimationHandler: ERROR: This is not a valid animation: " + name);
                                                }
                                            }
                                            catch (final AnimationNotFoundException e) {
                                                e.printStackTrace();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static List<String> getCustomAnimationNames() {
        final List<String> l = new ArrayList<String>();
        l.addAll(AnimationHandler.custom);
        return l;
    }
    
    private static String getIntroPath(final String path) {
        final File f = new File(path + "/intro");
        if (f.exists() && f.isDirectory()) {
            return f.getPath();
        }
        return null;
    }
    
    private static String getAnimationPath(final String path) {
        final File f = new File(path + "/animation");
        if (f.exists() && f.isDirectory()) {
            return f.getPath();
        }
        return null;
    }
    
    private static void clearCustomAnimations() {
        for (final String s : AnimationHandler.custom) {
            if (AnimationHandler.animations.containsKey(s)) {
                AnimationHandler.animations.remove(s);
            }
        }
    }
    
    private static Map<String, String> parseProperties(final File prop) {
        final Map<String, String> m = new HashMap<String, String>();
        if (prop.exists() && prop.isFile()) {
            for (final String s : FileUtils.getFileLines(prop)) {
                if (s.contains("=")) {
                    final String name = s.split("[=]", 2)[0].replace(" ", "");
                    final String value = s.split("[=]", 2)[1].replace(" ", "");
                    m.put(name, value);
                }
            }
        }
        return m;
    }
    
    public static boolean animationExists(final String name) {
        return AnimationHandler.animations.containsKey(name);
    }
    
    public static List<IAnimationRenderer> getAnimations() {
        final List<IAnimationRenderer> renderers = new ArrayList<IAnimationRenderer>();
        for (final Map.Entry<String, AnimationData> m : AnimationHandler.animations.entrySet()) {
            renderers.add(m.getValue().animation);
        }
        return renderers;
    }
    
    public static IAnimationRenderer getAnimation(final String name) {
        if (animationExists(name)) {
            return AnimationHandler.animations.get(name).animation;
        }
        return null;
    }
    
    public static void resetAnimations() {
        for (final AnimationData d : AnimationHandler.animations.values()) {
            d.animation.resetAnimation();
        }
    }
    
    public static void resetAnimationSounds() {
        for (final AnimationData d : AnimationHandler.animations.values()) {
            if (d.animation instanceof AdvancedAnimation) {
                ((AdvancedAnimation)d.animation).resetAudio();
            }
        }
    }
    
    public static void stopAnimationSounds() {
        for (final AnimationData d : AnimationHandler.animations.values()) {
            if (d.animation instanceof AdvancedAnimation) {
                ((AdvancedAnimation)d.animation).stopAudio();
            }
        }
    }
    
    public static boolean isReady() {
        return AnimationHandler.ready;
    }
    
    public static void setReady(final boolean ready) {
        AnimationHandler.ready = ready;
    }
    
    public static void setupAnimationSizes() {
        for (final IAnimationRenderer a : getAnimations()) {
            if (a instanceof ResourcePackAnimationRenderer) {
                ((ResourcePackAnimationRenderer)a).setupAnimationSize();
            }
            else {
                if (!(a instanceof AdvancedAnimation)) {
                    continue;
                }
                final IAnimationRenderer main = ((AdvancedAnimation)a).getMainAnimationRenderer();
                if (main != null && main instanceof ResourcePackAnimationRenderer) {
                    ((ResourcePackAnimationRenderer)main).setupAnimationSize();
                }
                final IAnimationRenderer intro = ((AdvancedAnimation)a).getIntroAnimationRenderer();
                if (intro == null || !(intro instanceof ResourcePackAnimationRenderer)) {
                    continue;
                }
                ((ResourcePackAnimationRenderer)intro).setupAnimationSize();
            }
        }
    }
    
    public static void preloadAnimations() {
        FancyMenu.LOGGER.info("[FANCYMENU] Updating animation sizes..");
        setupAnimationSizes();
        boolean errors = false;
        if (FancyMenu.config.getOrDefault("preloadanimations", (Object)true)) {
            if (!AnimationHandler.ready) {
                FancyMenu.LOGGER.info("[FANCYMENU] LOADING ANIMATION TEXTURES! THIS CAUSES THE LOADING SCREEN TO FREEZE FOR A WHILE!");
                try {
                    final List<ResourcePackAnimationRenderer> l = new ArrayList<ResourcePackAnimationRenderer>();
                    for (final IAnimationRenderer r : getAnimations()) {
                        if (r instanceof AdvancedAnimation) {
                            final IAnimationRenderer main = ((AdvancedAnimation)r).getMainAnimationRenderer();
                            final IAnimationRenderer intro = ((AdvancedAnimation)r).getIntroAnimationRenderer();
                            if (main != null && main instanceof ResourcePackAnimationRenderer) {
                                l.add((ResourcePackAnimationRenderer)main);
                            }
                            if (intro == null || !(intro instanceof ResourcePackAnimationRenderer)) {
                                continue;
                            }
                            l.add((ResourcePackAnimationRenderer)intro);
                        }
                        else {
                            if (!(r instanceof ResourcePackAnimationRenderer)) {
                                continue;
                            }
                            l.add((ResourcePackAnimationRenderer)r);
                        }
                    }
                    for (final ResourcePackAnimationRenderer r2 : l) {
                        for (final ResourceLocation rl : r2.getAnimationFrames()) {
                            final TextureManager t = Minecraft.func_71410_x().func_110434_K();
                            ITextureObject to = t.func_110581_b(rl);
                            if (to == null) {
                                to = (ITextureObject)new SimpleTexture(rl);
                                t.func_110579_a(rl, to);
                            }
                        }
                    }
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                    errors = true;
                }
                if (!errors) {
                    FancyMenu.LOGGER.info("[FANCYMENU] FINISHED LOADING ANIMATION TEXTURES!");
                }
                else {
                    FancyMenu.LOGGER.warn("[FANCYMENU] FINISHED LOADING ANIMATION TEXTURES WITH ERRORS! PLEASE CHECK YOUR AIMATIONS!");
                }
                AnimationHandler.ready = true;
            }
        }
        else {
            AnimationHandler.ready = true;
        }
    }
    
    static {
        AnimationHandler.animations = new HashMap<String, AnimationData>();
        AnimationHandler.custom = new ArrayList<String>();
        AnimationHandler.ready = false;
    }
}
