// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.text;

import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.api.item.LayoutEditorElement;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;

public class TextCustomizationItemContainer extends CustomizationItemContainer
{
    public TextCustomizationItemContainer() {
        super("fancymenu_customization_item_text");
    }
    
    @Override
    public CustomizationItem constructDefaultItemInstance() {
        final TextCustomizationItem i = new TextCustomizationItem(this, new PropertiesSection("dummy"));
        i.width = 200;
        i.height = 40;
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null && s instanceof LayoutEditorScreen) {
            i.posY = (int)(((LayoutEditorScreen)s).ui.bar.getHeight() * UIBase.getUIScale());
        }
        return i;
    }
    
    @Override
    public CustomizationItem constructCustomizedItemInstance(final PropertiesSection serializedItem) {
        return new TextCustomizationItem(this, serializedItem);
    }
    
    @Override
    public LayoutEditorElement constructEditorElementInstance(final CustomizationItem item, final LayoutEditorScreen handler) {
        return new TextLayoutEditorElement(this, (TextCustomizationItem)item, handler);
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.customization.items.text", new String[0]);
    }
    
    @Override
    public String[] getDescription() {
        return StringUtils.splitLines(Locals.localize("fancymenu.customization.items.text.desc", new String[0]), "%n%");
    }
}
