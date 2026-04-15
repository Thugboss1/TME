// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper;

import de.keksuccino.fancymenu.thread.MainThreadTaskExecutor;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import com.google.common.io.Files;
import java.util.List;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.PreloadedLayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import de.keksuccino.konkrete.properties.PropertiesSet;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiScreen;
import java.net.URL;
import java.util.Locale;
import java.io.File;
import java.util.Iterator;
import de.keksuccino.konkrete.resources.ITextureResourceLocation;
import java.lang.reflect.Field;
import de.keksuccino.konkrete.rendering.animation.ExternalGifAnimationRenderer;
import java.util.Map;
import de.keksuccino.konkrete.resources.TextureHandler;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerRegistry;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;

public class CustomizationHelper
{
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new CustomizationHelper());
        CustomizationHelperUI.init();
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onRenderPost(final GuiScreenEvent.DrawScreenEvent.Post e) {
        if (!MenuCustomization.isBlacklistedMenu(e.getGui().getClass().getName()) && !e.getGui().getClass().getName().startsWith("de.keksuccino.spiffyhud.") && !e.getGui().getClass().getName().startsWith("de.keksuccino.drippyloadingscreen.")) {
            CustomizationHelperUI.render(e.getGui());
        }
    }
    
    public static void updateUI() {
        CustomizationHelperUI.updateUI();
    }
    
    public static void reloadSystemAndMenu() {
        FancyMenu.updateConfig();
        clearKonkreteTextureCache();
        MenuCustomization.resetSounds();
        MenuCustomization.stopSounds();
        AnimationHandler.resetAnimations();
        AnimationHandler.resetAnimationSounds();
        AnimationHandler.stopAnimationSounds();
        MenuCustomization.reload();
        MenuHandlerRegistry.setActiveHandler(null);
        CustomGuiLoader.loadCustomGuis();
        if (!(boolean)FancyMenu.config.getOrDefault("showcustomizationbuttons", (Object)true)) {
            CustomizationHelperUI.showButtonInfo = false;
            CustomizationHelperUI.showMenuInfo = false;
        }
        MinecraftForge.EVENT_BUS.post((Event)new MenuReloadedEvent(Minecraft.func_71410_x().field_71462_r));
        try {
            Minecraft.func_71410_x().func_147108_a(Minecraft.func_71410_x().field_71462_r);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void clearKonkreteTextureCache() {
        try {
            final Field texturesField = TextureHandler.class.getDeclaredField("textures");
            texturesField.setAccessible(true);
            final Map<String, ITextureResourceLocation> textures = (Map<String, ITextureResourceLocation>)texturesField.get(TextureHandler.class);
            textures.clear();
            final Field gifsField = TextureHandler.class.getDeclaredField("gifs");
            gifsField.setAccessible(true);
            final Map<String, ExternalGifAnimationRenderer> gifs = (Map<String, ExternalGifAnimationRenderer>)gifsField.get(TextureHandler.class);
            for (final ExternalGifAnimationRenderer g : gifs.values()) {
                g.setLooped(false);
                g.resetAnimation();
            }
            gifs.clear();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void openFile(final File f) {
        try {
            String url = f.toURI().toURL().toString();
            final String s = System.getProperty("os.name").toLowerCase(Locale.ROOT);
            final URL u = new URL(url);
            if (!Minecraft.field_142025_a) {
                if (s.contains("win")) {
                    Runtime.getRuntime().exec(new String[] { "rundll32", "url.dll,FileProtocolHandler", url });
                }
                else {
                    if (u.getProtocol().equals("file")) {
                        url = url.replace("file:", "file://");
                    }
                    Runtime.getRuntime().exec(new String[] { "xdg-open", url });
                }
            }
            else {
                Runtime.getRuntime().exec(new String[] { "open", url });
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void editLayout(final GuiScreen current, final File layout) {
        try {
            if (layout != null && current != null && layout.exists() && layout.isFile()) {
                final List<PropertiesSet> l = new ArrayList<PropertiesSet>();
                final PropertiesSet set = PropertiesSerializer.getProperties(layout.getPath());
                l.add(set);
                List<PropertiesSection> meta = set.getPropertiesOfType("customization-meta");
                if (meta.isEmpty()) {
                    meta = set.getPropertiesOfType("type-meta");
                }
                if (!meta.isEmpty()) {
                    meta.get(0).addEntry("path", layout.getPath());
                    LayoutEditorScreen.isActive = true;
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)new PreloadedLayoutEditorScreen(current, l));
                    MenuCustomization.stopSounds();
                    MenuCustomization.resetSounds();
                    for (final IAnimationRenderer r : AnimationHandler.getAnimations()) {
                        if (r instanceof AdvancedAnimation) {
                            ((AdvancedAnimation)r).stopAudio();
                            if (!((AdvancedAnimation)r).replayIntro()) {
                                continue;
                            }
                            ((AdvancedAnimation)r).resetAnimation();
                        }
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static boolean saveLayoutTo(final PropertiesSet layout, final String to) {
        final File f = new File(to);
        final String s = Files.getFileExtension(to);
        if (s != null && !s.equals("")) {
            if (f.exists() && f.isFile()) {
                f.delete();
            }
            PropertiesSerializer.writeProperties(layout, f.getPath());
            return true;
        }
        return false;
    }
    
    public static boolean saveLayoutTo(final List<PropertiesSection> layout, final String to) {
        final PropertiesSet props = new PropertiesSet("menu");
        for (final PropertiesSection sec : layout) {
            props.addProperties(sec);
        }
        return saveLayoutTo(props, to);
    }
    
    public static boolean isScreenOverridden(final GuiScreen current) {
        return current != null && current instanceof CustomGuiBase && ((CustomGuiBase)current).getOverriddenScreen() != null;
    }
    
    @Deprecated
    public static void runTaskInMainThread(final Runnable task) {
        MainThreadTaskExecutor.executeInMainThread(task, MainThreadTaskExecutor.ExecuteTiming.POST_CLIENT_TICK);
    }
}
