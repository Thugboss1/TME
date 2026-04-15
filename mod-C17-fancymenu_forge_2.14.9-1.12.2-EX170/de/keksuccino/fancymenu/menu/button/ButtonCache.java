// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button;

import java.util.HashMap;
import java.util.Collection;
import java.lang.reflect.Field;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.button.identification.ButtonIdentificator;
import de.keksuccino.konkrete.localization.LocaleUtils;
import de.keksuccino.fancymenu.mainwindow.MainWindowHandler;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraftforge.fml.common.eventhandler.Event;
import java.util.List;
import java.util.ArrayList;
import net.minecraftforge.common.MinecraftForge;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.konkrete.gui.screens.SimpleLoadingScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.events.GuiInitCompletedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import java.util.Map;

public class ButtonCache
{
    private static Map<Long, ButtonData> buttons;
    private static Map<Long, GuiButton> replaced;
    private static GuiScreen current;
    private static boolean cached;
    private static boolean caching;
    private static Map<String, GuiButton> customButtons;
    
    @SubscribeEvent
    public void updateCache(final GuiScreenEvent.InitGuiEvent.Post e) {
        if (!ButtonCache.caching) {
            ButtonCache.cached = false;
            ButtonCache.current = e.getGui();
        }
    }
    
    @SubscribeEvent
    public void onInitCompleted(final GuiInitCompletedEvent e) {
        cache(e.getGui());
    }
    
    private static void cache(final GuiScreen s) {
        if (!ButtonCache.cached) {
            ButtonCache.cached = true;
            if (s instanceof LayoutEditorScreen) {
                return;
            }
            if (s instanceof SimpleLoadingScreen) {
                return;
            }
            if (!MenuCustomization.isMenuCustomizable(s)) {
                ButtonCache.replaced.clear();
                ButtonCache.buttons.clear();
                MinecraftForge.EVENT_BUS.post((Event)new ButtonCachedEvent(s, new ArrayList<ButtonData>(), false));
                return;
            }
            if (s != null && s instanceof GuiVideoSettings && FancyMenu.isOptifineLoaded()) {
                ButtonCache.replaced.clear();
                ButtonCache.buttons.clear();
                MinecraftForge.EVENT_BUS.post((Event)new ButtonCachedEvent(s, new ArrayList<ButtonData>(), false));
                return;
            }
            if (s.getClass().getName().startsWith("slimeknights.")) {
                ButtonCache.replaced.clear();
                ButtonCache.buttons.clear();
                MinecraftForge.EVENT_BUS.post((Event)new ButtonCachedEvent(s, new ArrayList<ButtonData>(), false));
                return;
            }
            if (s.getClass().getName().startsWith("net.optifine")) {
                ButtonCache.replaced.clear();
                ButtonCache.buttons.clear();
                MinecraftForge.EVENT_BUS.post((Event)new ButtonCachedEvent(s, new ArrayList<ButtonData>(), false));
                return;
            }
            if (s == Minecraft.func_71410_x().field_71462_r) {
                updateButtons(s);
            }
            MinecraftForge.EVENT_BUS.post((Event)new ButtonCachedEvent(s, getButtons(), true));
        }
    }
    
    private static void updateButtons(final GuiScreen s) {
        ButtonCache.replaced.clear();
        ButtonCache.buttons.clear();
        if (!MenuCustomization.isMenuCustomizable(s)) {
            return;
        }
        if (s != null && s instanceof GuiVideoSettings && FancyMenu.isOptifineLoaded()) {
            return;
        }
        if (s.getClass().getName().startsWith("slimeknights.")) {
            return;
        }
        if (s.getClass().getName().startsWith("net.optifine")) {
            return;
        }
        final List<ButtonData> ids = cacheButtons(s, 1000, 1000);
        final List<ButtonData> btns = cacheButtons(s, MainWindowHandler.getScaledWidth(), MainWindowHandler.getScaledHeight());
        if (btns.size() == ids.size()) {
            int i = 0;
            for (final ButtonData id : ids) {
                final ButtonData button = btns.get(i);
                if (!ButtonCache.buttons.containsKey(id.getId())) {
                    ButtonCache.buttons.put(id.getId(), new ButtonData(button.getButton(), id.getId(), LocaleUtils.getKeyForString(button.getButton().field_146126_j), s));
                }
                else if (FancyMenu.config.getOrDefault("showdebugwarnings", (Object)true)) {
                    System.out.println("");
                    System.out.println("## WARNING [FANCYMENU]: Overlapping buttons found! ##");
                    System.out.println("At: X=" + button.x + " Y=" + button.y);
                    System.out.println("Labels: " + button.label + ", " + ButtonCache.buttons.get(id.getId()).label);
                    System.out.println("");
                    System.out.println("FancyMenu found overlapping buttons and wasn't able to generate working IDs for them to make them customizable!");
                    System.out.println("Please report this to the mod author of FancyMenu and give informations about what buttons caused it.");
                    System.out.println("#####################################################");
                    System.out.println("");
                }
                ++i;
            }
        }
        final List<String> compIds = new ArrayList<String>();
        for (final ButtonData d : ButtonCache.buttons.values()) {
            ButtonIdentificator.setCompatibilityIdentifierToData(d);
            if (compIds.contains(d.compatibilityId)) {
                d.compatibilityId = null;
            }
            else {
                compIds.add(d.compatibilityId);
            }
        }
    }
    
    public static List<ButtonData> cacheButtons(final GuiScreen s, final int screenWidth, final int screenHeight) {
        ButtonCache.caching = true;
        final List<ButtonData> buttonList = new ArrayList<ButtonData>();
        final List<Long> ids = new ArrayList<Long>();
        try {
            final Field f0 = ObfuscationReflectionHelper.findField((Class)GuiScreen.class, "field_146292_n");
            ((List)f0.get(s)).clear();
            s.field_146297_k = Minecraft.func_71410_x();
            s.field_146294_l = screenWidth;
            s.field_146295_m = screenHeight;
            final Field f2 = ObfuscationReflectionHelper.findField((Class)GuiScreen.class, "field_146296_j");
            f2.set(s, Minecraft.func_71410_x().func_175599_af());
            final Field f3 = ObfuscationReflectionHelper.findField((Class)GuiScreen.class, "field_146289_q");
            f3.set(s, Minecraft.func_71410_x().field_71466_p);
            MinecraftForge.EVENT_BUS.post((Event)new GuiScreenEvent.InitGuiEvent.Pre(s, (List)f0.get(s)));
            s.func_73866_w_();
            MinecraftForge.EVENT_BUS.post((Event)new GuiScreenEvent.InitGuiEvent.Post(s, (List)f0.get(s)));
            final Field f4 = ObfuscationReflectionHelper.findField((Class)GuiScreen.class, "field_146292_n");
            for (final GuiButton w : (List)f4.get(s)) {
                final String idRaw = w.field_146128_h + "" + w.field_146129_i;
                long id = 0L;
                if (MathUtils.isLong(idRaw)) {
                    id = getAvailableIdFromBaseId(Long.parseLong(idRaw), ids);
                }
                ids.add(id);
                buttonList.add(new ButtonData(w, id, LocaleUtils.getKeyForString(w.field_146126_j), s));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        ButtonCache.caching = false;
        return buttonList;
    }
    
    protected static Long getAvailableIdFromBaseId(final long baseId, final List<Long> ids) {
        if (ids.contains(baseId)) {
            final String newId = baseId + "1";
            if (MathUtils.isLong(newId)) {
                return getAvailableIdFromBaseId(Long.parseLong(newId), ids);
            }
        }
        return baseId;
    }
    
    public static void cacheFrom(final GuiScreen s, final int screenWidth, final int screenHeight) {
        updateButtons(s);
    }
    
    public static String getKeyForButton(final GuiButton w) {
        for (final Map.Entry<Long, ButtonData> m : ButtonCache.buttons.entrySet()) {
            if (m.getValue().getButton() == w) {
                return m.getValue().getKey();
            }
        }
        return null;
    }
    
    public static ButtonData getButtonForId(final long id) {
        return ButtonCache.buttons.get(id);
    }
    
    public static ButtonData getButtonForCompatibilityId(final String id) {
        for (final ButtonData d : ButtonCache.buttons.values()) {
            if (d.getCompatibilityId() != null && d.getCompatibilityId().equals(id)) {
                return d;
            }
        }
        return null;
    }
    
    public static ButtonData getButtonForKey(final String key) {
        for (final Map.Entry<Long, ButtonData> m : ButtonCache.buttons.entrySet()) {
            if (m.getValue().getKey().equalsIgnoreCase(key)) {
                return m.getValue();
            }
        }
        return null;
    }
    
    public static ButtonData getButtonForName(final String name) {
        for (final Map.Entry<Long, ButtonData> m : ButtonCache.buttons.entrySet()) {
            if (m.getValue().label.equals(name)) {
                return m.getValue();
            }
        }
        return null;
    }
    
    public static List<ButtonData> getButtons() {
        final List<ButtonData> b = new ArrayList<ButtonData>();
        b.addAll(ButtonCache.buttons.values());
        return b;
    }
    
    public static boolean isCaching() {
        return ButtonCache.caching;
    }
    
    public static void clearCustomButtonCache() {
        ButtonCache.customButtons.clear();
    }
    
    public static void cacheCustomButton(final String id, final GuiButton w) {
        ButtonCache.customButtons.put(id, w);
    }
    
    public static GuiButton getCustomButton(final String id) {
        return ButtonCache.customButtons.get(id);
    }
    
    static {
        ButtonCache.buttons = new HashMap<Long, ButtonData>();
        ButtonCache.replaced = new HashMap<Long, GuiButton>();
        ButtonCache.current = null;
        ButtonCache.cached = false;
        ButtonCache.caching = false;
        ButtonCache.customButtons = new HashMap<String, GuiButton>();
    }
}
