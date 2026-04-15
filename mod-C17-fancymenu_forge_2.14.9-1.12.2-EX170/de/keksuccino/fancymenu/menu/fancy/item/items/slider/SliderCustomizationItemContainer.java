// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.slider;

import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.api.item.LayoutEditorElement;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;

public class SliderCustomizationItemContainer extends CustomizationItemContainer
{
    public SliderCustomizationItemContainer() {
        super("fancymenu_customization_item_slider");
    }
    
    @Override
    public CustomizationItem constructDefaultItemInstance() {
        final SliderCustomizationItem i = new SliderCustomizationItem(this, new PropertiesSection("dummy"));
        i.width = 100;
        i.height = 20;
        return i;
    }
    
    @Override
    public CustomizationItem constructCustomizedItemInstance(final PropertiesSection serializedItem) {
        return new SliderCustomizationItem(this, serializedItem);
    }
    
    @Override
    public LayoutEditorElement constructEditorElementInstance(final CustomizationItem item, final LayoutEditorScreen handler) {
        return new SliderLayoutEditorElement(this, (SliderCustomizationItem)item, handler);
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.customization.items.slider", new String[0]);
    }
    
    @Override
    public String[] getDescription() {
        return StringUtils.splitLines(Locals.localize("fancymenu.customization.items.slider.desc", new String[0]), "%n%");
    }
}
