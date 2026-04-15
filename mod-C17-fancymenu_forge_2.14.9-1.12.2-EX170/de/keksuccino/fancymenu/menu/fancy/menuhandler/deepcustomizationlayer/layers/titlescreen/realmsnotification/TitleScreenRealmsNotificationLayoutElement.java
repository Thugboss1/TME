// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.realmsnotification;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;

public class TitleScreenRealmsNotificationLayoutElement extends DeepCustomizationLayoutEditorElement
{
    public TitleScreenRealmsNotificationLayoutElement(final DeepCustomizationElement parentDeepCustomizationElement, final DeepCustomizationItem customizationItemInstance, final LayoutEditorScreen handler) {
        super(parentDeepCustomizationElement, customizationItemInstance, true, handler);
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        return sec;
    }
}
