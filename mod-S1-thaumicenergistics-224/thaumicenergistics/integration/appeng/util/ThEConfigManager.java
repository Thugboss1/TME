// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.util;

import java.util.Set;
import net.minecraft.nbt.NBTTagCompound;
import java.util.EnumMap;
import appeng.api.config.Settings;
import java.util.Map;
import appeng.api.util.IConfigManager;

public class ThEConfigManager implements IConfigManager
{
    private Map<Settings, Enum> settings;
    
    public ThEConfigManager() {
        this.settings = new EnumMap<Settings, Enum>(Settings.class);
    }
    
    public void registerSetting(final Settings setting, final Enum<?> defaultValue) {
        this.settings.put(setting, defaultValue);
    }
    
    public Enum<?> putSetting(final Settings setting, final Enum<?> value) {
        final Enum old = this.getSetting(setting);
        this.settings.put(setting, value);
        return old;
    }
    
    public Enum<?> getSetting(final Settings setting) {
        final Enum v = this.settings.get(setting);
        if (v == null) {
            throw new IllegalStateException("Setting '" + setting + "' has not been registered!");
        }
        return v;
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
        this.settings.forEach((key, value) -> tag.func_74778_a(key.name(), value.name()));
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
        this.settings.forEach((key, old) -> {
            if (!(!tag.func_74764_b(key.name()))) {
                final String value = tag.func_74779_i(key.name());
                Enum newValue;
                try {
                    newValue = Enum.valueOf(old.getDeclaringClass(), value);
                }
                catch (final IllegalArgumentException e) {
                    e.printStackTrace();
                    return;
                }
                this.putSetting(key, newValue);
            }
        });
    }
    
    public Set<Settings> getSettings() {
        return this.settings.keySet();
    }
}
