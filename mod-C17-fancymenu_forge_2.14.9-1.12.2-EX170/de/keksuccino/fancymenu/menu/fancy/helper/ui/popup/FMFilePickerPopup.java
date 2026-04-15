// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.popup;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.File;
import java.util.function.Consumer;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.FilePickerPopup;

public class FMFilePickerPopup extends FilePickerPopup
{
    public FMFilePickerPopup(final String directory, final String home, final Popup fallback, final boolean checkForLastPath, final Consumer<File> callback, final String[] filetypes) {
        super(directory, home, fallback, checkForLastPath, (Consumer)callback, filetypes);
    }
    
    public FMFilePickerPopup(final String directory, final String home, final Popup fallback, final boolean checkForLastPath, final Consumer<File> callback) {
        super(directory, home, fallback, checkForLastPath, (Consumer)callback);
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
    }
    
    protected void colorizePopupButton(final AdvancedButton b) {
        UIBase.colorizeButton(b);
    }
}
