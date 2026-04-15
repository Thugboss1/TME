// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat;

import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;
import org.apache.commons.lang3.StringUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import de.teamlapen.vampirism.VampirismMod;
import java.util.Collections;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.common.Loader;
import java.util.List;

public class IntegrationsNotifier
{
    private static final String[] available_compats;
    
    public static List<String> shouldNotifyAboutIntegrations() {
        if (!Loader.isModLoaded("vampirism_integrations")) {
            final List<String> installedMods = Lists.newArrayList();
            for (final String s : IntegrationsNotifier.available_compats) {
                if (Loader.isModLoaded(s)) {
                    installedMods.add(s);
                }
            }
            if (installedMods.size() > 0 && !checkAndUpdateAlreadyNotified(installedMods)) {
                return installedMods;
            }
        }
        return Collections.emptyList();
    }
    
    private static boolean checkAndUpdateAlreadyNotified(final List<String> mods) {
        final Configuration config = VampirismMod.instance.modCompatLoader.getConfig();
        assert config != null : "Do not call before init";
        final Property conf = config.get("general", "integration_mod_notification", "", "INTERNAL - Set to 'never' if you don't want to be notified about integration mods");
        final String saved = conf.getString();
        if ("never".equals(saved) || "'never'".equals(saved)) {
            return true;
        }
        final String[] previous = saved.split(":");
        final List<String> missing = new ArrayList<String>(mods);
        missing.removeAll(Arrays.asList(previous));
        if (missing.size() == 0) {
            return true;
        }
        Collections.addAll(missing, previous);
        conf.set(StringUtils.join((Iterable)missing, ":"));
        config.save();
        return false;
    }
    
    static {
        available_compats = new String[] { "abyssalcraft", "biomesoplenty", "mca", "toroquest", "waila", "evilcraft", "tconstruct", "bloodmagic", "toughasnails" };
    }
}
