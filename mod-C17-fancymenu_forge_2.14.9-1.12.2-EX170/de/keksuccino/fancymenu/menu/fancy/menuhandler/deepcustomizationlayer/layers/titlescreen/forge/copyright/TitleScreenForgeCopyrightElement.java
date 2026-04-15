// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.forge.copyright;

import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayer;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;

public class TitleScreenForgeCopyrightElement extends DeepCustomizationElement
{
    public TitleScreenForgeCopyrightElement(final DeepCustomizationLayer parentLayer) {
        super("title_screen_forge_copyright", parentLayer);
    }
    
    @Override
    public DeepCustomizationItem constructDefaultItemInstance() {
        return new TitleScreenForgeCopyrightItem(this, new PropertiesSection(""));
    }
    
    @Override
    public DeepCustomizationItem constructCustomizedItemInstance(final PropertiesSection serializedItem) {
        return new TitleScreenForgeCopyrightItem(this, serializedItem);
    }
    
    @Override
    public DeepCustomizationLayoutEditorElement constructEditorElementInstance(final DeepCustomizationItem item, final LayoutEditorScreen handler) {
        return new TitleScreenForgeCopyrightLayoutElement(item.parentElement, item, handler);
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.forge.copyright", new String[0]);
    }
}
