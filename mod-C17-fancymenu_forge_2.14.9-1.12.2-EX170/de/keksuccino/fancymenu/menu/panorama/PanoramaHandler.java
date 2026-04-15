// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.panorama;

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

public class PanoramaHandler
{
    private static Map<String, ExternalTexturePanoramaRenderer> panoramas;
    
    public static void init() {
        updatePanoramas();
        MinecraftForge.EVENT_BUS.register((Object)new PanoramaHandler());
    }
    
    public static void updatePanoramas() {
        final File f = FancyMenu.getPanoramaPath();
        if (!f.exists()) {
            f.mkdirs();
        }
        PanoramaHandler.panoramas.clear();
        for (final File f2 : f.listFiles()) {
            if (f2.isDirectory()) {
                final File f3 = new File(f2.getPath() + "/properties.txt");
                final File f4 = new File(f2.getPath() + "/panorama");
                if (f3.exists() && f4.exists()) {
                    final ExternalTexturePanoramaRenderer render = new ExternalTexturePanoramaRenderer(f2.getPath());
                    final String name = render.getName();
                    if (name != null) {
                        render.preparePanorama();
                        PanoramaHandler.panoramas.put(name, render);
                    }
                    else {
                        System.out.println("############## ERROR [FANCYMENU] ##############");
                        System.out.println("Invalid panorama found: " + f2.getPath());
                        System.out.println("###############################################");
                    }
                }
            }
        }
    }
    
    public static ExternalTexturePanoramaRenderer getPanorama(final String name) {
        return PanoramaHandler.panoramas.get(name);
    }
    
    public static List<ExternalTexturePanoramaRenderer> getPanoramas() {
        final List<ExternalTexturePanoramaRenderer> l = new ArrayList<ExternalTexturePanoramaRenderer>();
        l.addAll(PanoramaHandler.panoramas.values());
        return l;
    }
    
    public static List<String> getPanoramaNames() {
        final List<String> l = new ArrayList<String>();
        l.addAll(PanoramaHandler.panoramas.keySet());
        return l;
    }
    
    public static boolean panoramaExists(final String name) {
        return PanoramaHandler.panoramas.containsKey(name);
    }
    
    @SubscribeEvent
    public void onMenuReload(final MenuReloadedEvent e) {
        updatePanoramas();
    }
    
    static {
        PanoramaHandler.panoramas = new HashMap<String, ExternalTexturePanoramaRenderer>();
    }
}
