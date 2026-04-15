// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button;

import java.util.Iterator;
import java.util.List;
import de.keksuccino.fancymenu.menu.button.identification.ButtonIdentificator;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.guiconstruction.GuiConstructor;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class ButtonMimeHandler
{
    private static Logger LOGGER;
    protected static Map<String, ButtonPackage> cachedButtons;
    
    public static boolean tryCache(final String menuIdentifier, final boolean overrideCache) {
        Label_0060: {
            if (ButtonMimeHandler.cachedButtons.containsKey(menuIdentifier)) {
                if (!overrideCache) {
                    break Label_0060;
                }
            }
            try {
                final GuiScreen s = GuiConstructor.tryToConstruct(menuIdentifier);
                if (s != null) {
                    final ButtonPackage p = new ButtonPackage();
                    if (p.init(s)) {
                        ButtonMimeHandler.cachedButtons.put(menuIdentifier, p);
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        if (ButtonMimeHandler.cachedButtons.containsKey(menuIdentifier)) {
            return true;
        }
        ButtonMimeHandler.LOGGER.warn("tryCache: Failed to cache buttons of screen!");
        return false;
    }
    
    public static boolean cacheFromInstance(final GuiScreen screen, final boolean overrideCache) {
        final String menuIdentifier = screen.getClass().getName();
        Label_0059: {
            if (ButtonMimeHandler.cachedButtons.containsKey(menuIdentifier)) {
                if (!overrideCache) {
                    break Label_0059;
                }
            }
            try {
                final ButtonPackage p = new ButtonPackage();
                if (p.init(screen)) {
                    ButtonMimeHandler.cachedButtons.put(menuIdentifier, p);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        if (ButtonMimeHandler.cachedButtons.containsKey(menuIdentifier)) {
            return true;
        }
        ButtonMimeHandler.LOGGER.warn("cacheFromInstance: Failed to cache buttons of screen!");
        return false;
    }
    
    public static ButtonData getButton(final String buttonLocator) {
        if (buttonLocator.contains(":")) {
            String menuIdentifier = buttonLocator.split("[:]", 2)[0];
            menuIdentifier = MenuCustomization.getValidMenuIdentifierFor(menuIdentifier);
            final String buttonId = buttonLocator.split("[:]", 2)[1];
            if (MathUtils.isLong(buttonId) || buttonId.startsWith("button_compatibility_id:")) {
                final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
                if (current != null && menuIdentifier.equals(current.getClass().getName())) {
                    if (ButtonMimeHandler.cachedButtons.containsKey(menuIdentifier)) {
                        final ButtonPackage pack = ButtonMimeHandler.cachedButtons.get(menuIdentifier);
                        final ButtonData d = pack.getButton(buttonId);
                        if (d != null && d.getScreen() != current) {
                            cacheFromInstance(current, true);
                            Minecraft.func_71410_x().func_147108_a(current);
                        }
                    }
                    else {
                        cacheFromInstance(current, true);
                        Minecraft.func_71410_x().func_147108_a(current);
                    }
                }
                else if (!ButtonMimeHandler.cachedButtons.containsKey(menuIdentifier)) {
                    tryCache(menuIdentifier, false);
                }
                final ButtonPackage p = ButtonMimeHandler.cachedButtons.get(menuIdentifier);
                if (p != null) {
                    return p.getButton(buttonId);
                }
            }
        }
        return null;
    }
    
    public static boolean executeButtonAction(final String buttonLocator) {
        try {
            final ButtonData d = getButton(buttonLocator);
            if (d != null) {
                final GuiButton b = d.getButton();
                if (b != null) {
                    performActionForButton(b, d.getScreen());
                    return true;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        ButtonMimeHandler.LOGGER.warn("Failed to execute button click action!");
        return false;
    }
    
    public static void clearCache() {
        ButtonMimeHandler.cachedButtons.clear();
    }
    
    protected static void performActionForButton(final GuiButton btn, final GuiScreen parentScreen) throws InvocationTargetException, IllegalAccessException {
        final Method m = ObfuscationReflectionHelper.findMethod((Class)GuiScreen.class, "func_146284_a", (Class)Void.class, new Class[] { GuiButton.class });
        m.invoke(parentScreen, btn);
    }
    
    static {
        ButtonMimeHandler.LOGGER = LogManager.getLogger("fancymenu/ButtonMimeHandler");
        ButtonMimeHandler.cachedButtons = new HashMap<String, ButtonPackage>();
    }
    
    public static class ButtonPackage
    {
        protected Map<Long, ButtonData> buttons;
        
        public ButtonPackage() {
            this.buttons = new HashMap<Long, ButtonData>();
        }
        
        public boolean init(final GuiScreen screenToGetButtonsFrom) {
            if (screenToGetButtonsFrom != null) {
                final List<String> compIds = new ArrayList<String>();
                for (final ButtonData d : ButtonCache.cacheButtons(screenToGetButtonsFrom, 1000, 1000)) {
                    ButtonIdentificator.setCompatibilityIdentifierToData(d);
                    if (compIds.contains(d.compatibilityId)) {
                        d.compatibilityId = null;
                    }
                    else {
                        compIds.add(d.compatibilityId);
                    }
                    this.buttons.put(d.getId(), d);
                }
                return true;
            }
            ButtonMimeHandler.LOGGER.error("Failed to set up ButtonPackage instance! Screen is null!");
            return false;
        }
        
        public Map<Long, ButtonData> getButtons() {
            return this.buttons;
        }
        
        public ButtonData getButton(final String id) {
            if (MathUtils.isLong(id)) {
                return this.buttons.get(Long.parseLong(id));
            }
            if (id.startsWith("button_compatibility_id:")) {
                for (final ButtonData d : this.buttons.values()) {
                    if (d.getCompatibilityId() != null && d.getCompatibilityId().equals(id)) {
                        return d;
                    }
                }
            }
            return null;
        }
    }
}
