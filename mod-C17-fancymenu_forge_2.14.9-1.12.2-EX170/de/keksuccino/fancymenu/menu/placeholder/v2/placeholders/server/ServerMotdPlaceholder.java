// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.server;

import javax.annotation.Nonnull;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.multiplayer.ServerData;
import de.keksuccino.fancymenu.menu.servers.ServerCache;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class ServerMotdPlaceholder extends Placeholder
{
    public ServerMotdPlaceholder() {
        super("servermotd");
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        final String ip = dps.values.get("ip");
        final String line = dps.values.get("line");
        if (ip != null && line != null && MathUtils.isInteger(line)) {
            return getServerMotdLine(ip, Integer.valueOf(line));
        }
        return null;
    }
    
    private static String getServerMotdLine(final String ip, int line) {
        try {
            if (line > 2) {
                line = 2;
            }
            if (line < 1) {
                line = 1;
            }
            final ServerData sd = ServerCache.getServer(ip);
            if (sd != null && sd.field_78843_d != null) {
                final List<String> lines = splitMotdLines(sd.field_78843_d);
                if (lines.size() >= 2) {
                    return lines.get(line - 1);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return "";
    }
    
    private static List<String> splitMotdLines(final String motd) {
        final List<String> l = new ArrayList<String>();
        try {
            if (motd.contains("\n")) {
                l.addAll(Arrays.asList(motd.split("\n")));
            }
            else {
                l.add(motd);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return l;
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("ip");
        l.add("line");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.variables.servermotd", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.variables.servermotd.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.server", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        dps.values.put("ip", "someserver.com:25565");
        dps.values.put("line", "1");
        return dps;
    }
}
