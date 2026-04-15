// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.other.ram;

import javax.annotation.Nonnull;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.List;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class UsedRamPlaceholder extends Placeholder
{
    public UsedRamPlaceholder() {
        super("usedram");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final long j = Runtime.getRuntime().totalMemory();
        final long k = Runtime.getRuntime().freeMemory();
        final long l = j - k;
        return "" + bytesToMb(l);
    }
    
    private static long bytesToMb(final long bytes) {
        return bytes / 1024L / 1024L;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.variables.usedram", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return null;
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        return dps;
    }
}
