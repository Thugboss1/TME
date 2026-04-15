// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.splash;

import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayer;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;

public class TitleScreenSplashElement extends DeepCustomizationElement
{
    public TitleScreenSplashElement(final DeepCustomizationLayer parentLayer) {
        super("title_screen_splash", parentLayer);
    }
    
    @Override
    public DeepCustomizationItem constructDefaultItemInstance() {
        final TitleScreenSplashItem i = new TitleScreenSplashItem(this, new PropertiesSection(""));
        i.orientation = "original";
        return i;
    }
    
    @Override
    public DeepCustomizationItem constructCustomizedItemInstance(final PropertiesSection serializedItem) {
        return new TitleScreenSplashItem(this, serializedItem);
    }
    
    @Override
    public DeepCustomizationLayoutEditorElement constructEditorElementInstance(final DeepCustomizationItem item, final LayoutEditorScreen handler) {
        return new TitleScreenSplashLayoutElement(item.parentElement, item, handler);
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.editor.element.vanilla.deepcustomization.titlescreen.splash", new String[0]);
    }
}
