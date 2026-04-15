// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.identification;

import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import de.keksuccino.fancymenu.menu.button.identification.identificationcontext.PauseScreenButtonsIdentificationContext;
import de.keksuccino.fancymenu.menu.button.identification.identificationcontext.DeathScreenButtonsIdentificationContext;
import de.keksuccino.fancymenu.menu.button.identification.identificationcontext.TitleScreenButtonsIdentificationContext;
import de.keksuccino.fancymenu.menu.button.identification.identificationcontext.MenuButtonsIdentificationContext;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class ButtonIdentificator
{
    private static final Logger LOGGER;
    private static Map<Class, MenuButtonsIdentificationContext> contexts;
    
    public static void init() {
        registerContext(new TitleScreenButtonsIdentificationContext());
        registerContext(new DeathScreenButtonsIdentificationContext());
        registerContext(new PauseScreenButtonsIdentificationContext());
    }
    
    public static void registerContext(final MenuButtonsIdentificationContext context) {
        ButtonIdentificator.contexts.put(context.getMenu(), context);
    }
    
    public static String getCompatibilityIdentifierForButton(final ButtonData data) {
        try {
            final GuiScreen s = data.getScreen();
            if (s != null) {
                final MenuButtonsIdentificationContext c = ButtonIdentificator.contexts.get(s.getClass());
                if (c != null) {
                    return c.getCompatibilityIdentifierForButton(data);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static void setCompatibilityIdentifierToData(final ButtonData data) {
        if (data != null) {
            data.setCompatibilityId(getCompatibilityIdentifierForButton(data));
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/ButtonIdentificator");
        ButtonIdentificator.contexts = new HashMap<Class, MenuButtonsIdentificationContext>();
    }
}
