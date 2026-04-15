// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.titlescreen.branding;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationItem;
import javax.annotation.Nonnull;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;

public class TitleScreenBrandingLayoutElement extends DeepCustomizationLayoutEditorElement
{
    public TitleScreenBrandingLayoutElement(@Nonnull final DeepCustomizationElement parentDeepCustomizationElement, @Nonnull final DeepCustomizationItem customizationItemInstance, @Nonnull final LayoutEditorScreen handler) {
        super(parentDeepCustomizationElement, customizationItemInstance, true, handler);
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        return sec;
    }
}
