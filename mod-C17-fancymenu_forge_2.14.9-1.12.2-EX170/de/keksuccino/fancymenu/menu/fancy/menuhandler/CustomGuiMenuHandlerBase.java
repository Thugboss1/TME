// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler;

import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import net.minecraft.client.gui.GuiScreen;

public class CustomGuiMenuHandlerBase extends MenuHandlerBase
{
    public CustomGuiMenuHandlerBase(final String identifier) {
        super(identifier);
    }
    
    @Override
    protected boolean shouldCustomize(final GuiScreen menu) {
        return menu instanceof CustomGuiBase && ((CustomGuiBase)menu).getIdentifier().equals(this.getMenuIdentifier());
    }
}
