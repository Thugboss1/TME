// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations;

import net.minecraftforge.common.config.ConfigCategory;
import java.io.File;
import net.minecraftforge.fml.common.versioning.InvalidVersionSpecificationException;
import net.minecraftforge.fml.common.versioning.VersionRange;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import java.util.Iterator;
import de.teamlapen.lib.VampLib;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import net.minecraftforge.common.config.Configuration;
import javax.annotation.Nullable;
import java.util.List;
import de.teamlapen.lib.lib.util.IInitListener;

public class ModCompatLoader implements IInitListener
{
    private static final String TAG = "ModCompat";
    private final String configName;
    @Nullable
    private List<IModCompat> availableModCompats;
    private List<IModCompat> loadedModCompats;
    private List<IModCompat> incompatibleCompats;
    @Nullable
    private Configuration config;
    
    public ModCompatLoader(final String configName) {
        this.availableModCompats = new LinkedList<IModCompat>();
        this.incompatibleCompats = new LinkedList<IModCompat>();
        this.configName = configName;
    }
    
    public void addModCompat(final IModCompat compat) {
        if (this.availableModCompats == null) {
            throw new IllegalStateException("Add mod compats BEFORE pre-init (" + compat.getModID() + ")");
        }
        this.availableModCompats.add(compat);
    }
    
    public List<IModCompat> getAvailableModCompats() {
        return this.availableModCompats;
    }
    
    @Nullable
    public Configuration getConfig() {
        return this.config;
    }
    
    public List<IModCompat> getIncompatibleCompats() {
        return (List<IModCompat>)ImmutableList.copyOf((Collection)this.incompatibleCompats);
    }
    
    public List<IModCompat> getLoadedModCompats() {
        return (List<IModCompat>)ImmutableList.copyOf((Collection)this.loadedModCompats);
    }
    
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        if (step == IInitListener.Step.PRE_INIT) {
            this.prepareModCompats(((FMLPreInitializationEvent)event).getModConfigurationDirectory());
        }
        final Iterator<IModCompat> it = this.loadedModCompats.iterator();
        while (it.hasNext()) {
            final IModCompat next = it.next();
            try {
                next.onInitStep(step, event);
            }
            catch (final Exception e) {
                VampLib.log.e("ModCompat", "---------------------------------------------------------", new Object[0]);
                VampLib.log.e("ModCompat", (Throwable)e, "Mod Compat %s threw an exception during %s. Unloading.", new Object[] { next.getModID(), step });
                VampLib.log.e("ModCompat", "---------------------------------------------------------", new Object[0]);
                it.remove();
            }
        }
    }
    
    private boolean isModLoaded(final IModCompat modCompat) {
        return Loader.isModLoaded(modCompat.getModID());
    }
    
    private boolean isVersionOk(final IModCompat modCompat) {
        final ModContainer mod = Loader.instance().getIndexedModList().get(modCompat.getModID());
        if (mod == null) {
            return false;
        }
        final String s = modCompat.getAcceptedVersionRange();
        if (s == null) {
            return true;
        }
        VersionRange range = null;
        try {
            range = VersionRange.createFromVersionSpec(s);
        }
        catch (final InvalidVersionSpecificationException e) {
            VampLib.log.e("ModCompat", "Invalid version spec %s for %s", new Object[] { s, modCompat.getModID() });
            return false;
        }
        return range.containsVersion(mod.getProcessedVersion());
    }
    
    private void prepareModCompats(final File configDir) {
        if (this.availableModCompats == null) {
            VampLib.log.w("ModCompat", "Trying to load mod compat twice", new Object[0]);
            return;
        }
        this.config = new Configuration(new File(configDir, this.configName));
        final List<IModCompat> loaded = new LinkedList<IModCompat>();
        for (final IModCompat modCompat : this.availableModCompats) {
            if (this.isModLoaded(modCompat)) {
                final ConfigCategory compatCat = this.config.getCategory(modCompat.getModID());
                compatCat.setComment("Configure mod compatibility between Vampirism and " + modCompat.getModID());
                if (!this.config.getBoolean("enable_compat_" + modCompat.getModID(), compatCat.getName(), true, "If the compatibility for this mod should be loaded")) {
                    continue;
                }
                if (this.isVersionOk(modCompat)) {
                    modCompat.loadConfigs(this.config, compatCat);
                    loaded.add(modCompat);
                    VampLib.log.d("ModCompat", "Prepared %s compatibility", new Object[] { modCompat.getModID() });
                }
                else {
                    VampLib.log.w("ModCompat", "Cannot load %s compat due to incompatible version", new Object[] { modCompat.getModID() });
                    this.incompatibleCompats.add(modCompat);
                }
            }
        }
        if (this.config.hasChanged()) {
            this.config.save();
        }
        this.loadedModCompats = loaded;
        this.availableModCompats = null;
    }
}
