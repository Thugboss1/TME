// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import appeng.core.AELog;
import appeng.api.config.LevelEmitterMode;
import appeng.api.config.StorageFilter;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Set;
import java.util.EnumMap;
import appeng.api.config.Settings;
import java.util.Map;
import appeng.api.util.IConfigManager;

public final class ConfigManager implements IConfigManager
{
    private final Map<Settings, Enum<?>> settings;
    private final IConfigManagerHost target;
    
    public ConfigManager(final IConfigManagerHost tile) {
        this.settings = new EnumMap<Settings, Enum<?>>(Settings.class);
        this.target = tile;
    }
    
    @Override
    public Set<Settings> getSettings() {
        return this.settings.keySet();
    }
    
    @Override
    public void registerSetting(final Settings settingName, final Enum defaultValue) {
        this.settings.put(settingName, defaultValue);
    }
    
    @Override
    public Enum<?> getSetting(final Settings settingName) {
        final Enum<?> oldValue = this.settings.get(settingName);
        if (oldValue != null) {
            return oldValue;
        }
        throw new IllegalStateException("Invalid Config setting. Expected a non-null value for " + settingName);
    }
    
    @Override
    public Enum<?> putSetting(final Settings settingName, final Enum newValue) {
        final Enum<?> oldValue = this.getSetting(settingName);
        this.settings.put(settingName, newValue);
        this.target.updateSetting(this, settingName, newValue);
        return oldValue;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tagCompound) {
        for (final Map.Entry<Settings, Enum<?>> entry : this.settings.entrySet()) {
            tagCompound.func_74778_a(entry.getKey().name(), this.settings.get(entry.getKey()).toString());
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tagCompound) {
        for (final Map.Entry<Settings, Enum<?>> entry : this.settings.entrySet()) {
            try {
                if (!tagCompound.func_74764_b(entry.getKey().name())) {
                    continue;
                }
                String value = tagCompound.func_74779_i(entry.getKey().name());
                if (value.equals("EXTACTABLE_ONLY")) {
                    value = StorageFilter.EXTRACTABLE_ONLY.toString();
                }
                else if (value.equals("STOREABLE_AMOUNT")) {
                    value = LevelEmitterMode.STORABLE_AMOUNT.toString();
                }
                final Enum<?> oldValue = this.settings.get(entry.getKey());
                final Enum<?> newValue = Enum.valueOf(oldValue.getClass(), value);
                this.putSetting(entry.getKey(), newValue);
            }
            catch (final IllegalArgumentException e) {
                AELog.debug(e);
            }
        }
    }
}
