// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.gui;

import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class MousePosXPlaceholder extends Placeholder
{
    public MousePosXPlaceholder() {
        super("mouseposx");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null && s instanceof LayoutEditorScreen) {
            return "10";
        }
        return "" + MouseInput.getMouseX();
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.mouseposx", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.mouseposx.desc", new String[0]), "%n%"));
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
        return dps;
    }
}
