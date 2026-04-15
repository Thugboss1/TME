// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items;

import de.keksuccino.fancymenu.menu.fancy.item.items.ticker.TickerCustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.item.items.text.TextCustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.item.items.slider.SliderCustomizationItemContainer;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.api.item.CustomizationItemRegistry;
import de.keksuccino.fancymenu.menu.fancy.item.items.inputfield.InputFieldCustomizationItemContainer;

public class CustomizationItems
{
    public static void registerAll() {
        CustomizationItemRegistry.registerItem(new InputFieldCustomizationItemContainer());
        CustomizationItemRegistry.registerItem(new SliderCustomizationItemContainer());
        CustomizationItemRegistry.registerItem(new TextCustomizationItemContainer());
        CustomizationItemRegistry.registerItem(new TickerCustomizationItemContainer());
    }
}
