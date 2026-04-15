// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.identification.identificationcontext;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import net.minecraft.client.gui.GuiIngameMenu;

public class PauseScreenButtonsIdentificationContext extends MenuButtonsIdentificationContext
{
    @Override
    public Class getMenu() {
        return GuiIngameMenu.class;
    }
    
    @Override
    protected String getRawCompatibilityIdentifierForButton(final ButtonData data) {
        if (data.getScreen().getClass() != this.getMenu()) {
            return null;
        }
        final GuiButton b = data.getButton();
        if (b != null) {
            final String msg = b.field_146126_j;
            if (msg.equals(I18n.func_135052_a("menu.returnToGame", new Object[0]))) {
                return "mc_pausescreen_return_to_game_button";
            }
            if (msg.equals(I18n.func_135052_a("gui.advancements", new Object[0]))) {
                return "mc_pausescreen_advancements_button";
            }
            if (msg.equals(I18n.func_135052_a("gui.stats", new Object[0]))) {
                return "mc_pausescreen_stats_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.options", new Object[0]))) {
                return "mc_pausescreen_options_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.shareToLan", new Object[0]))) {
                return "mc_pausescreen_lan_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.returnToMenu", new Object[0])) || msg.equals(I18n.func_135052_a("menu.disconnect", new Object[0]))) {
                return "mc_pausescreen_disconnect_button";
            }
            if (msg.equals(I18n.func_135052_a("fml.menu.modoptions", new Object[0]))) {
                return "forge_pausescreen_mods_button";
            }
        }
        return null;
    }
}
