// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.slideshow;

import java.util.HashMap;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraftforge.common.MinecraftForge;
import java.util.Map;

public class SlideshowHandler
{
    private static Map<String, ExternalTextureSlideshowRenderer> slideshows;
    
    public static void init() {
        updateSlideshows();
        MinecraftForge.EVENT_BUS.register((Object)new SlideshowHandler());
    }
    
    public static void updateSlideshows() {
        final File f = FancyMenu.getSlideshowPath();
        SlideshowHandler.slideshows.clear();
        for (final File f2 : f.listFiles()) {
            if (f2.isDirectory()) {
                final File f3 = new File(f2.getPath() + "/properties.txt");
                final File f4 = new File(f2.getPath() + "/images");
                if (f3.exists() && f4.exists()) {
                    final ExternalTextureSlideshowRenderer render = new ExternalTextureSlideshowRenderer(f2.getPath());
                    final String name = render.getName();
                    if (name != null) {
                        render.prepareSlideshow();
                        SlideshowHandler.slideshows.put(name, render);
                    }
                    else {
                        System.out.println("############## ERROR [FANCYMENU] ##############");
                        System.out.println("Invalid slideshow found: " + f2.getPath());
                        System.out.println("###############################################");
                    }
                }
            }
        }
    }
    
    public static ExternalTextureSlideshowRenderer getSlideshow(final String name) {
        return SlideshowHandler.slideshows.get(name);
    }
    
    public static List<ExternalTextureSlideshowRenderer> getSlideshows() {
        final List<ExternalTextureSlideshowRenderer> l = new ArrayList<ExternalTextureSlideshowRenderer>();
        l.addAll(SlideshowHandler.slideshows.values());
        return l;
    }
    
    public static List<String> getSlideshowNames() {
        final List<String> l = new ArrayList<String>();
        l.addAll(SlideshowHandler.slideshows.keySet());
        return l;
    }
    
    public static boolean slideshowExists(final String name) {
        return SlideshowHandler.slideshows.containsKey(name);
    }
    
    @SubscribeEvent
    public void onMenuReload(final MenuReloadedEvent e) {
        updateSlideshows();
    }
    
    static {
        SlideshowHandler.slideshows = new HashMap<String, ExternalTextureSlideshowRenderer>();
    }
}
