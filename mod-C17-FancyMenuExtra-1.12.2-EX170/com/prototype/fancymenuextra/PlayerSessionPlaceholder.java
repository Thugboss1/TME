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
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class PlayerSessionPlaceholder extends Placeholder
{
    public PlayerSessionPlaceholder() {
        super("playersession");
    }
    
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        return Minecraft.func_71410_x().func_110432_I().func_148254_d();
    }
    
    @Nullable
    public List<String> getValueNames() {
        return null;
    }
    
    @Nonnull
    public String getDisplayName() {
        return Locals.localize("helper.ui.dynamicvariabletextfield.variables.playersesion", new String[0]);
    }
    
    public List<String> getDescription() {
        return (List<String>)ImmutableList.copyOf((Object[])StringUtils.splitLines(Locals.localize("helper.ui.dynamicvariabletextfield.variables.playersession.desc", new String[0]), "%n%"));
    }
    
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.player", new String[0]);
    }
    
    @Nonnull
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        return dps;
    }
}
