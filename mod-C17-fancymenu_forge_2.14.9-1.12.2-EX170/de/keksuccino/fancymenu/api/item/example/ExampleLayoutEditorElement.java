// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.item.example;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.PlaceholderInputPopup;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.api.item.LayoutEditorElement;

public class ExampleLayoutEditorElement extends LayoutEditorElement
{
    public ExampleLayoutEditorElement(final ExampleCustomizationItemContainer parentContainer, final ExampleCustomizationItem customizationItemInstance, final LayoutEditorScreen handler) {
        super(parentContainer, customizationItemInstance, true, handler, true);
    }
    
    @Override
    public void init() {
        super.init();
        final ExampleCustomizationItem i = (ExampleCustomizationItem)this.object;
        final AdvancedButton backgroundColorButton = new AdvancedButton(0, 0, 0, 0, "Background Color", press -> {
            final FMTextInputPopup pop = new FMTextInputPopup(new Color(0, 0, 0, 0), "Background Color HEX", null, 240, callback -> {
                if (callback != null && !callback.equals(i.backgroundColorString)) {
                    final Color c = RenderUtils.getColorFromHexString(callback);
                    if (c != null) {
                        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        i.backgroundColorString = callback;
                        i.backgroundColor = c;
                    }
                }
                return;
            });
            if (i.backgroundColorString != null) {
                pop.setText(i.backgroundColorString);
            }
            PopupHandler.displayPopup((Popup)pop);
        });
        backgroundColorButton.setDescription(new String[] { "This is just an example button tooltip." });
        this.rightclickMenu.addContent(backgroundColorButton);
        final AdvancedButton displayTextButton = new AdvancedButton(0, 0, 0, 0, "Display Text", press -> {
            final PlaceholderInputPopup pop = new PlaceholderInputPopup(new Color(0, 0, 0, 0), "Set Display Text", null, 240, callback -> {
                if (callback != null && !callback.equals(i.displayText)) {
                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    i.displayText = callback;
                }
                return;
            });
            if (i.displayText != null) {
                pop.setText(i.displayText);
            }
            PopupHandler.displayPopup((Popup)pop);
        });
        this.rightclickMenu.addContent(displayTextButton);
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final ExampleCustomizationItem i = (ExampleCustomizationItem)this.object;
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        sec.addEntry("background_color", i.backgroundColorString);
        sec.addEntry("display_text", i.displayText);
        return sec;
    }
}
