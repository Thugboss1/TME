// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.keybinding;

import de.keksuccino.konkrete.input.KeyboardData;
import de.keksuccino.konkrete.config.exceptions.InvalidValueException;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.CustomizationHelper;
import de.keksuccino.konkrete.input.KeyboardHandler;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;

public class Keybinding
{
    public static KeyBinding KeyReloadMenu;
    public static KeyBinding KeyToggleHelper;
    
    public static void init() {
        ClientRegistry.registerKeyBinding(Keybinding.KeyReloadMenu = new KeyBinding("Reload Menu | CTRL + ALT + ", 19, "FancyMenu"));
        ClientRegistry.registerKeyBinding(Keybinding.KeyToggleHelper = new KeyBinding("Toggle Customization Overlay | CTRL + ALT + ", 46, "FancyMenu"));
        initGuiClickActions();
    }
    
    private static void initGuiClickActions() {
        KeyboardHandler.addKeyPressedListener(c -> {
            if (Keybinding.KeyReloadMenu.func_151463_i() == c.keycode && KeyboardHandler.isCtrlPressed() && KeyboardHandler.isAltPressed()) {
                CustomizationHelper.reloadSystemAndMenu();
            }
            if (Keybinding.KeyToggleHelper.func_151463_i() == c.keycode && KeyboardHandler.isCtrlPressed() && KeyboardHandler.isAltPressed()) {
                try {
                    if (FancyMenu.config.getOrDefault("showcustomizationbuttons", (Object)true)) {
                        FancyMenu.config.setValue("showcustomizationbuttons", Boolean.valueOf(false));
                    }
                    else {
                        FancyMenu.config.setValue("showcustomizationbuttons", Boolean.valueOf(true));
                    }
                    FancyMenu.config.syncConfig();
                    CustomizationHelper.updateUI();
                }
                catch (final InvalidValueException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
