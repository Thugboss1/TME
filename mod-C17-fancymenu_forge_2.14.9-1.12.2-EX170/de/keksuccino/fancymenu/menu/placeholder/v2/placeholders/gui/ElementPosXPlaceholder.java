// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.gui;

import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerRegistry;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.item.VanillaButtonCustomizationItem;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class ElementPosXPlaceholder extends Placeholder
{
    public ElementPosXPlaceholder() {
        super("elementposx");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final String id = dps.values.get("id");
        if (id != null) {
            final CustomizationItemBase element = this.findCustomizationItemForId(id);
            if (element != null) {
                if (element instanceof VanillaButtonCustomizationItem) {
                    return "" + ((VanillaButtonCustomizationItem)element).parent.getButton().field_146128_h;
                }
                return "" + element.getPosX(Minecraft.func_71410_x().field_71462_r);
            }
        }
        return null;
    }
    
    private CustomizationItemBase findCustomizationItemForId(final String id) {
        if (Minecraft.func_71410_x().field_71462_r != null) {
            if (!(Minecraft.func_71410_x().field_71462_r instanceof LayoutEditorScreen)) {
                final MenuHandlerBase mh = MenuHandlerRegistry.getHandlerFor(Minecraft.func_71410_x().field_71462_r);
                if (mh != null) {
                    return mh.getItemByActionId(id);
                }
            }
            else {
                final LayoutEditorScreen editor = (LayoutEditorScreen)Minecraft.func_71410_x().field_71462_r;
                final LayoutElement e = editor.getElementByActionId(id);
                if (e != null) {
                    return e.object;
                }
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("id");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.elementposx", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.elementposx.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.gui", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        dps.values.put("id", "some.element.id");
        return dps;
    }
}
