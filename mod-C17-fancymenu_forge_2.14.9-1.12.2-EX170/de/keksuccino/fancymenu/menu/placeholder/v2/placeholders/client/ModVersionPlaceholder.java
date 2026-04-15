// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.client;

import javax.annotation.Nonnull;
import java.util.Map;
import java.util.HashMap;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class ModVersionPlaceholder extends Placeholder
{
    public ModVersionPlaceholder() {
        super("modversion");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        if (!dps.values.containsKey("modid")) {
            return null;
        }
        return this.getModVersion(dps.values.get("modid"));
    }
    
    private String getModVersion(final String modid) {
        if (Loader.isModLoaded(modid)) {
            final ModContainer c = getModContainerById(modid);
            if (c != null) {
                return c.getVersion();
            }
        }
        return null;
    }
    
    private static ModContainer getModContainerById(final String modid) {
        try {
            for (final ModContainer c : Loader.instance().getActiveModList()) {
                if (c.getModId().equals(modid)) {
                    return c;
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("modid");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("helper.ui.dynamicvariabletextfield.variables.modversion", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("helper.ui.dynamicvariabletextfield.variables.modversion.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.client", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final Map<String, String> m = new HashMap<String, String>();
        m.put("modid", "some_mod_id");
        return DeserializedPlaceholderString.build(this.getIdentifier(), m);
    }
}
