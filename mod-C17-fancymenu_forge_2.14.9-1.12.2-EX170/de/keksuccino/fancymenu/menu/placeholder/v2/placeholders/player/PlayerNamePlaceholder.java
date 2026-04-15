// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.player;

import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class PlayerNamePlaceholder extends Placeholder
{
    public PlayerNamePlaceholder() {
        super("playername");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        return Minecraft.func_71410_x().func_110432_I().func_111285_a();
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("helper.ui.dynamicvariabletextfield.variables.playername", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("helper.ui.dynamicvariabletextfield.variables.playername.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.player", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        return dps;
    }
}
