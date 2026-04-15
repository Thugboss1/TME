// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button.identification.identificationcontext;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiButtonLanguage;
import net.minecraft.client.resources.I18n;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import net.minecraft.client.gui.GuiMainMenu;

public class TitleScreenButtonsIdentificationContext extends MenuButtonsIdentificationContext
{
    @Override
    public Class getMenu() {
        return GuiMainMenu.class;
    }
    
    @Override
    protected String getRawCompatibilityIdentifierForButton(final ButtonData data) {
        if (data.getScreen().getClass() != this.getMenu()) {
            return null;
        }
        final GuiButton b = data.getButton();
        if (b != null) {
            final String msg = b.field_146126_j;
            if (msg.equals(I18n.func_135052_a("fml.menu.mods", new Object[0]))) {
                return "forge_titlescreen_mods_button";
            }
            if (b instanceof GuiButtonLanguage) {
                return "mc_titlescreen_language_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.options", new Object[0]))) {
                return "mc_titlescreen_options_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.quit", new Object[0]))) {
                return "mc_titlescreen_quit_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.singleplayer", new Object[0]))) {
                return "mc_titlescreen_singleplayer_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.multiplayer", new Object[0]))) {
                return "mc_titlescreen_multiplayer_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.online", new Object[0]).replace("Minecraft", "").trim())) {
                return "mc_titlescreen_realms_button";
            }
            if (msg.equals(I18n.func_135052_a("menu.playdemo", new Object[0]))) {
                return "mc_titlescreen_playdemo_button";
            }
        }
        return null;
    }
}
