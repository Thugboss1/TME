// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.background.example.with_input_string;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.BackgroundOptionsPopup;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.api.background.MenuBackground;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.api.background.MenuBackgroundType;

public class ExampleMenuBackgroundTypeWithInputString extends MenuBackgroundType
{
    public ExampleMenuBackgroundTypeWithInputString() {
        super("example_type_input_string");
    }
    
    @Override
    public void loadBackgrounds() {
    }
    
    @Override
    public String getDisplayName() {
        return "Example Type w/ Input";
    }
    
    @Override
    public List<String> getDescription() {
        final List<String> l = new ArrayList<String>();
        l.add("This is an example type");
        l.add("that uses input strings.");
        l.add("You can choose an image that");
        l.add("then gets displayed as background.");
        return l;
    }
    
    @Override
    public boolean needsInputString() {
        return true;
    }
    
    @Override
    public MenuBackground createInstanceFromInputString(final String inputString) {
        return new ExampleMenuBackgroundForInputString(this, inputString);
    }
    
    @Override
    public void onInputStringButtonPress(final LayoutEditorScreen handler, final BackgroundOptionsPopup optionsPopup) {
        final ChooseFilePopup cf = new ChooseFilePopup(filePath -> {
            if (filePath != null) {
                handler.history.saveSnapshot(handler.history.createSnapshot());
                optionsPopup.resetBackgrounds();
                handler.customMenuBackgroundInputString = filePath;
                handler.customMenuBackground = this.createInstanceFromInputString(filePath);
            }
            PopupHandler.displayPopup((Popup)optionsPopup);
            return;
        }, new String[] { "jpg", "jpeg", "png" });
        if (handler.customMenuBackgroundInputString != null) {
            cf.setText(handler.customMenuBackgroundInputString);
        }
        PopupHandler.displayPopup((Popup)cf);
    }
    
    @Override
    public String inputStringButtonLabel() {
        return "Choose File";
    }
    
    @Override
    public List<String> inputStringButtonTooltip() {
        final List<String> l = new ArrayList<String>();
        l.add("This is a button tooltip");
        l.add("for the 'Choose File' button.");
        return l;
    }
}
