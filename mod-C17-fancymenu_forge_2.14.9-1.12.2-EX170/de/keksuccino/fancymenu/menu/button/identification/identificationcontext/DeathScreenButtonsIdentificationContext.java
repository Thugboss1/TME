// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.identification.identificationcontext;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import net.minecraft.client.gui.GuiGameOver;

public class DeathScreenButtonsIdentificationContext extends MenuButtonsIdentificationContext
{
    @Override
    public Class getMenu() {
        return GuiGameOver.class;
    }
    
    @Override
    protected String getRawCompatibilityIdentifierForButton(final ButtonData data) {
        if (data.getScreen().getClass() != this.getMenu()) {
            return null;
        }
        final GuiButton b = data.getButton();
        if (b != null) {
            final String msg = b.field_146126_j;
            if (msg.equals(I18n.func_135052_a("deathScreen.spectate", new Object[0])) || msg.equals(I18n.func_135052_a("deathScreen.respawn", new Object[0]))) {
                return "mc_deathscreen_respawn_button";
            }
            if (msg.equals(I18n.func_135052_a("deathScreen.titleScreen", new Object[0])) || msg.equals(I18n.func_135052_a("deathScreen.deleteWorld", new Object[0])) || msg.equals(I18n.func_135052_a("deathScreen.leaveServer", new Object[0]))) {
                return "mc_deathscreen_titlemenu_button";
            }
        }
        return null;
    }
}
