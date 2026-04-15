// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.gui;

import org.apache.logging.log4j.LogManager;
import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import de.keksuccino.fancymenu.menu.button.ButtonMimeHandler;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class VanillaButtonLabelPlaceholder extends Placeholder
{
    private static final Logger LOGGER;
    
    public VanillaButtonLabelPlaceholder() {
        super("vanillabuttonlabel");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final String buttonLocator = dps.values.get("locator");
        if (buttonLocator != null) {
            final ButtonData d = ButtonMimeHandler.getButton(buttonLocator);
            if (d != null) {
                return d.getButton().field_146126_j;
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("locator");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.variables.vanillabuttonlabel", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.variables.vanillabuttonlabel.desc", new String[0]), "%n%"));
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
        dps.values.put("locator", "some.menu.identifier:505280");
        return dps;
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
