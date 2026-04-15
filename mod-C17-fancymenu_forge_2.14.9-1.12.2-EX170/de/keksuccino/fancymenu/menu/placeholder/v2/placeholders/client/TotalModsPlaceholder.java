// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.client;

import de.keksuccino.fancymenu.FancyMenu;
import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraftforge.fml.common.Loader;
import de.keksuccino.konkrete.Konkrete;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import java.io.File;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class TotalModsPlaceholder extends Placeholder
{
    private static final File MOD_DIRECTORY;
    private static int cachedTotalMods;
    
    public TotalModsPlaceholder() {
        super("totalmods");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final int loaded = getLoadedMods();
        int total = getTotalMods();
        if (total < loaded) {
            total = loaded;
        }
        return "" + total;
    }
    
    private static int getLoadedMods() {
        try {
            int i = 0;
            if (Konkrete.isOptifineLoaded) {
                ++i;
            }
            return Loader.instance().getActiveModList().size() + 1;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    private static int getTotalMods() {
        if (TotalModsPlaceholder.cachedTotalMods == -10) {
            if (TotalModsPlaceholder.MOD_DIRECTORY.exists()) {
                int i = 0;
                for (final File f : TotalModsPlaceholder.MOD_DIRECTORY.listFiles()) {
                    if (f.isFile() && f.getName().toLowerCase().endsWith(".jar")) {
                        ++i;
                    }
                }
                TotalModsPlaceholder.cachedTotalMods = i + 2;
            }
            else {
                TotalModsPlaceholder.cachedTotalMods = -1;
            }
        }
        return TotalModsPlaceholder.cachedTotalMods;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("helper.ui.dynamicvariabletextfield.variables.totalmods", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("helper.ui.dynamicvariabletextfield.variables.totalmods.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.client", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        return dps;
    }
    
    static {
        MOD_DIRECTORY = new File(FancyMenu.getGameDirectory(), "mods");
        TotalModsPlaceholder.cachedTotalMods = -10;
    }
}
