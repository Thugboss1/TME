// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.fancymenuextra;

import com.google.common.collect.ImmutableList;
import de.keksuccino.konkrete.input.StringUtils;
import javax.annotation.Nonnull;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.List;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public final class UnixTimestampPlaceholder extends Placeholder
{
    public UnixTimestampPlaceholder() {
        super("unix_time");
    }
    
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        return String.valueOf(System.currentTimeMillis());
    }
    
    @Nullable
    public List<String> getValueNames() {
        return null;
    }
    
    @Nonnull
    public String getDisplayName() {
        return Locals.localize("helper.ui.dynamicvariabletextfield.variables.unix_time", new String[0]);
    }
    
    @Nullable
    public List<String> getDescription() {
        return (List<String>)ImmutableList.copyOf((Object[])StringUtils.splitLines(Locals.localize("helper.ui.dynamicvariabletextfield.variables.unix_time.desc", new String[0]), "%n%"));
    }
    
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.realtime", new String[0]);
    }
    
    @Nonnull
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        return dps;
    }
}
