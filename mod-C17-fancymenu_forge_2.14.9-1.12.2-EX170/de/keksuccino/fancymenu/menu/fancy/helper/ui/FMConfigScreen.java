// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui;

import java.util.Iterator;
import de.keksuccino.konkrete.config.ConfigEntry;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.gui.screens.ConfigScreen;

public class FMConfigScreen extends ConfigScreen
{
    public FMConfigScreen(final GuiScreen parent) {
        super(FancyMenu.config, Locals.localize("fancymenu.config", new String[0]), parent);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        for (final String s : this.config.getCategorys()) {
            this.setCategoryDisplayName(s, Locals.localize("fancymenu.config.categories." + s, new String[0]));
        }
        for (final ConfigEntry e : this.config.getAllAsEntry()) {
            this.setValueDisplayName(e.getName(), Locals.localize("fancymenu.config." + e.getName(), new String[0]));
            this.setValueDescription(e.getName(), Locals.localize("fancymenu.config." + e.getName() + ".desc", new String[0]));
        }
    }
}
