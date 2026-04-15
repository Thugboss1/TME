// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.background;

import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.BackgroundOptionsPopup;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.FancyMenu;
import java.util.HashMap;
import javax.annotation.Nonnull;
import java.util.Map;

public abstract class MenuBackgroundType
{
    private final String typeIdentifier;
    protected Map<String, MenuBackground> backgrounds;
    
    public MenuBackgroundType(@Nonnull final String uniqueTypeIdentifier) {
        this.backgrounds = new HashMap<String, MenuBackground>();
        this.typeIdentifier = uniqueTypeIdentifier;
    }
    
    public abstract void loadBackgrounds();
    
    public void addBackground(final MenuBackground background) {
        if (background != null) {
            if (this.backgrounds.containsKey(background.getIdentifier())) {
                FancyMenu.LOGGER.warn("[FANCYMENU] WARNING! A menu background with the identifier '" + background.getIdentifier() + "' is already registered for the '" + this.getIdentifier() + "' background type! Overriding background!");
            }
            this.backgrounds.put(background.getIdentifier(), background);
        }
    }
    
    public void removeBackground(final String backgroundIdentifier) {
        if (backgroundIdentifier != null) {
            this.backgrounds.remove(backgroundIdentifier);
        }
    }
    
    @Nonnull
    public List<MenuBackground> getBackgrounds() {
        final List<MenuBackground> l = new ArrayList<MenuBackground>();
        l.addAll(this.backgrounds.values());
        return l;
    }
    
    public MenuBackground getBackgroundByIdentifier(final String backgroundIdentifier) {
        return this.backgrounds.get(backgroundIdentifier);
    }
    
    public abstract String getDisplayName();
    
    public abstract List<String> getDescription();
    
    public abstract boolean needsInputString();
    
    public abstract MenuBackground createInstanceFromInputString(final String p0);
    
    public void onInputStringButtonPress(final LayoutEditorScreen handler, final BackgroundOptionsPopup optionsPopup) {
        final ChooseFilePopup cf = new ChooseFilePopup(call -> {
            if (call != null) {
                handler.history.saveSnapshot(handler.history.createSnapshot());
                optionsPopup.resetBackgrounds();
                handler.customMenuBackgroundInputString = call;
                handler.customMenuBackground = this.createInstanceFromInputString(call);
            }
            PopupHandler.displayPopup((Popup)optionsPopup);
            return;
        }, new String[0]);
        if (handler.customMenuBackgroundInputString != null) {
            cf.setText(handler.customMenuBackgroundInputString);
        }
        PopupHandler.displayPopup((Popup)cf);
    }
    
    public String inputStringButtonLabel() {
        return Locals.localize("fancymenu.helper.editor.backgrounds.custom.choosefile", new String[0]);
    }
    
    public List<String> inputStringButtonTooltip() {
        return null;
    }
    
    public String getIdentifier() {
        return this.typeIdentifier;
    }
}
